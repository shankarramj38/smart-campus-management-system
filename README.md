# Smart Campus Resource & Issue Management System

A web-based campus management application developed using **Java, Spring Boot, PostgreSQL, HTML, CSS, and JavaScript**. The system helps students book campus resources and report issues, while administrators can manage resources, bookings, students, and reported issues.

## Features

### Student Portal
- Student registration and login
- View available campus resources
- Book campus resources
- View personal booking history
- Report campus-related issues
- Track issue status through the dashboard

### Admin Portal
- Secure admin login
- View and manage registered students
- Add, update, view, and delete resources
- View and manage student bookings
- Approve or reject booking requests
- View and update reported issue statuses
- Dashboard with summary statistics and recent activities

## Technologies Used

| Category | Technologies |
|---|---|
| Backend | Java, Spring Boot |
| Database | PostgreSQL |
| Frontend | HTML, CSS, JavaScript |
| Security | Spring Security, BCrypt |
| Build Tool | Maven |
| API Testing | Postman |
| IDE | IntelliJ IDEA |

## Project Structure

```text
smart-campus-management-system/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── campus_management/
│       └── resources/
│           └── application.properties
│
├── Frontend/
│   ├── index.html
│   ├── login.html
│   ├── register.html
│   ├── dashboard.html
│   ├── resources.html
│   ├── bookings.html
│   ├── issues.html
│   ├── admin-login.html
│   └── ...
│
├── pom.xml
├── mvnw
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

Install the following before running the project:

- Java JDK 17 or later
- PostgreSQL
- IntelliJ IDEA or another Java IDE
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/shankarramj38/smart-campus-management-system.git
```

### 2. Configure PostgreSQL

Create a PostgreSQL database named:

```sql
CREATE DATABASE campus_management;
```

Configure the database connection using environment variables:

```text
DB_URL=jdbc:postgresql://localhost:5432/campus_management
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

### 3. Run the Backend

Open the project in IntelliJ IDEA and run:

`CampusManagementApplication.java`

The Spring Boot backend runs at:

```text
http://localhost:8080
```

### 4. Run the Frontend

Open the following file in your browser:

```text
Frontend/index.html
```

Use the Student Portal or Admin Portal to access the respective interfaces.

## Application Modules

1. Student Management
2. Resource Management
3. Resource Booking
4. Issue Management
5. Admin Dashboard
6. Student Dashboard
7. Authentication and Authorization

## Learning Outcomes

Through this project, I gained practical experience in:

- Developing REST APIs using Spring Boot
- Integrating PostgreSQL with a Java backend
- Implementing authentication and authorization
- Performing CRUD operations
- Connecting frontend applications with backend APIs
- Testing REST APIs using Postman
- Managing source code using Git and GitHub

## Application Screenshots

### Welcome Page
![Welcome Page](screenshots/welcome.png)

### Student Login
![Student Login](screenshots/student-login.png)

### Student Login
![Student Login](screenshots/student-login.png)

### Student Dashboard
![Student Dashboard](screenshots/student-dashboard.png)

### Admin Login
![Admin Login](screenshots/admin-login.png)

### Admin Dashboard
![Admin Dashboard](screenshots/admin-dashboard.png)

### Admin Recent Activity
![Admin Recent Activity](screenshots/admin-recent-activity.png)

## Author

**J Shankar Ram**

B.Tech – Information Technology

GitHub: [shankarramj38](https://github.com/shankarramj38)

---

*This project was developed for learning and practical application of full-stack development concepts.*
