package com.placement.model;

/**
 * Application Model - links Student to Internship
 * Demonstrates: String Handling, OOP Relationships
 */
public class Application {

    private int applicationId;
    private int studentId;
    private int internshipId;
    private String appliedDate;
    private String applicationStatus;  // "Pending" / "Shortlisted" / "Rejected" / "Selected"
    private String remarks;

    // For display purposes (joined data)
    private String studentName;
    private String companyName;
    private String role;

    public Application() {
        this.applicationStatus = "Pending";
    }

    public Application(int applicationId, int studentId, int internshipId,
                       String appliedDate, String applicationStatus, String remarks) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.internshipId = internshipId;
        this.appliedDate = appliedDate;
        // String handling: toUpperCase on first letter
        this.applicationStatus = applicationStatus != null ? applicationStatus.trim() : "Pending";
        this.remarks = remarks != null ? remarks.trim() : "";
    }

    /**
     * Get status with color indicator text
     * String concatenation demonstration
     */
    public String getStatusWithIndicator() {
        switch (applicationStatus.toLowerCase()) {
            case "selected":    return "✔ Selected";
            case "shortlisted": return "★ Shortlisted";
            case "rejected":    return "✘ Rejected";
            default:            return "⏳ Pending";
        }
    }

    /**
     * Check if remarks contain a keyword - String.contains()
     */
    public boolean remarksContain(String keyword) {
        if (remarks == null || keyword == null) return false;
        return remarks.toLowerCase().contains(keyword.toLowerCase());
    }

    // Getters and Setters
    public int getApplicationId() { return applicationId; }
    public void setApplicationId(int applicationId) { this.applicationId = applicationId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getInternshipId() { return internshipId; }
    public void setInternshipId(int internshipId) { this.internshipId = internshipId; }

    public String getAppliedDate() { return appliedDate; }
    public void setAppliedDate(String appliedDate) { this.appliedDate = appliedDate; }

    public String getApplicationStatus() { return applicationStatus; }
    public void setApplicationStatus(String applicationStatus) { this.applicationStatus = applicationStatus != null ? applicationStatus.trim() : "Pending"; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks != null ? remarks.trim() : ""; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    @Override
    public String toString() {
        return String.format("App[%d] Student:%d -> Internship:%d | Status: %s",
                applicationId, studentId, internshipId, applicationStatus);
    }
}
