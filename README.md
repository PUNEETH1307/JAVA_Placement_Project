# Smart Placement & Internship Management System

A desktop application built with **Java Swing + JDBC + MySQL** for managing student placements and internship listings. Developed as an Advanced Java Mini Project at **ATMECE Mysuru**.

---

## Features

| Module | Description |
|---|---|
| **Dashboard** | Live stats — total students, internships, and applications |
| **Students** | Add, search, sort by CGPA, mark as placed, delete |
| **Internships** | Post listings, search by keyword/location, sort by stipend |
| **Applications** | Apply by ID, update status (Pending / Shortlisted / Selected / Rejected), view all with JOIN |
| **Reports** | Department-wise count (HashMap), status stats (LinkedHashMap), top students by CGPA |

---

## Tech Stack

- **Language:** Java 17+
- **UI:** Java Swing (JFrame, JTabbedPane, JTable, JComboBox, GridBagLayout, etc.)
- **Database:** MySQL 8.x
- **Connectivity:** JDBC (DriverManager, PreparedStatement, ResultSet)
- **IDE:** Eclipse (recommended)

---

## Project Structure

```
src/
└── com/placement/
    ├── Main.java                  # Entry point, launches Swing UI
    ├── db/
    │   └── DatabaseConnection.java  # JDBC singleton connection
    ├── model/
    │   ├── Student.java           # Student entity
    │   ├── Internship.java        # Internship entity
    │   └── Application.java       # Application entity (Student ↔ Internship)
    ├── dao/
    │   ├── StudentDAO.java        # CRUD + Collections for students
    │   ├── InternshipDAO.java     # CRUD + Collections for internships
    │   └── ApplicationDAO.java    # JOIN queries + Collections for applications
    └── ui/
        └── MainFrame.java         # Full Swing UI with 5 tabs
```

---

## Prerequisites

- Java JDK 17 or higher
- MySQL 8.x
- Eclipse IDE (or any Java IDE)
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) JAR (`mysql-connector-j.jar` — included in `lib/`)

---

## Setup & Installation

### 1. Clone the repository

```bash
git clone https://github.com/PUNEETH1307/JAVA_Placement_Project.git
cd placement-management-system
```

### 2. Set up the MySQL database

Run the provided SQL script to create the database, tables, and sample data:

```bash
mysql -u root -p < DatabaseSetup.sql
```

Or open `DatabaseSetup.sql` in MySQL Workbench and execute it. This creates:
- `placement_db` database
- `students`, `internships`, `applications` tables
- Sample data for testing

### 3. Configure your database password

Open `src/com/placement/db/DatabaseConnection.java` and update the password:

```java
private static final String PASSWORD = "your_mysql_password";
```

> **Note:** Do not commit your credentials. Add `DatabaseConnection.java` to `.gitignore` or use environment variables for production use.

### 4. Set up the project in Eclipse

1. **File → New → Java Project**, name it `PlacementSystem`
2. Copy the `src/` folder into your project's `src/`
3. **Right-click project → Properties → Java Build Path → Libraries → Add External JARs**
4. Select `lib/mysql-connector-j.jar` → Apply & Close

### 5. Run the application

Right-click `src/com/placement/Main.java` → **Run As → Java Application**

The Swing window will open. If the DB connection fails, a dialog will guide you through the fix.

---

## Database Schema

```sql
students (student_id, name, email, phone, department, cgpa, skills, resume_link, status)
internships (internship_id, company_name, role, location, required_skills, stipend, duration, apply_deadline, description, openings, status)
applications (application_id, student_id, internship_id, applied_date, application_status, remarks)
```

`applications` has foreign keys to both `students` and `internships` with `ON DELETE CASCADE`.

---

## Java Concepts Demonstrated

### Collections

| Collection | Used In |
|---|---|
| `ArrayList<T>` | `getAllStudents()`, `getAllInternships()`, `getAllApplications()`, search results |
| `LinkedList<T>` | `getInternshipsSortedByStipend()` |
| `HashMap<K,V>` | `getDepartmentWiseCount()` |
| `LinkedHashMap<K,V>` | `getStatusReport()` (insertion-order preserved) |
| `TreeMap<K,V>` | Sorting internships by stipend key |
| `Iterator<T>` | `displayStudents()` loop |
| `Collections.sort()` | `getStudentsSortedByCGPA()` |
| `Comparator` | Lambda-based custom sorting |

### JDBC

| Feature | Demonstrated In |
|---|---|
| `DriverManager` | `DatabaseConnection.getConnection()` |
| `PreparedStatement` | All DAO add / update / delete methods |
| `Statement` | Simple SELECT queries |
| `ResultSet` | All `getAll*` methods |
| SQL JOIN | `getAllApplications()` — 3-table JOIN |
| SQL LIKE | `searchStudents()`, `searchInternships()` |
| `COUNT` / `GROUP BY` | `getDepartmentWiseCount()`, `getStatusReport()` |

### String Handling

| Method | Used In |
|---|---|
| `.trim()` | All model setters |
| `.toLowerCase()` | Email normalization, search |
| `.contains()` | `hasSkill()`, `matchesSkill()` |
| `.split(",\\s*")` | `getSkillsArray()`, `getRequiredSkillsArray()` |
| `.matches(regex)` | `isValidPhone()` |
| `String.format()` | `getSummary()`, `getFormattedStipend()` |
| `StringBuilder` | `toString()`, report generation |
| `Integer.parseInt()` / `Double.parseDouble()` | Form input parsing in UI |

---

## Screenshots

>![alt text](<Smart Placement & Internship Management System - ATMECE 07-05-2026 09_57_07 AM.png>)

---

## Contributing

Pull requests are welcome. For major changes, please open an issue first to discuss what you'd like to change.

---

## License

This project is for academic purposes — [ATMECE Mysuru](https://atmece.ac.in). Feel free to use it as a reference.
