package com.placement.dao;

import com.placement.db.DatabaseConnection;
import com.placement.model.Application;

import java.sql.*;
import java.util.*;

/**
 * ApplicationDAO
 * Demonstrates: JDBC JOIN queries, Java Collections (ArrayList, Stack)
 */
public class ApplicationDAO {

    /**
     * Submit a new application
     * JDBC: PreparedStatement with date
     */
    public boolean applyForInternship(int studentId, int internshipId) {
        // String handling: build date string
        String today = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());

        String sql = "INSERT INTO applications (student_id, internship_id, applied_date, application_status, remarks) "
                   + "VALUES (?, ?, ?, 'Pending', '')";
        try {
            Connection conn = DatabaseConnection.getConnection();

            // Check for duplicate application first
            if (hasApplied(studentId, internshipId)) {
                System.out.println("Student already applied for this internship.");
                return false;
            }

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, internshipId);
            pst.setString(3, today);

            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("Error applying: " + e.getMessage());
            return false;
        }
    }

    /**
     * Check duplicate application
     * JDBC: PreparedStatement with COUNT
     */
    public boolean hasApplied(int studentId, int internshipId) {
        String sql = "SELECT COUNT(*) FROM applications WHERE student_id = ? AND internship_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, internshipId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking application: " + e.getMessage());
        }
        return false;
    }

    /**
     * Get all applications with joined student and internship data
     * JDBC: JOIN query - most important feature
     */
    public ArrayList<Application> getAllApplications() {
        ArrayList<Application> list = new ArrayList<>();

        // JDBC: SQL JOIN to get combined data
        String sql = "SELECT a.*, s.name AS student_name, i.company_name, i.role "
                   + "FROM applications a "
                   + "JOIN students s ON a.student_id = s.student_id "
                   + "JOIN internships i ON a.internship_id = i.internship_id "
                   + "ORDER BY a.applied_date DESC";

        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Application app = new Application();
                app.setApplicationId(rs.getInt("application_id"));
                app.setStudentId(rs.getInt("student_id"));
                app.setInternshipId(rs.getInt("internship_id"));
                app.setAppliedDate(rs.getString("applied_date"));
                app.setApplicationStatus(rs.getString("application_status"));
                app.setRemarks(rs.getString("remarks"));

                // Joined fields
                app.setStudentName(rs.getString("student_name"));
                app.setCompanyName(rs.getString("company_name"));
                app.setRole(rs.getString("role"));

                list.add(app);
            }
            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.err.println("Error fetching applications: " + e.getMessage());
        }
        return list;
    }

    /**
     * Get applications by student
     */
    public ArrayList<Application> getApplicationsByStudent(int studentId) {
        ArrayList<Application> list = new ArrayList<>();
        String sql = "SELECT a.*, s.name AS student_name, i.company_name, i.role "
                   + "FROM applications a "
                   + "JOIN students s ON a.student_id = s.student_id "
                   + "JOIN internships i ON a.internship_id = i.internship_id "
                   + "WHERE a.student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Application app = new Application();
                app.setApplicationId(rs.getInt("application_id"));
                app.setStudentId(rs.getInt("student_id"));
                app.setInternshipId(rs.getInt("internship_id"));
                app.setAppliedDate(rs.getString("applied_date"));
                app.setApplicationStatus(rs.getString("application_status"));
                app.setRemarks(rs.getString("remarks"));
                app.setStudentName(rs.getString("student_name"));
                app.setCompanyName(rs.getString("company_name"));
                app.setRole(rs.getString("role"));
                list.add(app);
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return list;
    }

    /**
     * Update application status and remarks
     * JDBC: PreparedStatement UPDATE
     */
    public boolean updateApplicationStatus(int applicationId, String status, String remarks) {
        String sql = "UPDATE applications SET application_status = ?, remarks = ? WHERE application_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, status.trim());
            pst.setString(2, remarks != null ? remarks.trim() : "");
            pst.setInt(3, applicationId);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating application: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get applications grouped by status
     * Java Collections: HashMap<Status, List<Application>>
     */
    public HashMap<String, ArrayList<Application>> getApplicationsByStatus() {
        HashMap<String, ArrayList<Application>> grouped = new HashMap<>();

        // Initialize groups using Java Collections
        grouped.put("Pending", new ArrayList<>());
        grouped.put("Shortlisted", new ArrayList<>());
        grouped.put("Selected", new ArrayList<>());
        grouped.put("Rejected", new ArrayList<>());

        ArrayList<Application> all = getAllApplications();
        for (Application app : all) {
            String status = app.getApplicationStatus();
            if (grouped.containsKey(status)) {
                grouped.get(status).add(app);  // HashMap.get() and ArrayList.add()
            }
        }
        return grouped;
    }

    /**
     * Get report statistics
     * Java Collections: LinkedHashMap to maintain insertion order
     */
    public LinkedHashMap<String, Integer> getStatusReport() {
        LinkedHashMap<String, Integer> report = new LinkedHashMap<>();
        String sql = "SELECT application_status, COUNT(*) as cnt FROM applications GROUP BY application_status";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                report.put(rs.getString("application_status"), rs.getInt("cnt"));
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Error getting report: " + e.getMessage());
        }
        return report;
    }
}
