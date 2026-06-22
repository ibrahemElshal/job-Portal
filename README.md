# HotDev Jobs — Job Portal

A full-stack job portal built with **Spring Boot** and **Thymeleaf**. The application connects recruiters and job seekers: recruiters can post jobs and manage their company profile, while job seekers can browse listings and view job details.

The UI is branded as **hotdevjobs.com**.

## Features

### Job Seekers
- Register and log in with email and password
- Dashboard with job search results
- View individual job details (`/job-details-apply/{id}`)
- Profile support (entity layer in place; profile UI routes are referenced in templates)

### Recruiters
- Register and log in as a recruiter
- Post new jobs with title, type, salary, location, company, and rich-text description (Summernote editor)
- View posted jobs and candidate application counts on the dashboard
- Edit recruiter profile with optional photo upload

### Security
- Spring Security form-based authentication
- BCrypt password hashing
- Role-based access (`Recruiter` and `Job Seeker`)
- Post-login redirect to `/dashboard/`

## Tech Stack

| Layer | Technology |
|-------|------------|
| Backend | Java 25, Spring Boot 4.1.0 |
| Web | Spring Web MVC, Thymeleaf |
| Security | Spring Security 6 |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL |
| Frontend | Bootstrap 5, jQuery, Font Awesome, Summernote |
| Build | Maven |
| Utilities | Lombok |

## Prerequisites

- **JDK 25**
- **Maven 3.9+**
- **MySQL 8+**

## Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
cd jobportal
```

### 2. Create the database

In MySQL, create the database and a dedicated user:

```sql
CREATE DATABASE jobportal;
CREATE USER 'jobportal'@'localhost' IDENTIFIED BY 'jobportal';
GRANT ALL PRIVILEGES ON jobportal.* TO 'jobportal'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Seed user types

The app expects two user types in the `users_type` table. After the schema is created (see step 4), insert:

```sql
INSERT INTO users_type (user_type_id, user_type_name) VALUES (1, 'Recruiter');
INSERT INTO users_type (user_type_id, user_type_name) VALUES (2, 'Job Seeker');
```

> **Note:** Registration assigns `userTypeId = 1` to recruiters and any other value to job seekers.

### 4. Configure the application

Database settings live in `src/main/resources/application.properties`:

```properties
spring.application.name=jobportal
spring.datasource.username=jobportal
spring.datasource.password=jobportal
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
```

For local development, you may want to add:

```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 5. Run the application

```bash
mvn spring-boot:run
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/jobportal-0.0.1-SNAPSHOT.jar
```

The app starts on **http://localhost:8080** by default.

### 6. Run tests

```bash
mvn test
```

## Usage

| URL | Description |
|-----|-------------|
| `/` | Landing page with job/location search form |
| `/register` | Create a recruiter or job seeker account |
| `/login` | Sign in |
| `/logout` | Sign out |
| `/dashboard/` | Role-based dashboard (requires authentication) |
| `/dashboard/add` | Post a new job (recruiters) |
| `/recruiter-profile/` | Edit recruiter profile |
| `/job-details-apply/{id}` | View a job posting |

## Project Structure

```
src/main/java/com/projects/jobportal/
├── config/          # Security, MVC, and auth handlers
├── controller/      # Web controllers
├── entity/          # JPA entities and DTOs
├── repository/      # Spring Data repositories
├── services/        # Business logic
└── util/            # User details, file upload helpers

src/main/resources/
├── templates/       # Thymeleaf HTML views
├── static/          # CSS, JS, Summernote assets
└── application.properties
```

Uploaded recruiter photos are stored under `photos/recruiter/{userId}/` and served via a custom resource handler.

## Key Entities

- **Users** — account credentials and user type
- **UsersType** — `Recruiter` or `Job Seeker`
- **RecruiterProfile** / **JobSeekerProfile** — role-specific profile data
- **JobPostActivity** — job listings
- **JobCompany** / **JobLocation** — company and location details linked to jobs
- **Skills** — skills associated with job seeker profiles

## Development Notes

- CSRF protection is currently disabled in `WebSecurityConfig`.
- The home page search form posts to `/global-search/`, which is permitted by security config but does not yet have a controller implementation.
- Dashboard navigation links for saved jobs and job seeker profile editing are present in templates but not yet wired to controllers.
- `MvcConfig` handles serving uploaded files from the `photos/` directory.

## License

This project is provided as-is for learning and development purposes. Add a license file if you plan to distribute it.
