package com.placement.dao;

import com.placement.db.DatabaseConnection;
import com.placement.model.Internship;

import java.sql.*;
import java.util.*;

/**
 * InternshipDAO
 * Demonstrates: JDBC, Java Collections (ArrayList, LinkedList, TreeMap)
 */
public class InternshipDAO {

    /**
     * Add new internship
     * JDBC: PreparedStatement INSERT
     */
    public boolean addInternship(Internship internship) {
        String sql = "INSERT INTO internships (company_name, role, location, required_skills, stipend, "
                   + "duration, apply_deadline, description, openings, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, internship.getCompanyName());
            pst.setString(2, internship.getRole());
            pst.setString(3, internship.getLocation());
            pst.setString(4, internship.getRequiredSkills());
            pst.setDouble(5, internship.getStipend());
            pst.setString(6, internship.getDuration());
            pst.setString(7, internship.getApplyDeadline());
            pst.setString(8, internship.getDescription());
            pst.setInt(9, internship.getOpenings());
            pst.setString(10, internship.getStatus());

            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("Error adding internship: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get all internships
     * Java Collections: ArrayList
     */
    public ArrayList<Internship> getAllInternships() {
        ArrayList<Internship> list = new ArrayList<>();
        String sql = "SELECT * FROM internships ORDER BY company_name";

        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Internship i = mapRow(rs);
                list.add(i);
            }
            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.err.println("Error fetching internships: " + e.getMessage());
        }
        return list;
    }

    /**
     * Search internships by keyword or location
     * String handling: LIKE query with trimmed keyword
     */
    public ArrayList<Internship> searchInternships(String keyword, String location) {
        ArrayList<Internship> result = new ArrayList<>();

        // String handling: build dynamic WHERE clause
        StringBuilder sqlBuilder = new StringBuilder("SELECT * FROM internships WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sqlBuilder.append(" AND (LOWER(company_name) LIKE ? OR LOWER(role) LIKE ? OR LOWER(required_skills) LIKE ?)");
            String kw = "%" + keyword.trim().toLowerCase() + "%";
            params.add(kw);
            params.add(kw);
            params.add(kw);
        }

        if (location != null && !location.trim().isEmpty()) {
            sqlBuilder.append(" AND LOWER(location) LIKE ?");
            params.add("%" + location.trim().toLowerCase() + "%");
        }

        sqlBuilder.append(" AND status = 'Open'");

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sqlBuilder.toString());

            for (int i = 0; i < params.size(); i++) {
                pst.setString(i + 1, params.get(i));
            }

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            rs.close();
            pst.close();

        } catch (SQLException e) {
            System.err.println("Error searching internships: " + e.getMessage());
        }
        return result;
    }

    /**
     * Get internships sorted by stipend (TreeMap - sorted collection)
     * Java Collections: TreeMap sorts by key automatically
     */
    public LinkedList<Internship> getInternshipsSortedByStipend() {
        ArrayList<Internship> all = getAllInternships();

        // Java Collections: TreeMap<Stipend, Internship> - auto sorted
        TreeMap<Double, Internship> sortedMap = new TreeMap<>(Collections.reverseOrder());
        for (Internship i : all) {
            sortedMap.put(i.getStipend(), i);
        }

        // Java Collections: LinkedList from TreeMap values
        LinkedList<Internship> sorted = new LinkedList<>(sortedMap.values());
        return sorted;
    }

    /**
     * Update internship status
     */
    public boolean updateStatus(int internshipId, String status) {
        String sql = "UPDATE internships SET status = ? WHERE internship_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, status.trim());
            pst.setInt(2, internshipId);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating internship status: " + e.getMessage());
            return false;
        }
    }

    /**
     * Delete internship
     */
    public boolean deleteInternship(int internshipId) {
        String sql = "DELETE FROM internships WHERE internship_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, internshipId);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting internship: " + e.getMessage());
            return false;
        }
    }

    /**
     * Helper: Map ResultSet row to Internship object
     * JDBC: ResultSet column mapping
     */
    private Internship mapRow(ResultSet rs) throws SQLException {
        Internship i = new Internship();
        i.setInternshipId(rs.getInt("internship_id"));
        i.setCompanyName(rs.getString("company_name"));
        i.setRole(rs.getString("role"));
        i.setLocation(rs.getString("location"));
        i.setRequiredSkills(rs.getString("required_skills"));
        i.setStipend(rs.getDouble("stipend"));
        i.setDuration(rs.getString("duration"));
        i.setApplyDeadline(rs.getString("apply_deadline"));
        i.setDescription(rs.getString("description"));
        i.setOpenings(rs.getInt("openings"));
        i.setStatus(rs.getString("status"));
        return i;
    }

    /**
     * Get all open internships
     */
    public ArrayList<Internship> getOpenInternships() {
        ArrayList<Internship> list = new ArrayList<>();
        String sql = "SELECT * FROM internships WHERE status = 'Open' ORDER BY apply_deadline";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            System.err.println("Error fetching open internships: " + e.getMessage());
        }
        return list;
    }
}
