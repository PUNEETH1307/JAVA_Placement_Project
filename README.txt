================================================================
 SMART PLACEMENT & INTERNSHIP MANAGEMENT SYSTEM
 Advanced Java Mini Project | ATMECE Mysuru
================================================================

COMPONENTS DEMONSTRATED
─────────────────────────────────────────
  ✔ Java Collections  : ArrayList, LinkedList, HashMap,
                         LinkedHashMap, TreeMap, Iterator,
                         Collections.sort(), Comparator
  ✔ Swing (UI)        : JFrame, JTabbedPane, JTable,
                         JPanel, JButton, JTextField,
                         JComboBox, JTextArea, JScrollPane,
                         JPopupMenu, JOptionPane, GridBagLayout,
                         BorderLayout, FlowLayout, ActionListener,
                         MouseListener, DefaultTableModel,
                         TableCellRenderer
  ✔ JDBC              : DriverManager, Connection,
                         Statement, PreparedStatement,
                         ResultSet, SQL JOINs, CRUD
  ✔ String Handling   : trim(), split(), format(), contains(),
                         toLowerCase(), matches(), StringBuilder,
                         String.valueOf(), Integer.parseInt()


STEP-BY-STEP SETUP IN ECLIPSE
─────────────────────────────────────────

STEP 1 — MySQL Setup
  1. Open MySQL Workbench (or terminal)
  2. Run DatabaseSetup.sql:
       mysql -u root -p < DatabaseSetup.sql
     OR copy-paste into Workbench and execute
  3. Verify tables: students, internships, applications

STEP 2 — Eclipse Project Setup
  1. Open Eclipse → File → New → Java Project
  2. Name it: PlacementSystem
  3. Copy the src/ folder contents into your project's src/
  4. The package structure must be:
       src/
         com/placement/Main.java
         com/placement/db/DatabaseConnection.java
         com/placement/model/Student.java
         com/placement/model/Internship.java
         com/placement/model/Application.java
         com/placement/dao/StudentDAO.java
         com/placement/dao/InternshipDAO.java
         com/placement/dao/ApplicationDAO.java
         com/placement/ui/MainFrame.java

STEP 3 — Add MySQL JDBC Driver
  1. Download: mysql-connector-j-8.x.x.jar
     From: https://dev.mysql.com/downloads/connector/j/
     (Select Platform Independent → ZIP)
  2. In Eclipse: Right-click project → Properties
  3. Java Build Path → Libraries → Add External JARs
  4. Select the downloaded mysql-connector-j.jar → Apply

STEP 4 — Configure Database Password
  1. Open: src/com/placement/db/DatabaseConnection.java
  2. Change line:
       private static final String PASSWORD = "root";
     to your actual MySQL root password.

STEP 5 — Run the Project
  1. Right-click: src/com/placement/Main.java
  2. Run As → Java Application
  3. The Swing window will open!


PROJECT STRUCTURE OVERVIEW
─────────────────────────────────────────

  Main.java               — Entry point, launches Swing UI
  db/
    DatabaseConnection    — JDBC singleton connection
  model/
    Student               — Entity with String methods
    Internship            — Entity with String methods
    Application           — Entity linking Student+Internship
  dao/
    StudentDAO            — JDBC CRUD + Collections
    InternshipDAO         — JDBC CRUD + Collections
    ApplicationDAO        — JDBC JOIN queries + Collections
  ui/
    MainFrame             — Full Swing UI with 5 tabs


FEATURES
─────────────────────────────────────────

  Dashboard    — Live stats (student/internship/application counts)
  Students     — Add, Search, Sort by CGPA, Mark Placed, Delete
  Internships  — Post, Search by keyword/location, Sort by stipend
  Applications — Apply (by ID), Update status, View all (JOIN)
  Reports      — Dept-wise count (HashMap), Status stats (LinkedHashMap),
                 Top students by CGPA (sorted ArrayList)


COLLECTIONS USAGE SUMMARY
─────────────────────────────────────────

  Collection       | Used In
  ─────────────────────────────────────
  ArrayList<T>     | getAllStudents(), getAllInternships(),
                   | getAllApplications(), search results
  LinkedList<T>    | getInternshipsSortedByStipend()
  HashMap<K,V>     | getDepartmentWiseCount()
  LinkedHashMap    | getStatusReport() (preserves order)
  TreeMap<K,V>     | Sorting internships by stipend key
  Iterator<T>      | displayStudents() loop
  Collections.sort | getStudentsSortedByCGPA()
  Comparator       | Lambda-based sorting


JDBC USAGE SUMMARY
─────────────────────────────────────────

  Feature              | Demonstrated In
  ─────────────────────────────────────
  DriverManager        | DatabaseConnection.getConnection()
  PreparedStatement    | All DAO add/update/delete methods
  Statement            | Simple SELECT queries
  ResultSet            | All getAll* methods
  SQL JOIN             | getAllApplications() - 3-table JOIN
  SQL LIKE             | searchStudents(), searchInternships()
  Aggregation (COUNT)  | getDepartmentWiseCount(), getCount()
  GROUP BY             | getStatusReport()


STRING HANDLING SUMMARY
─────────────────────────────────────────

  Method           | Used In
  ─────────────────────────────────────
  .trim()          | All setters in model classes
  .toLowerCase()   | Email normalization, search
  .contains()      | hasSkill(), matchesSkill()
  .split(",\\s*")  | getSkillsArray()
  .matches(regex)  | isValidPhone()
  String.format()  | getSummary(), getFormattedStipend()
  StringBuilder    | toString(), report generation
  Integer.parseInt | Form input parsing in UI
  Double.parseDouble | CGPA, stipend parsing


================================================================
