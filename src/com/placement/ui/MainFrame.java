package com.placement.ui;

import com.placement.dao.*;
import com.placement.db.DatabaseConnection;
import com.placement.model.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * MainFrame - Swing UI Component
 * Demonstrates: JFrame, JTabbedPane, JTable, JPanel, JButton, JTextField,
 *               JComboBox, JTextArea, JScrollPane, BorderLayout, GridBagLayout,
 *               ActionListener, Event Handling
 */
public class MainFrame extends JFrame {

    // Swing Component declarations
    private JTabbedPane tabbedPane;

    // DAOs (Data Access Objects)
    private StudentDAO studentDAO = new StudentDAO();
    private InternshipDAO internshipDAO = new InternshipDAO();
    private ApplicationDAO applicationDAO = new ApplicationDAO();

    // Color scheme
    private static final Color PRIMARY    = new Color(41, 128, 185);
    private static final Color SUCCESS    = new Color(39, 174, 96);
    private static final Color DANGER     = new Color(192, 57, 43);
    private static final Color BG_LIGHT   = new Color(236, 240, 241);
    private static final Color HEADER_BG  = new Color(44, 62, 80);
    private static final Color WHITE      = Color.WHITE;

    public MainFrame() {
        initUI();
    }

    /**
     * Initialize main Swing UI
     * Swing: JFrame setup, JTabbedPane
     */
    private void initUI() {
        // JFrame properties
        setTitle("Smart Placement & Internship Management System - ATMECE");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Swing: JTabbedPane with multiple panels
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabbedPane.setBackground(BG_LIGHT);

        // Add tabs
        tabbedPane.addTab("🏠 Dashboard",    createDashboardPanel());
        tabbedPane.addTab("👩‍🎓 Students",    createStudentPanel());
        tabbedPane.addTab("🏢 Internships",  createInternshipPanel());
        tabbedPane.addTab("📋 Applications", createApplicationPanel());
        tabbedPane.addTab("📊 Reports",      createReportPanel());

        add(tabbedPane, BorderLayout.CENTER);

        // Status bar
        JLabel statusBar = new JLabel("  ✔ Connected to Database | Smart Placement System v1.0");
        statusBar.setBorder(new EmptyBorder(5, 10, 5, 10));
        statusBar.setBackground(HEADER_BG);
        statusBar.setForeground(WHITE);
        statusBar.setOpaque(true);
        add(statusBar, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ─────────────────────────────────────────────
    //  HEADER
    // ─────────────────────────────────────────────
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(HEADER_BG);
        panel.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel title = new JLabel("🎓 Smart Placement & Internship Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel("ATMECE Mysuru | Advanced Java Mini Project");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(189, 195, 199));

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);

        panel.add(textPanel, BorderLayout.WEST);
        return panel;
    }

    // ─────────────────────────────────────────────
    //  DASHBOARD TAB
    // ─────────────────────────────────────────────
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(BG_LIGHT);

        JLabel heading = new JLabel("Dashboard Overview", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(HEADER_BG);
        panel.add(heading, BorderLayout.NORTH);

        // Stats cards
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        cardsPanel.setOpaque(false);
        cardsPanel.setBorder(new EmptyBorder(20, 0, 20, 0));

        // Cards populated dynamically from DB
        JPanel studentsCard    = createStatCard("Total Students",    getCount("students"),    PRIMARY);
        JPanel internshipCard  = createStatCard("Open Internships",  getCount("internships"), SUCCESS);
        JPanel appCard         = createStatCard("Applications",      getCount("applications"), new Color(142, 68, 173));
        JPanel placedCard      = createStatCard("Placed Students",   getPlacedCount(),        new Color(230, 126, 34));

        cardsPanel.add(studentsCard);
        cardsPanel.add(internshipCard);
        cardsPanel.add(appCard);
        cardsPanel.add(placedCard);

        panel.add(cardsPanel, BorderLayout.CENTER);

        // Quick actions
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        actionsPanel.setOpaque(false);

        JButton refreshBtn = styledButton("🔄 Refresh Dashboard", PRIMARY);
        refreshBtn.addActionListener(e -> refreshDashboard(panel));

        JButton reportBtn = styledButton("📊 View Reports", SUCCESS);
        reportBtn.addActionListener(e -> tabbedPane.setSelectedIndex(4));

        actionsPanel.add(refreshBtn);
        actionsPanel.add(reportBtn);
        panel.add(actionsPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStatCard(String title, int count, Color color) {
        JPanel card = new JPanel(new GridLayout(3, 1));
        card.setBackground(color);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(color.darker(), 1, true),
                new EmptyBorder(20, 15, 20, 15)));

        JLabel numLabel = new JLabel(String.valueOf(count), SwingConstants.CENTER);
        numLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        numLabel.setForeground(WHITE);

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleLabel.setForeground(WHITE);

        card.add(new JLabel("", SwingConstants.CENTER));
        card.add(numLabel);
        card.add(titleLabel);
        return card;
    }

    private void refreshDashboard(JPanel panel) {
        tabbedPane.setComponentAt(0, createDashboardPanel());
        JOptionPane.showMessageDialog(this, "Dashboard refreshed!", "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    // ─────────────────────────────────────────────
    //  STUDENT TAB
    // ─────────────────────────────────────────────
    private JPanel createStudentPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(BG_LIGHT);

        // ── Top: Add Student Form ──
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(PRIMARY), "Add New Student",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13), PRIMARY));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Swing form fields
        JTextField nameField   = formField();
        JTextField emailField  = formField();
        JTextField phoneField  = formField();
        JTextField skillsField = formField();
        JTextField resumeField = formField();
        JTextField cgpaField   = formField();

        String[] depts = {"CSE", "ISE", "ECE", "ME", "CV", "EEE"};
        JComboBox<String> deptBox = new JComboBox<>(depts);   // Swing JComboBox
        deptBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        // Row 0
        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; formPanel.add(nameField, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 3; formPanel.add(emailField, gbc);

        // Row 1
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; formPanel.add(phoneField, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Department:"), gbc);
        gbc.gridx = 3; formPanel.add(deptBox, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("CGPA:"), gbc);
        gbc.gridx = 1; formPanel.add(cgpaField, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Skills (comma-sep):"), gbc);
        gbc.gridx = 3; formPanel.add(skillsField, gbc);

        // Row 3
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(new JLabel("Resume Link:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; formPanel.add(resumeField, gbc);
        gbc.gridwidth = 1;

        // Buttons
        JButton addBtn    = styledButton("➕ Add Student", SUCCESS);
        JButton clearBtn  = styledButton("✖ Clear", DANGER);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRow.setOpaque(false);
        btnRow.add(clearBtn);
        btnRow.add(addBtn);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4;
        formPanel.add(btnRow, gbc);

        // ── Middle: Search Bar ──
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setOpaque(false);
        JTextField searchField = formField();
        searchField.setPreferredSize(new Dimension(250, 30));
        JButton searchBtn   = styledButton("🔍 Search", PRIMARY);
        JButton showAllBtn  = styledButton("📋 Show All", new Color(100, 100, 100));
        JButton sortCGPABtn = styledButton("↑ Sort by CGPA", new Color(142, 68, 173));

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(showAllBtn);
        searchPanel.add(sortCGPABtn);

        // ── Bottom: Table ──
        String[] cols = {"ID", "Name", "Email", "Phone", "Dept", "CGPA", "Skills", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);

        // Load all students initially
        loadStudentsIntoTable(tableModel, studentDAO.getAllStudents());

        // ── Event Handlers (Swing ActionListener) ──
        addBtn.addActionListener(e -> {
            // String Handling: trim and validate inputs
            String name   = nameField.getText().trim();
            String email  = emailField.getText().trim();
            String phone  = phoneField.getText().trim();
            String dept   = (String) deptBox.getSelectedItem();
            String skills = skillsField.getText().trim();
            String resume = resumeField.getText().trim();
            String cgpaStr = cgpaField.getText().trim();

            // Validation with String methods
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || cgpaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all required fields!", "Validation Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            double cgpa;
            try {
                cgpa = Double.parseDouble(cgpaStr);  // String to double conversion
                if (cgpa < 0 || cgpa > 10) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid CGPA (0.0 - 10.0)!", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Student s = new Student(0, name, email, phone, dept, cgpa, skills, resume);

            if (!s.isValidEmail()) {
                JOptionPane.showMessageDialog(this, "Invalid email format!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!s.isValidPhone()) {
                JOptionPane.showMessageDialog(this, "Phone must be 10 digits!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (studentDAO.addStudent(s)) {
                JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadStudentsIntoTable(tableModel, studentDAO.getAllStudents());
                // Clear fields
                nameField.setText(""); emailField.setText(""); phoneField.setText("");
                skillsField.setText(""); resumeField.setText(""); cgpaField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add student.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        clearBtn.addActionListener(e -> {
            nameField.setText(""); emailField.setText(""); phoneField.setText("");
            skillsField.setText(""); resumeField.setText(""); cgpaField.setText("");
        });

        searchBtn.addActionListener(e -> {
            String kw = searchField.getText().trim();
            if (kw.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a search keyword.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            loadStudentsIntoTable(tableModel, studentDAO.searchStudents(kw));
        });

        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            loadStudentsIntoTable(tableModel, studentDAO.getAllStudents());
        });

        sortCGPABtn.addActionListener(e ->
            loadStudentsIntoTable(tableModel, studentDAO.getStudentsSortedByCGPA())
        );

        // Right-click context menu on table
        JPopupMenu popup = new JPopupMenu();
        JMenuItem markPlaced = new JMenuItem("✔ Mark as Placed");
        JMenuItem deleteItem  = new JMenuItem("🗑 Delete Student");

        markPlaced.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Select a student first."); return; }
            int id = (int) tableModel.getValueAt(row, 0);
            studentDAO.updateStudentStatus(id, "Placed");
            loadStudentsIntoTable(tableModel, studentDAO.getAllStudents());
        });

        deleteItem.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Select a student first."); return; }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this student?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                studentDAO.deleteStudent(id);
                loadStudentsIntoTable(tableModel, studentDAO.getAllStudents());
            }
        });

        popup.add(markPlaced);
        popup.add(deleteItem);
        table.setComponentPopupMenu(popup);

        // Assemble layout
        JPanel topArea = new JPanel(new BorderLayout());
        topArea.setOpaque(false);
        topArea.add(formPanel, BorderLayout.CENTER);
        topArea.add(searchPanel, BorderLayout.SOUTH);

        mainPanel.add(topArea, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        return mainPanel;
    }

    private void loadStudentsIntoTable(DefaultTableModel model, ArrayList<Student> students) {
        model.setRowCount(0);
        // Java Collections: Iterator with enhanced for-each
        for (Student s : students) {
            model.addRow(new Object[]{
                s.getStudentId(), s.getName(), s.getEmail(), s.getPhone(),
                s.getDepartment(), String.format("%.2f", s.getCgpa()),
                s.getSkills(), s.getStatus()
            });
        }
    }

    // ─────────────────────────────────────────────
    //  INTERNSHIP TAB
    // ─────────────────────────────────────────────
    private JPanel createInternshipPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(BG_LIGHT);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(SUCCESS), "Post New Internship",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13), SUCCESS));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField companyField   = formField();
        JTextField roleField      = formField();
        JTextField locationField  = formField();
        JTextField skillsField    = formField();
        JTextField stipendField   = formField();
        JTextField durationField  = formField();
        JTextField deadlineField  = formField();
        JTextField openingsField  = formField();
        JTextArea  descArea       = new JTextArea(2, 20);   // Swing JTextArea
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descArea.setLineWrap(true);

        gbc.gridx=0; gbc.gridy=0; formPanel.add(new JLabel("Company:"), gbc);
        gbc.gridx=1; formPanel.add(companyField, gbc);
        gbc.gridx=2; formPanel.add(new JLabel("Role:"), gbc);
        gbc.gridx=3; formPanel.add(roleField, gbc);

        gbc.gridx=0; gbc.gridy=1; formPanel.add(new JLabel("Location:"), gbc);
        gbc.gridx=1; formPanel.add(locationField, gbc);
        gbc.gridx=2; formPanel.add(new JLabel("Stipend (₹/month):"), gbc);
        gbc.gridx=3; formPanel.add(stipendField, gbc);

        gbc.gridx=0; gbc.gridy=2; formPanel.add(new JLabel("Duration:"), gbc);
        gbc.gridx=1; formPanel.add(durationField, gbc);
        gbc.gridx=2; formPanel.add(new JLabel("Deadline (YYYY-MM-DD):"), gbc);
        gbc.gridx=3; formPanel.add(deadlineField, gbc);

        gbc.gridx=0; gbc.gridy=3; formPanel.add(new JLabel("Required Skills:"), gbc);
        gbc.gridx=1; formPanel.add(skillsField, gbc);
        gbc.gridx=2; formPanel.add(new JLabel("Openings:"), gbc);
        gbc.gridx=3; formPanel.add(openingsField, gbc);

        gbc.gridx=0; gbc.gridy=4; formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx=1; gbc.gridwidth=3; formPanel.add(new JScrollPane(descArea), gbc);
        gbc.gridwidth=1;

        JButton addBtn   = styledButton("➕ Post Internship", SUCCESS);
        JButton clearBtn = styledButton("✖ Clear", DANGER);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRow.setOpaque(false);
        btnRow.add(clearBtn);
        btnRow.add(addBtn);
        gbc.gridx=0; gbc.gridy=5; gbc.gridwidth=4;
        formPanel.add(btnRow, gbc);

        // Search
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setOpaque(false);
        JTextField searchField = formField();
        searchField.setPreferredSize(new Dimension(200, 30));
        JTextField locationSearchField = formField();
        locationSearchField.setPreferredSize(new Dimension(150, 30));
        JButton searchBtn   = styledButton("🔍 Search", PRIMARY);
        JButton showAllBtn  = styledButton("📋 Show All", new Color(100, 100, 100));
        JButton sortStipend = styledButton("₹ Sort by Stipend", new Color(39, 174, 96));

        searchPanel.add(new JLabel("Keyword:"));
        searchPanel.add(searchField);
        searchPanel.add(new JLabel("Location:"));
        searchPanel.add(locationSearchField);
        searchPanel.add(searchBtn);
        searchPanel.add(showAllBtn);
        searchPanel.add(sortStipend);

        // Table
        String[] cols = {"ID", "Company", "Role", "Location", "Skills", "Stipend", "Duration", "Deadline", "Openings", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);

        loadInternshipsIntoTable(tableModel, internshipDAO.getAllInternships());

        // Events
        addBtn.addActionListener(e -> {
            String company  = companyField.getText().trim();
            String role     = roleField.getText().trim();
            String location = locationField.getText().trim();
            String skills   = skillsField.getText().trim();
            String deadline = deadlineField.getText().trim();
            String duration = durationField.getText().trim();
            String desc     = descArea.getText().trim();

            if (company.isEmpty() || role.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Company, Role, Location are required!", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double stipend = 0;
            int openings = 1;
            try {
                if (!stipendField.getText().trim().isEmpty())
                    stipend = Double.parseDouble(stipendField.getText().trim());
                if (!openingsField.getText().trim().isEmpty())
                    openings = Integer.parseInt(openingsField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid stipend or openings value!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Internship i = new Internship(0, company, role, location, skills, stipend, duration, deadline, desc, openings);
            if (internshipDAO.addInternship(i)) {
                JOptionPane.showMessageDialog(this, "Internship posted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadInternshipsIntoTable(tableModel, internshipDAO.getAllInternships());
                companyField.setText(""); roleField.setText(""); locationField.setText("");
                skillsField.setText(""); stipendField.setText(""); durationField.setText("");
                deadlineField.setText(""); openingsField.setText(""); descArea.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to post internship.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        clearBtn.addActionListener(e -> {
            companyField.setText(""); roleField.setText(""); locationField.setText("");
            skillsField.setText(""); stipendField.setText(""); durationField.setText("");
            deadlineField.setText(""); openingsField.setText(""); descArea.setText("");
        });

        searchBtn.addActionListener(e ->
            loadInternshipsIntoTable(tableModel,
                internshipDAO.searchInternships(searchField.getText(), locationSearchField.getText()))
        );

        showAllBtn.addActionListener(e -> {
            searchField.setText(""); locationSearchField.setText("");
            loadInternshipsIntoTable(tableModel, internshipDAO.getAllInternships());
        });

        sortStipend.addActionListener(e ->
            loadInternshipsIntoTable(tableModel, new ArrayList<>(internshipDAO.getInternshipsSortedByStipend()))
        );

        // Right-click to close internship
        JPopupMenu popup = new JPopupMenu();
        JMenuItem closeItem = new JMenuItem("🔒 Close Internship");
        JMenuItem deleteItem = new JMenuItem("🗑 Delete");
        closeItem.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;
            int id = (int) tableModel.getValueAt(row, 0);
            internshipDAO.updateStatus(id, "Closed");
            loadInternshipsIntoTable(tableModel, internshipDAO.getAllInternships());
        });
        deleteItem.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this internship?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                internshipDAO.deleteInternship(id);
                loadInternshipsIntoTable(tableModel, internshipDAO.getAllInternships());
            }
        });
        popup.add(closeItem);
        popup.add(deleteItem);
        table.setComponentPopupMenu(popup);

        JPanel topArea = new JPanel(new BorderLayout());
        topArea.setOpaque(false);
        topArea.add(formPanel, BorderLayout.CENTER);
        topArea.add(searchPanel, BorderLayout.SOUTH);

        mainPanel.add(topArea, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        return mainPanel;
    }

    private void loadInternshipsIntoTable(DefaultTableModel model, ArrayList<Internship> list) {
        model.setRowCount(0);
        for (Internship i : list) {
            model.addRow(new Object[]{
                i.getInternshipId(), i.getCompanyName(), i.getRole(), i.getLocation(),
                i.getRequiredSkills(), i.getFormattedStipend(), i.getDuration(),
                i.getApplyDeadline(), i.getOpenings(), i.getStatus()
            });
        }
    }

    // ─────────────────────────────────────────────
    //  APPLICATION TAB
    // ─────────────────────────────────────────────
    private JPanel createApplicationPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(BG_LIGHT);

        // Apply Form
        JPanel applyPanel = new JPanel(new GridBagLayout());
        applyPanel.setBackground(WHITE);
        applyPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(142, 68, 173)), "Apply for Internship",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13), new Color(142, 68, 173)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField studentIdField     = formField();
        JTextField internshipIdField  = formField();
        JButton applyBtn              = styledButton("📩 Submit Application", new Color(142, 68, 173));

        gbc.gridx=0; gbc.gridy=0; applyPanel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx=1; applyPanel.add(studentIdField, gbc);
        gbc.gridx=2; applyPanel.add(new JLabel("Internship ID:"), gbc);
        gbc.gridx=3; applyPanel.add(internshipIdField, gbc);
        gbc.gridx=4; applyPanel.add(applyBtn, gbc);

        // Update Status Form
        JPanel updatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        updatePanel.setOpaque(false);
        JTextField appIdField  = formField();
        appIdField.setPreferredSize(new Dimension(80, 30));
        String[] statuses = {"Pending", "Shortlisted", "Selected", "Rejected"};
        JComboBox<String> statusBox = new JComboBox<>(statuses);  // Swing JComboBox
        JTextField remarksField = formField();
        remarksField.setPreferredSize(new Dimension(200, 30));
        JButton updateBtn = styledButton("✏ Update Status", PRIMARY);
        JButton refreshBtn = styledButton("🔄 Refresh", new Color(100, 100, 100));

        updatePanel.add(new JLabel("App ID:"));
        updatePanel.add(appIdField);
        updatePanel.add(new JLabel("Status:"));
        updatePanel.add(statusBox);
        updatePanel.add(new JLabel("Remarks:"));
        updatePanel.add(remarksField);
        updatePanel.add(updateBtn);
        updatePanel.add(refreshBtn);

        // Table
        String[] cols = {"App ID", "Student ID", "Student Name", "Company", "Role", "Applied Date", "Status", "Remarks"};
        DefaultTableModel tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);

        loadApplicationsIntoTable(tableModel, applicationDAO.getAllApplications());

        // Events
        applyBtn.addActionListener(e -> {
            String sidStr = studentIdField.getText().trim();
            String iidStr = internshipIdField.getText().trim();
            if (sidStr.isEmpty() || iidStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter Student ID and Internship ID!", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int sid = Integer.parseInt(sidStr);
                int iid = Integer.parseInt(iidStr);
                if (applicationDAO.applyForInternship(sid, iid)) {
                    JOptionPane.showMessageDialog(this, "Application submitted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadApplicationsIntoTable(tableModel, applicationDAO.getAllApplications());
                    studentIdField.setText(""); internshipIdField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Already applied or invalid IDs!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numeric IDs!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        updateBtn.addActionListener(e -> {
            String appIdStr = appIdField.getText().trim();
            if (appIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter Application ID!", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int appId   = Integer.parseInt(appIdStr);
                String status  = (String) statusBox.getSelectedItem();
                String remarks = remarksField.getText().trim();
                if (applicationDAO.updateApplicationStatus(appId, status, remarks)) {
                    JOptionPane.showMessageDialog(this, "Status updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadApplicationsIntoTable(tableModel, applicationDAO.getAllApplications());
                    appIdField.setText(""); remarksField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Application ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid Application ID!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Click on row to auto-fill App ID
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    appIdField.setText(tableModel.getValueAt(row, 0).toString());
                    String status = tableModel.getValueAt(row, 6).toString();
                    statusBox.setSelectedItem(status);
                    remarksField.setText(tableModel.getValueAt(row, 7).toString());
                }
            }
        });

        refreshBtn.addActionListener(e -> loadApplicationsIntoTable(tableModel, applicationDAO.getAllApplications()));

        JPanel topArea = new JPanel(new BorderLayout());
        topArea.setOpaque(false);
        topArea.add(applyPanel, BorderLayout.NORTH);
        topArea.add(updatePanel, BorderLayout.SOUTH);

        mainPanel.add(topArea, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        return mainPanel;
    }

    private void loadApplicationsIntoTable(DefaultTableModel model, ArrayList<Application> apps) {
        model.setRowCount(0);
        for (Application a : apps) {
            model.addRow(new Object[]{
                a.getApplicationId(), a.getStudentId(), a.getStudentName(),
                a.getCompanyName(), a.getRole(), a.getAppliedDate(),
                a.getApplicationStatus(), a.getRemarks()
            });
        }
    }

    // ─────────────────────────────────────────────
    //  REPORT TAB
    // ─────────────────────────────────────────────
    private JPanel createReportPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(BG_LIGHT);

        JLabel heading = new JLabel("📊 Reports & Analytics", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(HEADER_BG);
        mainPanel.add(heading, BorderLayout.NORTH);

        // Two report panels side by side
        JPanel reportsContainer = new JPanel(new GridLayout(1, 2, 15, 0));
        reportsContainer.setOpaque(false);

        // Department wise count (HashMap)
        JPanel deptPanel = new JPanel(new BorderLayout());
        deptPanel.setBackground(WHITE);
        deptPanel.setBorder(BorderFactory.createTitledBorder("Department-wise Students (HashMap)"));

        DefaultTableModel deptModel = new DefaultTableModel(new String[]{"Department", "Student Count"}, 0);
        JTable deptTable = new JTable(deptModel);
        styleTable(deptTable);

        HashMap<String, Integer> deptCount = studentDAO.getDepartmentWiseCount();
        // Java Collections: HashMap.entrySet() iteration
        for (Map.Entry<String, Integer> entry : deptCount.entrySet()) {
            deptModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }
        deptPanel.add(new JScrollPane(deptTable), BorderLayout.CENTER);

        // Application status report (LinkedHashMap)
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(WHITE);
        statusPanel.setBorder(BorderFactory.createTitledBorder("Application Status Report (LinkedHashMap)"));

        DefaultTableModel statusModel = new DefaultTableModel(new String[]{"Status", "Count"}, 0);
        JTable statusTable = new JTable(statusModel);
        styleTable(statusTable);

        LinkedHashMap<String, Integer> statusReport = applicationDAO.getStatusReport();
        for (Map.Entry<String, Integer> entry : statusReport.entrySet()) {
            statusModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }
        statusPanel.add(new JScrollPane(statusTable), BorderLayout.CENTER);

        reportsContainer.add(deptPanel);
        reportsContainer.add(statusPanel);

        // Top Students (sorted ArrayList)
        JPanel topStudentPanel = new JPanel(new BorderLayout());
        topStudentPanel.setBackground(WHITE);
        topStudentPanel.setBorder(BorderFactory.createTitledBorder("Top Students by CGPA (Collections.sort)"));

        DefaultTableModel topModel = new DefaultTableModel(new String[]{"Rank", "Name", "Department", "CGPA", "Status"}, 0);
        JTable topTable = new JTable(topModel);
        styleTable(topTable);

        // Java Collections: sorted ArrayList
        ArrayList<Student> sortedStudents = studentDAO.getStudentsSortedByCGPA();
        int rank = 1;
        for (Student s : sortedStudents) {
            topModel.addRow(new Object[]{rank++, s.getName(), s.getDepartment(),
                    String.format("%.2f", s.getCgpa()), s.getStatus()});
        }
        topStudentPanel.add(new JScrollPane(topTable), BorderLayout.CENTER);

        // Summary text area
        JTextArea summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        summaryArea.setBorder(new EmptyBorder(5, 10, 5, 10));

        // String building for summary report
        StringBuilder sb = new StringBuilder();
        sb.append("=== SUMMARY REPORT ===\n");
        sb.append(String.format("Total Students    : %d\n", getCount("students")));
        sb.append(String.format("Total Internships : %d\n", getCount("internships")));
        sb.append(String.format("Total Applications: %d\n", getCount("applications")));
        sb.append(String.format("Students Placed   : %d\n", getPlacedCount()));
        sb.append("\n--- Collections Used ---\n");
        sb.append("ArrayList  : Student & Internship lists\n");
        sb.append("LinkedList : Internships sorted by stipend\n");
        sb.append("HashMap    : Dept-wise student count\n");
        sb.append("LinkedHashMap: Application status report\n");
        sb.append("TreeMap    : Stipend-sorted internships\n");
        summaryArea.setText(sb.toString());

        JPanel centerArea = new JPanel(new BorderLayout(0, 10));
        centerArea.setOpaque(false);
        centerArea.add(reportsContainer, BorderLayout.NORTH);
        centerArea.add(topStudentPanel, BorderLayout.CENTER);
        centerArea.add(new JScrollPane(summaryArea), BorderLayout.SOUTH);

        JButton refreshBtn = styledButton("🔄 Refresh Reports", PRIMARY);
        refreshBtn.addActionListener(e -> tabbedPane.setComponentAt(4, createReportPanel()));

        mainPanel.add(centerArea, BorderLayout.CENTER);
        mainPanel.add(refreshBtn, BorderLayout.SOUTH);
        return mainPanel;
    }

    // ─────────────────────────────────────────────
    //  UTILITY METHODS
    // ─────────────────────────────────────────────
    private JTextField formField() {
        JTextField f = new JTextField(15);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        f.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(189, 195, 199), 1, true),
                new EmptyBorder(4, 6, 4, 6)));
        return f;
    }

    private JButton styledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(bg);
        btn.setForeground(WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));

        // Hover effect using MouseListener
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(bg.darker()); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(bg); }
        });
        return btn;
    }

    private void styleTable(JTable table) {
        table.setRowHeight(24);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(HEADER_BG);
        table.getTableHeader().setForeground(WHITE);
        table.setGridColor(new Color(189, 195, 199));
        table.setSelectionBackground(PRIMARY);
        table.setSelectionForeground(WHITE);

        // Alternating row colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel) setBackground(r % 2 == 0 ? WHITE : new Color(245, 247, 250));
                setBorder(new EmptyBorder(0, 5, 0, 5));
                return this;
            }
        });
    }

    private int getCount(String tableName) {
        try {
            var conn = DatabaseConnection.getConnection();
            var rs   = conn.createStatement().executeQuery("SELECT COUNT(*) FROM " + tableName);
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { /* ignore */ }
        return 0;
    }

    private int getPlacedCount() {
        try {
            var conn = DatabaseConnection.getConnection();
            var rs   = conn.createStatement().executeQuery("SELECT COUNT(*) FROM students WHERE status='Placed'");
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { /* ignore */ }
        return 0;
    }
}
