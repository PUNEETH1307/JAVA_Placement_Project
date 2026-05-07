package com.placement.dao;

import com.placement.db.DatabaseConnection;
import com.placement.model.Student;

import java.sql.*;
import java.util.*;

/**
 * StudentDAO - Data Access Object
 * Demonstrates: JDBC (PreparedStatement, ResultSet), Java Collections (ArrayList, HashMap)
 */
public class StudentDAO {

    /**
     * Add a new student to the database
     * JDBC: PreparedStatement to prevent SQL injection
     */
    public boolean addStudent(Student student) {
        // String Handling: building SQL with proper parameter placeholders
        String sql = "INSERT INTO students (name, email, phone, department, cgpa, skills, resume_link, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);

            // Setting parameters - JDBC PreparedStatement
            pst.setString(1, student.getName());
            pst.setString(2, student.getEmail());
            pst.setString(3, student.getPhone());
            pst.setString(4, student.getDepartment());
            pst.setDouble(5, student.getCgpa());
            pst.setString(6, student.getSkills());
            pst.setString(7, student.getResumeLink());
            pst.setString(8, student.getStatus());

            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieve all students
     * Java Collections: Returns ArrayList<Student>
     * JDBC: ResultSet iteration
     */
    public ArrayList<Student> getAllStudents() {
        // Java Collections - ArrayList to store results
        ArrayList<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY name";

        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // Iterating JDBC ResultSet
            while (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setDepartment(rs.getString("department"));
                s.setCgpa(rs.getDouble("cgpa"));
                s.setSkills(rs.getString("skills"));
                s.setResumeLink(rs.getString("resume_link"));
                s.setStatus(rs.getString("status"));
                students.add(s);
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
        }
        return students;
    }

    /**
     * Search students by name or department
     * JDBC: PreparedStatement with LIKE
     * String Handling: keyword formatting
     */
    public ArrayList<Student> searchStudents(String keyword) {
        ArrayList<Student> result = new ArrayList<>();
        // String handling: wrap keyword in % for LIKE search
        String likeKeyword = "%" + keyword.trim().toLowerCase() + "%";
        String sql = "SELECT * FROM students WHERE LOWER(name) LIKE ? OR LOWER(department) LIKE ? OR LOWER(skills) LIKE ?";

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, likeKeyword);
            pst.setString(2, likeKeyword);
            pst.setString(3, likeKeyword);

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setDepartment(rs.getString("department"));
                s.setCgpa(rs.getDouble("cgpa"));
                s.setSkills(rs.getString("skills"));
                s.setResumeLink(rs.getString("resume_link"));
                s.setStatus(rs.getString("status"));
                result.add(s);
            }
            rs.close();
            pst.close();

        } catch (SQLException e) {
            System.err.println("Error searching students: " + e.getMessage());
        }
        return result;
    }

    /**
     * Update student status
     * JDBC: PreparedStatement UPDATE
     */
    public boolean updateStudentStatus(int studentId, String status) {
        String sql = "UPDATE students SET status = ? WHERE student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, status.trim());
            pst.setInt(2, studentId);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating status: " + e.getMessage());
            return false;
        }
    }

    /**
     * Delete a student
     * JDBC: PreparedStatement DELETE
     */
    public boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, studentId);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get department-wise student count
     * Java Collections: HashMap to group results
     */
    public HashMap<String, Integer> getDepartmentWiseCount() {
        // Java Collections: HashMap<Department, Count>
        HashMap<String, Integer> deptCount = new HashMap<>();
        String sql = "SELECT department, COUNT(*) as cnt FROM students GROUP BY department";

        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                String dept = rs.getString("department");
                int count = rs.getInt("cnt");
                deptCount.put(dept, count);  // HashMap.put()
            }
            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.err.println("Error getting dept count: " + e.getMessage());
        }
        return deptCount;
    }

    /**
     * Sort students by CGPA using Java Collections
     * Java Collections: Collections.sort() with Comparator
     */
    public ArrayList<Student> getStudentsSortedByCGPA() {
        ArrayList<Student> students = getAllStudents();

        // Java Collections: Collections.sort() with lambda Comparator
        Collections.sort(students, (s1, s2) -> Double.compare(s2.getCgpa(), s1.getCgpa()));

        return students;
    }

    /**
     * Get student by ID
     */
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setDepartment(rs.getString("department"));
                s.setCgpa(rs.getDouble("cgpa"));
                s.setSkills(rs.getString("skills"));
                s.setResumeLink(rs.getString("resume_link"));
                s.setStatus(rs.getString("status"));
                rs.close();
                pst.close();
                return s;
            }
        } catch (SQLException e) {
            System.err.println("Error fetching student: " + e.getMessage());
        }
        return null;
    }
}
