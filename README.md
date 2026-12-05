<div align="center">

# JobConnect: Online Job Portal

**A Java Servlet + JDBC + MySQL web application that connects job seekers, employers and admins.**

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Servlets](https://img.shields.io/badge/Java-Servlets-blue?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-Database-00758F?style=for-the-badge&logo=mysql&logoColor=white)
![Tomcat](https://img.shields.io/badge/Apache_Tomcat-10.1.60-F8DC75?style=for-the-badge&logo=apachetomcat&logoColor=black)
![Maven](https://img.shields.io/badge/Maven-WAR-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

**Team Codeforze** | Review 2 submission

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

**JobConnect** is a Java-based web application that brings job seekers and employers together on one platform. Job seekers can register, log in, browse and search jobs, and apply. Employers and admins have their own login and dashboard access.

All data lives in a linked **MySQL** database and is accessed from Java Servlets through **JDBC**. The application is packaged as a Maven **WAR** and runs on **Apache Tomcat**.

### Objectives

- Provide one online platform for job seekers.
- Simplify the job search and application process.
- Give separate access to users, employers and administrators.
- Manage all job-related data through a relational database.
- Keep the code organised in clear layers (model, servlet, util, web).

---

## 📸 Screenshots

### Home page

<p align="center">
  <img src="web/docs/screenshots/home.png" alt="JobConnect home page with hero section and job search bar" width="100%">
</p>

### Browse by category

<p align="center">
  <img src="web/docs/screenshots/categories.png" alt="Browse by category cards: Technology, Data and Analytics, Design, Business" width="100%">
</p>

### Latest job opportunities

<p align="center">
  <img src="web/docs/screenshots/jobs.png" alt="Job cards showing title, description, location, salary and Apply Now button" width="100%">
</p>

### About section and footer

<p align="center">
  <img src="web/docs/screenshots/about.png" alt="About JobConnect section and footer" width="100%">
</p>

### Login and Sign up

<table align="center">
  <tr>
    <td align="center"><b>Login</b></td>
    <td align="center"><b>Sign up</b></td>
  </tr>
  <tr>
    <td><img src="web/docs/screenshots/login.png" alt="Account login page" width="100%"></td>
    <td><img src="web/docs/screenshots/signup.png" alt="Create your account page" width="100%"></td>
  </tr>
</table>

---

## ✨ Features and Current Status

| Module | Feature | Status |
|---|---|---|
| **Job Seeker** | User registration | ✅ Done |
| | User login and logout | ✅ Done |
| | View available jobs | ✅ Done |
| | Search jobs by keyword and location | ✅ Done |
| | Apply for jobs | ✅ Done |
| | User dashboard | ✅ Done |
| **Employer** | Employer login | ✅ Done |
| | Company profile stored in database | ✅ Done |
| | Post and manage jobs, view applicants | 🔜 Future scope |
| **Admin** | Admin login | ✅ Done |
| | Admin dashboard | ✅ Done |
| | Manage users and approve job posts | 🔜 Future scope |

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Java 21** | Core backend language |
| **Java Servlets** | Request handling and server-side processing |
| **JDBC** (`com.mysql.cj.jdbc.Driver`) | Connects Java to MySQL |
| **MySQL** | Relational database (`online_job_portal`) |
| **HTML, CSS, JavaScript** | Pages, styling and interactivity |
| **Apache Tomcat 10.1.60** | Web server and servlet container |
| **Maven** | Build tool and WAR packaging |
| **Git and GitHub** | Version control and teamwork |

---

## 🏗️ System Architecture

```
┌──────────┐   HTTP    ┌───────────────┐   uses    ┌───────────────┐   JDBC   ┌───────────┐
│ Browser  │ ───────▶  │ Java Servlets │ ───────▶  │ DBConnection  │ ───────▶ │   MySQL   │
│ HTML/CSS │ ◀───────  │  (on Tomcat)  │ ◀───────  │   (util)      │ ◀─────── │ database  │
│   / JS   │  response │ + Model       │           │               │          │           │
└──────────┘           └───────────────┘           └───────────────┘          └───────────┘
```

**Request flow:** the user clicks in the browser, a servlet receives the request, asks `DBConnection` for a JDBC connection, runs the SQL on MySQL, and sends the result back as a page. Each package has one job, so the code stays easy to read and extend.

---

## 🗂️ Project Structure

```
Online-Job-Portal/
│
├── database/
│   ├── database.sql          # Database schema script
│   └── ER_Diagram.png        # Entity relationship diagram
│
├── src/
│   ├── admin/                # AdminDashboard.java, AdminService.java
│   ├── model/                # User, Company, Job, Application, Resume
│   ├── servlet/              # AdminServlet.java and request servlets
│   ├── dao/                  # Data access classes
│   ├── employer/             # Employer module
│   ├── jobseeker/            # Job seeker module
│   ├── filter/               # Request filters
│   └── util/                 # DBConnection.java, DBConnectionTest.java
│
├── web/
│   ├── pages/                # login.html, signup.html, admin-dashboard.html
│   ├── css/                  # Stylesheets
│   ├── js/                   # Scripts
│   ├── images/               # Images and icons
│   └── docs/
│       └── screenshots/      # Screenshots used in this README
│
├── pom.xml                   # Maven configuration (WAR packaging)
└── README.md
```

| Folder | What it holds |
|---|---|
| `model` | Plain Java classes that match the database tables |
| `servlet` | Receives browser requests and sends responses |
| `util` | The single place where the database connection is created |
| `web` | Everything the browser shows |

---

## 🗄️ Database Design

**Database name:** `online_job_portal`  |  **Tables:** 5  |  **Foreign keys:** 6

<p align="center">
  <img src="database/ER_Diagram.png" alt="Entity relationship diagram of the five tables" width="90%">
</p>

| Table | What it stores | Primary key | Foreign keys |
|---|---|---|---|
| `users` | Registered accounts: name, email, password, role, created_at | `user_id` | none |
| `companies` | Employer / company profile: name, description, location, website | `company_id` | `user_id` → `users` |
| `jobs` | Vacancies: title, description, location, salary, job_type, experience_required, posted_at, status | `job_id` | `company_id` → `companies` |
| `resumes` | Resume file details of each user | `resume_id` | `user_id` → `users` |
| `applications` | Which user applied to which job, with status and date | `application_id` | `job_id` → `jobs`, `user_id` → `users`, `resume_id` → `resumes` |

### How the data connects

1. A user registers, and the record is stored in `users`.
2. A company is linked to a user through `companies`.
3. A company posts vacancies, stored in `jobs`.
4. A user uploads a resume, stored in `resumes`.
5. When a user applies, `applications` links the correct user, job and resume through foreign keys.

---

## 🔌 Database Connectivity

Connectivity uses **JDBC** through one class, `util/DBConnection.java`, so the URL, user and driver live in a single place.

```java
public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/online_job_portal";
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

- The **password is never written in the code**. It is read from the environment variable `JOB_PORTAL_DB_PASSWORD`.
- If the variable is missing, the app stops with a clear error instead of connecting with a blank password.
- `DBConnectionTest.java` checks the connection and prints `DATABASE CONNECTION SUCCESSFUL!` when it works.

---

## 🚀 Setup and Installation

### Requirements

| Tool | Version |
|---|---|
| JDK | 21 |
| MySQL Server | 8.x recommended |
| Apache Tomcat | 10.1.x |
| Maven | 3.x |
| Browser | Any modern browser |

### Step 1: Clone the repository

```bash
git clone https://github.com/prashantvaibhav59-creator/Online-Job-Portal.git
cd Online-Job-Portal
```

### Step 2: Create the database

```sql
CREATE DATABASE online_job_portal;
```

Then import the schema:

```bash
mysql -u root -p online_job_portal < database/database.sql
```

> If `database.sql` already creates the database, you can skip the `CREATE DATABASE` line.

### Step 3: Set the database password

The password is read from an environment variable. Set it **before** starting Tomcat or your IDE.

**Windows (PowerShell):**

```powershell
setx JOB_PORTAL_DB_PASSWORD "your_mysql_password"
```

Close and reopen the terminal or IDE after this.

**Linux / macOS:**

```bash
export JOB_PORTAL_DB_PASSWORD="your_mysql_password"
```

### Step 4: Build the WAR

```bash
mvn clean package
```

This creates `target/online-job-portal-1.0-SNAPSHOT.war`.

### Step 5: Deploy on Tomcat

1. Copy the WAR file into Tomcat's `webapps` folder.
2. Start Tomcat (`bin/startup.bat` on Windows, `bin/startup.sh` on Linux/macOS) from the same terminal where the environment variable is set.

### Step 6: Open the application

```
http://localhost:8080/online-job-portal-1.0-SNAPSHOT/
```

Login page: `http://localhost:8080/online-job-portal-1.0-SNAPSHOT/pages/login.html`

---

## 🧪 Testing

| # | Test | Expected result | Result |
|---|---|---|---|
| 1 | Run `DBConnectionTest` | Prints `DATABASE CONNECTION SUCCESSFUL!` | ✅ Pass |
| 2 | Deploy WAR on Tomcat 10.1.60 | App opens at `localhost:8080` | ✅ Pass |
| 3 | Open the home page | Hero, search bar and categories load | ✅ Pass |
| 4 | Latest job opportunities section | Job cards load from the `jobs` table | ✅ Pass |
| 5 | Open the login page | Email and password form is shown | ✅ Pass |
| 6 | Open the sign-up page | Name, email, account type and password form is shown | ✅ Pass |

---

## 🔒 Security

- **No secrets in the repository:** the database password comes from an environment variable.
- **Single connection class:** `DBConnection` has a private constructor and one `getConnection()` method.
- **Fail-safe setup:** a missing password stops the app with a clear error.
- **Data integrity:** a `role` column separates account types, and foreign keys keep records valid.
- **Planned hardening:** BCrypt password hashing, `PreparedStatement` everywhere, a login session filter and input validation.

---

## 👥 Team

**Team Codeforze**

| Member | Role | Responsibilities |
|---|---|---|
| **Prashant Vaibhav** ([@prashantvaibhav59-creator](https://github.com/prashantvaibhav59-creator)) | Team Lead, Backend and Admin | Servlets, admin module, GitHub repository, integration |
| **Deepak Vasisth** | Frontend UI/UX | Home, login and sign-up pages, CSS styling, page layout |
| **Vansh Choudhary** | Database and Connectivity | Schema design, ER diagram, JDBC connection class and test |

---

## 🔮 Future Scope

- **Employer tools:** post and manage jobs, view applicants.
- **Resume upload:** upload resumes and track application status.
- **Admin control:** manage users, approve or remove job posts.
- **Advanced search:** filter by salary, job type and experience.
- **Stronger security:** password hashing and a login session filter.
- **Alerts:** email alerts and job recommendations.

---

<div align="center">

**JobConnect: connecting talent with opportunity.**

[View on GitHub](https://github.com/prashantvaibhav59-creator/Online-Job-Portal)

</div>
