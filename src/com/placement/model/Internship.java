package com.placement.model;

/**
 * Internship Model Class
 * Demonstrates: String Handling, Encapsulation
 */
public class Internship {

    private int internshipId;
    private String companyName;
    private String role;
    private String location;
    private String requiredSkills;  // Comma-separated
    private double stipend;
    private String duration;        // e.g., "3 months"
    private String applyDeadline;   // Date as String
    private String description;
    private int openings;
    private String status;          // "Open" / "Closed"

    public Internship() {
        this.status = "Open";
    }

    public Internship(int internshipId, String companyName, String role, String location,
                      String requiredSkills, double stipend, String duration,
                      String applyDeadline, String description, int openings) {
        this.internshipId = internshipId;
        // String handling: trim and formatting
        this.companyName = companyName.trim();
        this.role = role.trim();
        this.location = location.trim();
        this.requiredSkills = requiredSkills.trim();
        this.stipend = stipend;
        this.duration = duration.trim();
        this.applyDeadline = applyDeadline.trim();
        this.description = description.trim();
        this.openings = openings;
        this.status = "Open";
    }

    /**
     * Check if internship matches a skill keyword
     * String.contains() demonstration
     */
    public boolean matchesSkill(String keyword) {
        if (keyword == null || keyword.isEmpty()) return true;
        String kw = keyword.toLowerCase().trim();
        return requiredSkills.toLowerCase().contains(kw)
                || role.toLowerCase().contains(kw)
                || companyName.toLowerCase().contains(kw);
    }

    /**
     * Get formatted stipend - String.format() demonstration
     */
    public String getFormattedStipend() {
        return String.format("₹ %.0f / month", stipend);
    }

    /**
     * Returns required skills as array
     */
    public String[] getRequiredSkillsArray() {
        if (requiredSkills == null || requiredSkills.isEmpty()) return new String[0];
        return requiredSkills.split(",\\s*");
    }

    // Getters and Setters
    public int getInternshipId() { return internshipId; }
    public void setInternshipId(int internshipId) { this.internshipId = internshipId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName != null ? companyName.trim() : ""; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role != null ? role.trim() : ""; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location != null ? location.trim() : ""; }

    public String getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills != null ? requiredSkills.trim() : ""; }

    public double getStipend() { return stipend; }
    public void setStipend(double stipend) { this.stipend = stipend; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getApplyDeadline() { return applyDeadline; }
    public void setApplyDeadline(String applyDeadline) { this.applyDeadline = applyDeadline; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getOpenings() { return openings; }
    public void setOpenings(int openings) { this.openings = openings; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("[%d] %s - %s @ %s | %s | %s",
                internshipId, companyName, role, location, getFormattedStipend(), status);
    }
}
