# Online Job Portal – JobConnect

## 1. Project Overview

**JobConnect** is a Java-based web application that connects job seekers with employment opportunities. Users can register, log in, explore available jobs, search for suitable positions and apply for jobs.

The project also includes basic employer login functionality and an admin dashboard.

## 2. Project Objectives

- Provide an online platform for job seekers.
- Make job searching and applying easier.
- Provide separate access for users, employers and administrators.
- Store and manage job-related information using MySQL.
- Simplify the recruitment process.

## 3. Features

### Job Seeker Module
- User Registration
- User Login
- View Available Jobs
- Search Jobs
- Apply for Jobs
- User Dashboard
- Logout

### Employer Module
- Employer Login

### Admin Module
- Admin Dashboard

*Note: Advanced employer features, such as posting and managing jobs, are part of the future scope.*

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| Java Servlets | Server-side processing |
| JDBC | Database connectivity |
| MySQL | Database management |
| HTML | Webpage structure |
| CSS | Styling and design |
| JavaScript | Frontend interactivity |
| Apache Tomcat 10.1.60 | Web server |
| Maven | Build and dependency management |
| GitHub | Version control and collaboration |

## 5. Project Architecture

The application follows this basic flow:

**User Browser → Java Servlets → Model / DAO → DBConnection → MySQL Database**

- The browser displays the user interface.
- Servlets handle incoming requests.
- Model and DAO components manage application data and database operations.
- DBConnection establishes the connection with MySQL.

## 6. Database Design

The project uses a MySQL database named `online_job_portal`.

It contains five main tables:

1. `users` – Stores user information.
2. `companies` – Stores employer/company information.
3. `jobs` – Stores job details.
4. `applications` – Stores job application information.
5. `resumes` – Stores resume information.

The database contains primary keys and foreign-key relationships to maintain data integrity.

## 7. Requirements

Before running the project, install:

- JDK 21
- MySQL Server and MySQL Workbench
- Apache Tomcat 10.1.60
- Apache Maven
- VS Code or another Java IDE
- A web browser

## 8. How to Run the Project

### Step 1: Clone the Repository

```bash
git clone https://github.com/prashantvaibhav59-creator/Online-Job-Portal.git
```

### Step 2: Open the Project

Open the downloaded project folder in VS Code.

### Step 3: Configure the Database

1. Start MySQL Server.
2. Open MySQL Workbench.
3. Create a database named `online_job_portal`.
4. Import the SQL script available in the project's `database` folder.

### Step 4: Configure the Database Password

The application reads the MySQL password from an environment variable named `JOB_PORTAL_DB_PASSWORD`.

In Windows PowerShell, run:

```powershell
$env:JOB_PORTAL_DB_PASSWORD="your_mysql_password"
```

Replace `your_mysql_password` with your own MySQL password.

Do not upload your actual database password to GitHub.

### Step 5: Build the Project

Open PowerShell in the project root folder and run:

```bash
mvn clean package
```

Maven will build the project and generate a WAR file inside the `target` folder.

### Step 6: Deploy on Apache Tomcat

1. Start Apache Tomcat 10.1.60.
2. Deploy the generated WAR file to Tomcat's `webapps` folder.
3. Wait for Tomcat to start successfully.

Make sure Tomcat is started with the database password environment variable available to it.

### Step 7: Open the Application

Open the following URL in your browser:

```text
http://localhost:8080/online-job-portal-1.0-SNAPSHOT/
```

## 9. Testing and Verification

The following checks have been performed during development:

| Test | Status |
|---|---|
| MySQL JDBC connection test | Successful |
| Maven WAR build | Successful |
| Tomcat deployment | Successful |
| Home page loading | Tested |
| Job listing page loading | Tested with database data |
| Registration and login pages | Pages opened |
| Full registration, login and application workflows | Require end-to-end verification |

## 10. Team Members and Contributions

### 1. Prashant Vaibhav – Backend Developer
- Managed the project repository on GitHub.
- Worked on Java Servlets and the admin module.
- Developed admin login and dashboard functionality.
- Worked on backend and database integration.
- Maintained project documentation and README.

### 2. Deepak Vasisth – Frontend Developer
- Worked on frontend UI and UX.
- Designed home, login and signup pages.
- Worked on CSS and webpage layouts.
- Helped with screenshots and user-interface testing.

### 3. Vansh Choudhary – Database and Connectivity Developer
- Designed the MySQL database schema.
- Worked on five database tables and their relationships.
- Prepared the Entity Relationship (ER) diagram.
- Developed the JDBC database connection class.
- Tested database connectivity.

## 11. Future Scope

The project can be improved further by adding:

- Employer job posting and job management.
- Viewing and managing job applicants.
- Resume upload and tracking.
- Advanced admin management.
- Improved job search and filtering.
- Stronger password security and input validation.
- Job alerts and recommendations.

## 12. GitHub Repository

[Online Job Portal – GitHub](https://github.com/prashantvaibhav59-creator/Online-Job-Portal)

## 13. Conclusion

JobConnect provides a foundation for an online recruitment platform. It allows job seekers to register, log in, browse available jobs and apply for suitable opportunities. The project uses Java, Servlets, JDBC, MySQL and Apache Tomcat to provide database-driven web application functionality.
