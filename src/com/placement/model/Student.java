package com.placement.model;

/**
 * Student Model Class
 * Demonstrates: String Handling, Encapsulation, OOP
 */
public class Student {

    private int studentId;
    private String name;
    private String email;
    private String phone;
    private String department;
    private double cgpa;
    private String skills;       // Comma-separated skills string
    private String resumeLink;
    private String status;       // "Active" / "Placed" / "Inactive"

    // Default constructor
    public Student() {
        this.status = "Active";
    }

    // Parameterized constructor
    public Student(int studentId, String name, String email, String phone,
                   String department, double cgpa, String skills, String resumeLink) {
        this.studentId = studentId;

        // String Handling: trim() to remove extra spaces
        this.name = name.trim();
        this.email = email.trim().toLowerCase();  // String method: toLowerCase()
        this.phone = phone.trim();
        this.department = department.trim();
        this.cgpa = cgpa;
        this.skills = skills.trim();
        this.resumeLink = resumeLink.trim();
        this.status = "Active";
    }

    // ---- String Handling Methods ----

    /**
     * Returns skills as an array - String.split() demonstration
     */
    public String[] getSkillsArray() {
        if (skills == null || skills.isEmpty()) return new String[0];
        return skills.split(",\\s*");   // Split by comma with optional spaces
    }

    /**
     * Check if student has a specific skill - String contains() demonstration
     */
    public boolean hasSkill(String skill) {
        if (skills == null) return false;
        return skills.toLowerCase().contains(skill.toLowerCase().trim());
    }

    /**
     * Format student summary - String.format() demonstration
     */
    public String getSummary() {
        return String.format("%-30s | %-10s | CGPA: %.2f | %s",
                name, department, cgpa, status);
    }

    /**
     * Validate email format - String operations demonstration
     */
    public boolean isValidEmail() {
        if (email == null || email.isEmpty()) return false;
        return email.contains("@") && email.contains(".")
                && email.indexOf("@") < email.lastIndexOf(".");
    }

    /**
     * Validate phone - String.matches() with regex
     */
    public boolean isValidPhone() {
        if (phone == null) return false;
        return phone.matches("\\d{10}");
    }

    // Getters and Setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name != null ? name.trim() : ""; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email != null ? email.trim().toLowerCase() : ""; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone != null ? phone.trim() : ""; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department != null ? department.trim() : ""; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills != null ? skills.trim() : ""; }

    public String getResumeLink() { return resumeLink; }
    public void setResumeLink(String resumeLink) { this.resumeLink = resumeLink != null ? resumeLink.trim() : ""; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        // StringBuilder for efficient string building
        StringBuilder sb = new StringBuilder();
        sb.append("Student[ID=").append(studentId)
          .append(", Name=").append(name)
          .append(", Dept=").append(department)
          .append(", CGPA=").append(String.format("%.2f", cgpa))
          .append(", Status=").append(status)
          .append("]");
        return sb.toString();
    }
}
