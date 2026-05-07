package com.placement;

import com.placement.db.DatabaseConnection;
import com.placement.ui.MainFrame;

import javax.swing.*;
import java.sql.SQLException;

/**
 * Main Entry Point
 * Smart Placement & Internship Management System
 * Advanced Java Mini Project - ATMECE Mysuru
 *
 * Components Used:
 *  - Java Collections: ArrayList, LinkedList, HashMap, LinkedHashMap, TreeMap
 *  - Swing: JFrame, JPanel, JTable, JTabbedPane, JComboBox, JTextArea, etc.
 *  - JDBC: Connection, Statement, PreparedStatement, ResultSet
 *  - String Handling: trim(), split(), format(), contains(), matches(), StringBuilder
 */
public class Main {

    public static void main(String[] args) {

        // Test database connection first
        try {
            DatabaseConnection.getConnection();
            System.out.println("✔ Database connection verified.");
        } catch (SQLException e) {
            // Swing: JOptionPane for error dialog
            JOptionPane.showMessageDialog(null,
                    "Database Connection Failed!\n\n"
                    + "Please check:\n"
                    + "1. MySQL is running\n"
                    + "2. Database 'placement_db' exists (run DatabaseSetup.sql)\n"
                    + "3. Username/password in DatabaseConnection.java\n"
                    + "4. mysql-connector-java.jar is in the build path\n\n"
                    + "Error: " + e.getMessage(),
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Launch Swing UI on Event Dispatch Thread (EDT)
        // Swing: SwingUtilities.invokeLater for thread safety
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.out.println("Using default look and feel.");
            }
            new MainFrame();
        });
    }
}
