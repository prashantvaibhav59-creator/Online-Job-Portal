<div align="center">

# 💼 JobConnect: Online Job Portal

### *Connecting talent with opportunity*

A Java Servlet + JSP + JDBC + MySQL web application that connects **job seekers**, **employers** and **admins**.

<br>

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Servlets](https://img.shields.io/badge/Java%20Servlets-Jakarta%206.0-007396?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Tomcat](https://img.shields.io/badge/Tomcat-10.1-F8DC75?style=for-the-badge&logo=apachetomcat&logoColor=black)
![Maven](https://img.shields.io/badge/Maven-WAR-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

<br>

🚀 **Team Codeforze** &nbsp;|&nbsp; 📝 **Review 2 Submission**

</div>

---

## Table of Contents

1. [Project Overview](#-project-overview)
2. [Screenshots](#-screenshots)
3. [Features and Current Status](#-features-and-current-status)
4. [Tech Stack](#-tech-stack)
5. [System Architecture](#-system-architecture)
6. [Project Structure](#-project-structure)
7. [Database Design](#-database-design)
8. [Database Connectivity](#-database-connectivity)
9. [Setup and Installation](#-setup-and-installation)
10. [Testing](#-testing)
11. [Security](#-security)
12. [Team](#-team)
13. [Future Scope](#-future-scope)

---

## 📌 Project Overview

JobConnect is a Java-based web application that brings job seekers and employers together on one platform. Job seekers can register, log in, browse and search jobs, apply, and track their applications. Employers and admins have their own login and dashboard access.

All data lives in a linked MySQL database and is accessed from Java Servlets through DAO classes and JDBC. The application is packaged as a Maven WAR and runs on Apache Tomcat.

**Objectives**

- Provide one online platform for job seekers.
- Simplify the job search and application process.
- Give separate access to users, employers and administrators.
- Manage all job-related data through a relational database.
- Keep the code organised in clear layers (model, servlet, DAO, filter, util, web).

---

## 📸 Screenshots

### Home page
![Home page](web/docs/screenshots/home.png)

### Browse by category
![Browse by category](web/docs/screenshots/categories.png)

### Latest job opportunities
![Latest jobs](web/docs/screenshots/jobs.png)

### About section and footer
![About and footer](web/docs/screenshots/about.png)

### Login and Sign up
![Login](web/docs/screenshots/login.png)
![Sign up](web/docs/screenshots/signup.png)

<!-- Add these after uploading the images to web/docs/screenshots/ :
### My Applications (job seeker)
![My Applications](web/docs/screenshots/my-applications.png)

### Admin Login
![Admin Login](web/docs/screenshots/admin-login.png)

### Admin Dashboard
![Admin Dashboard](web/docs/screenshots/admin-dashboard.png)
-->

---

## ✨ Features and Current Status

### Job Seeker

| Feature | Description | Status |
|---|---|---|
| User Registration | Register a new account | ✅ Done |
| User Login | Log in using registered credentials | ✅ Done |
| Logout | Log out from the application | ✅ Done |
| View Jobs | Browse available job listings | ✅ Done |
| Search Jobs | Search for available jobs | ✅ Done |
| Apply for Jobs | Apply for available jobs | ✅ Done |
| User Dashboard (My Applications) | View applied jobs and their application status | ✅ Done |

### Employer

| Feature | Status |
|---|---|
| Employer login | ✅ Done |
| Company profile stored in database | ✅ Done |
| Post jobs | 🔜 Future scope |
| Manage jobs | 🔜 Future scope |
| View applicants | 🔜 Future scope |

### Admin

| Feature | Status |
|---|---|
| Admin login | ✅ Done |
| Admin dashboard (protected by SecurityFilter) | ✅ Done |
| Manage users | 🔜 Future scope |
| Approve job posts | 🔜 Future scope |

---

## 🛠 Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core backend language |
| Jakarta Servlet 6.0 | Request handling and server-side processing |
| JSP | Server-side rendered pages (for example My Applications) |
| JDBC (`com.mysql.cj.jdbc.Driver`) | Connects Java to MySQL |
| MySQL | Relational database (`online_job_portal`) |
| HTML, CSS, JavaScript | Pages, styling and interactivity |
| Apache Tomcat 10.1.60 | Web server and servlet container |
| Maven | Build tool and WAR packaging |
| Git and GitHub | Version control and teamwork |

Development and testing environment: Visual Studio Code on Windows 11.

---

## 🏗 System Architecture

```
┌──────────────┐  HTTP   ┌───────────────┐        ┌──────────┐  JDBC   ┌───────────┐
│   Browser    │ ──────▶ │ Java Servlets │ ─────▶ │   DAO    │ ──────▶ │   MySQL   │
│ HTML/CSS/JS  │ ◀────── │ (on Tomcat)   │ ◀───── │ classes  │ ◀────── │ database  │
│ + JSP pages  │ response│ + SecurityFilter       │ (DBConnection)      │           │
└──────────────┘         └───────────────┘        └──────────┘         └───────────┘
```

**Request flow**

1. The user interacts with the frontend (HTML/CSS/JS or a JSP page).
2. The request goes to a Java Servlet. `SecurityFilter` checks protected admin routes first.
3. The servlet calls a DAO class.
4. The DAO gets a connection from `DBConnection` and runs SQL through JDBC.
5. MySQL returns the result to the DAO, then to the servlet.
6. The servlet sends the response back as a page (HTML or JSP) or a redirect.

Each layer has one job, so the code stays easy to read and extend.

---

## 🗂 Project Structure

> Note: this tree lists the key files. Keep it in sync with the actual repository whenever files are added or removed.

```
Online-Job-Portal/
│
├── database/
│   ├── database.sql              # Database schema script
│   └── ER_Diagram.png            # Entity relationship diagram
│
├── src/
│   ├── admin/                    # AdminDashboard.java, AdminService.java
│   ├── model/                    # User, Company, Job, Application, Resume
│   ├── servlet/
│   │   ├── AdminServlet.java
│   │   └── MyApplicationsServlet.java
│   ├── dao/
│   │   └── ApplicationDAO.java   # Application data access (try-with-resources)
│   ├── filter/
│   │   └── SecurityFilter.java   # Protects the admin dashboard
│   └── util/                     # DBConnection.java, DBConnectionTest.java
│
├── web/
│   ├── pages/                    # login.html, signup.html, admin-dashboard.html, my-applications.jsp
│   ├── WEB-INF/                  # Web app configuration
│   ├── css/                      # Stylesheets
│   ├── js/                       # Scripts
│   ├── images/                   # Images and icons
│   ├── index.html                # Home page
│   └── docs/
│       └── screenshots/          # Screenshots used in this README
│
├── pom.xml                       # Maven configuration (WAR packaging)
└── README.md
```

| Folder | What it holds |
|---|---|
| model | Plain Java classes that match the database tables |
| servlet | Receives browser requests and sends responses |
| dao | Runs the SQL for each feature (for example applications) |
| filter | Request filters such as `SecurityFilter` |
| util | The single place where the database connection is created |
| web | Everything the browser shows |

---

## 🗄 Database Design

Database name: `online_job_portal` | Tables: 5 | Foreign keys: 6

![ER Diagram](database/ER_Diagram.png)

| Table | What it stores | Primary key | Foreign keys |
|---|---|---|---|
| `users` | Registered accounts: name, email, password, role, created_at | `user_id` | none |
| `companies` | Employer / company profile: name, description, location, website | `company_id` | `user_id` → users |
| `jobs` | Vacancies: title, description, location, salary, job_type, experience_required, posted_at, status | `job_id` | `company_id` → companies |
| `resumes` | Resume file details of each user | `resume_id` | `user_id` → users |
| `applications` | Which user applied to which job, with status and date | `application_id` | `job_id` → jobs, `user_id` → users, `resume_id` → resumes |

**How the data connects**

1. A user registers, and the record is stored in `users`.
2. A company is linked to a user through `companies`.
3. A company posts vacancies, stored in `jobs`.
4. A user uploads a resume, stored in `resumes`.
5. When a user applies, `applications` links the correct user, job and resume through foreign keys.
6. The My Applications page reads `applications` joined with `jobs` to show each job and its status.

The full schema (constraints, default values, status values and timestamps) is in `database/database.sql`.

---

## 🔌 Database Connectivity

Connectivity uses JDBC through one class, `util/DBConnection.java`, so the URL, user and driver live in a single place. DAO classes call `DBConnection.getConnection()` and close resources with try-with-resources.

```java
public class DBConnection {
    private static final String URL  = "jdbc:mysql://localhost:3306/online_job_portal";
    private static final String USER = "root";

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        String password = System.getenv("JOB_PORTAL_DB_PASSWORD");
        if (password == null || password.isEmpty()) {
            throw new SQLException("JOB_PORTAL_DB_PASSWORD is not set.");
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found.", e);
        }
        return DriverManager.getConnection(URL, USER, password);
    }
}
```

The password is never written in the code. It is read from the environment variable `JOB_PORTAL_DB_PASSWORD`. If the variable is missing, the app stops with a clear error instead of connecting with a blank password. `DBConnectionTest.java` checks the connection and prints `DATABASE CONNECTION SUCCESSFUL!` when it works.

---

## 🚀 Setup and Installation

### Requirements

| Tool | Version |
|---|---|
| JDK | 21 |
| Maven | 3.10.0 (or a compatible 3.x) |
| MySQL Server | 8.x recommended |
| Apache Tomcat | 10.1.x (tested on 10.1.60, Jakarta Servlet 6.0) |
| Browser | Any modern browser |

Tested on Windows 11 with Visual Studio Code.

### Step 1: Clone the repository

```bash
git clone https://github.com/prashantvaibhav59-creator/Online-Job-Portal.git
cd Online-Job-Portal
```

### Step 2: Create the database

```sql
CREATE DATABASE online_job_portal;
```

### Step 3: Import the schema

```bash
mysql -u root -p online_job_portal < database/database.sql
```

If `database.sql` already creates the database, you can skip the `CREATE DATABASE` line.

### Step 4: Set the database password

The password is read from the environment variable `JOB_PORTAL_DB_PASSWORD`. Never put your real password in the code or in this README.

**Windows PowerShell, current session only** (use this if you start Tomcat from the same window):

```powershell
$env:JOB_PORTAL_DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

**Windows, permanent:**

```powershell
setx JOB_PORTAL_DB_PASSWORD "YOUR_MYSQL_PASSWORD"
```

`setx` does not change the terminal you are already using. It only applies to terminals and IDEs opened afterwards, so close and reopen them.

**Linux / macOS:**

```bash
export JOB_PORTAL_DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

### Step 5: Build the WAR

```bash
mvn clean package
```

This creates `target/online-job-portal-1.0-SNAPSHOT.war`.

### Step 6: Deploy on Tomcat

Copy the WAR file into Tomcat's `webapps` folder.

### Step 7: Start Tomcat

Run `bin/startup.bat` (Windows) or `bin/startup.sh` (Linux/macOS) from the same terminal where the environment variable is set.

### Step 8: Open the application

- Home: `http://localhost:8080/online-job-portal-1.0-SNAPSHOT/`
- Login: `http://localhost:8080/online-job-portal-1.0-SNAPSHOT/pages/login.html`

---

## 🧪 Testing

| # | Test case | Expected result | Result |
|---|---|---|---|
| 1 | Database connection (`DBConnectionTest`) | Connects to MySQL and prints `DATABASE CONNECTION SUCCESSFUL!` | ✅ Pass |
| 2 | Maven build (`mvn clean package`) | WAR file builds successfully | ✅ Pass |
| 3 | Tomcat deployment | Application deploys and opens at `localhost:8080` | ✅ Pass |
| 4 | Homepage | Hero, search bar and categories load correctly | ✅ Pass |
| 5 | Job listings | Job cards load from the `jobs` table | ✅ Pass |
| 6 | User registration | New user can register | ✅ Pass |
| 7 | User login | Registered user can log in | ✅ Pass |
| 8 | Job search | User can search for jobs | ✅ Pass |
| 9 | Apply for jobs | User can submit an application | ✅ Pass |
| 10 | My Applications | User sees applied jobs and their status | ✅ Pass |
| 11 | Admin login | Admin can log in | ✅ Pass |
| 12 | Admin dashboard security | Unauthorized user is redirected to the login page | ✅ Pass |
| 13 | Logout | User can log out | ✅ Pass |

All tests above were run manually on Windows 11 with Tomcat 10.1.60. Automated unit tests (JUnit) are part of future work.

---

## 🔒 Security

### Implemented

- **Admin dashboard protection:** `SecurityFilter` guards the admin dashboard.
- **Session check:** admin authentication is verified using an HTTP session.
- **Redirect on unauthorized access:** users without a valid admin session are sent to the login page.
- **No secrets in the repository:** the database password comes from the `JOB_PORTAL_DB_PASSWORD` environment variable.
- **Single connection class:** `DBConnection` has a private constructor and one `getConnection()` method.
- **Fail-safe setup:** a missing password stops the app with a clear error.
- **Data integrity:** a `role` column separates account types, and foreign keys keep records valid.

### Future improvements

- BCrypt password hashing.
- Stronger session management.
- Authentication and authorization checks for all user and employer pages.
- Review all SQL queries to use `PreparedStatement` consistently.
- Better server-side input validation.
- Better error handling that does not expose technical details.

---

## 👥 Team

**Team Codeforze**

| Member | Role | Contribution |
|---|---|---|
| Prashant Vaibhav ([@prashantvaibhav59-creator](https://github.com/prashantvaibhav59-creator)) | Backend and Admin | Backend development, Admin module, Servlets, GitHub management, README, UI/database integration |
| Deepak Vasisth | Frontend UI/UX | Frontend development, homepage, login and sign-up pages, CSS and layout, screenshots, user-flow testing |
| Vansh Choudhary | Database and Connectivity | Database design, MySQL connectivity, tables, primary/foreign keys, ER diagram, JDBC connection testing |

---

## 🔮 Future Scope

- Employer tools: post jobs, manage jobs, view applicants.
- Resume upload and management.
- Admin control: manage users, approve or remove job posts.
- Advanced search: filter by salary, job type and experience.
- Stronger security: BCrypt password hashing and complete role-based access control.
- Application status notifications (email alerts) and job recommendations.

---

*JobConnect: connecting talent with opportunity.*
