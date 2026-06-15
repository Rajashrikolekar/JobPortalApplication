# 🏢 Job Portal Application

A full-stack **Job Portal REST API** built with **Java & Spring Boot**, designed to connect job seekers with employers. It supports user registration, job listings, applications, and admin management — all secured with JWT authentication and documented via Swagger.

---

## 🚀 Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Security | Spring Security + JWT |
| ORM | Hibernate / Spring Data JPA |
| Database | MySQL 8.0 |
| API Docs | Swagger / OpenAPI 3.0 |
| Build Tool | Maven |
| Containerization | Docker |
| Version Control | Git |

---

## 📋 Features

### 👤 Candidate Module
- Register & Login (JWT based authentication)
- Create and update profile
- Search and filter jobs by title, location, skills
- Apply for jobs
- Track application status

### 🏢 Employer Module
- Register company profile
- Post, update, and delete job listings
- View and manage applications received
- Shortlist / Reject candidates

### 🔐 Security
- JWT Token based Authentication
- Role-based Authorization (ADMIN, EMPLOYER, CANDIDATE)
- Password encryption using BCrypt

### 📄 API Documentation
- Swagger UI integrated
- All endpoints documented with request/response examples

---

## 🗂️ Project Structure

```
job-portal/
├── src/
│   ├── main/
│   │   ├── java/com/jobportal/
│   │   │   ├── controller/       # REST Controllers
│   │   │   ├── service/          # Business Logic
│   │   │   ├── repository/       # JPA Repositories
│   │   │   ├── model/            # Entity Classes
│   │   │   ├── dto/              # Data Transfer Objects
│   │   │   ├── security/         # JWT & Spring Security Config
│   │   │   └── exception/        # Global Exception Handling
│   │   └── resources/
│   │       └── application.properties
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

## 🔗 API Endpoints

### Auth
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login & get JWT token |

### Jobs
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/jobs` | Get all jobs |
| GET | `/api/jobs/{id}` | Get job by ID |
| POST | `/api/jobs` | Post a new job (Employer) |
| PUT | `/api/jobs/{id}` | Update job (Employer) |
| DELETE | `/api/jobs/{id}` | Delete job (Employer) |

### Applications
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/apply/{jobId}` | Apply for a job |
| GET | `/api/applications/my` | Get my applications |
| PUT | `/api/applications/{id}/status` | Update status (Employer) |

---

## ⚙️ How to Run

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0
- Docker (optional)

### 1. Clone the Repository
```bash
git clone https://github.com/rajashri-nilgunde/job-portal.git
cd job-portal
```

### 2. Configure Database
Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

### 3. Run the Application
```bash
mvn clean install
mvn spring-boot:run
```

### 4. Run with Docker
```bash
docker-compose up --build
```

### 5. Access Swagger UI
```
http://localhost:8080/swagger-ui/index.html
```

---

## 📸 Swagger UI Preview

> Swagger UI provides interactive API documentation where all endpoints can be tested directly from the browser.

---

## 🧪 Testing
- Unit tests written using **JUnit 5** and **Mockito**
- Test coverage for service layer and controllers

```bash
mvn test
```

---

## 🌐 Deployment
- Dockerized application ready for cloud deployment
- Compatible with **AWS EC2 / Azure App Service**
- CI/CD pipeline configured using **Jenkins**

---

## 👩‍💻 Author

**Rajashri Nilgunde**  
Java Backend Developer | 4+ Years Experience  
📧 rajashricn1@gmail.com  
🔗 [LinkedIn](https://www.linkedin.com/in/rajashri-nilgunde-238534222/)

---

## 📄 License
This project is open source and available under the [MIT License](LICENSE).
