# HotDev Jobs — Job Portal

A full-stack job portal built with **Spring Boot** and **Thymeleaf**. Recruiters can post jobs, manage their company profile, and review applicants. Job seekers can search listings, apply, save jobs, and maintain a profile with skills and a resume.

The UI is branded as **hotdevjobs.com**.

## Features

### Authentication & Accounts
- Register as a **Recruiter** or **Job Seeker**
- Email/password login with BCrypt hashing
- Role-based access via Spring Security (`Recruiter`, `Job Seeker`)
- Automatic profile creation on registration
- Post-login redirect to `/dashboard/`

### Job Seekers
- Search and filter jobs on the dashboard (title, location, employment type, remote/office, date posted)
- View job details at `/job-details-apply/{id}`
- Apply to jobs
- Save jobs for later and view them at `/saved-jobs/`
- Edit profile at `/job-seeker-profile/` with:
  - Personal details and work authorization
  - Skills (name, experience level, years)
  - Profile photo and resume (PDF) upload
- Download resumes via `/job-seeker-profile/downloadResume`

### Recruiters
- Post new jobs at `/dashboard/add` (rich-text description via Summernote)
- Edit existing job postings
- View posted jobs with candidate application counts on the dashboard
- View applicant lists on individual job detail pages
- Edit recruiter profile at `/recruiter-profile/` with optional photo upload

## Tech Stack

| Layer | Technology |
|-------|------------|
| Backend | Java 25, Spring Boot 4.1.0 |
| Web | Spring Web MVC, Thymeleaf |
| Security | Spring Security 6, Thymeleaf Spring Security extras |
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

```sql
CREATE DATABASE jobportal;
CREATE USER 'jobportal'@'localhost' IDENTIFIED BY 'jobportal';
GRANT ALL PRIVILEGES ON jobportal.* TO 'jobportal'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Configure the application

Database settings are in `src/main/resources/application.properties`:

```properties
spring.application.name=jobportal
spring.datasource.username=jobportal
spring.datasource.password=jobportal
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
```

For local development, add:

```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Seed user types

After the schema is created, insert the required user types:

```sql
INSERT INTO users_type (user_type_id, user_type_name) VALUES (1, 'Recruiter');
INSERT INTO users_type (user_type_id, user_type_name) VALUES (2, 'Job Seeker');
```

Registration maps `userTypeId = 1` to recruiters; any other type ID creates a job seeker profile.

### 5. Run the application

```bash
mvn spring-boot:run
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/jobportal-0.0.1-SNAPSHOT.jar
```

The app runs at **http://localhost:8080** by default.

### 6. Run tests

```bash
mvn test
```

## Routes

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/` | Landing page |
| GET | `/register` | Registration form |
| POST | `/register/new` | Create account |
| GET | `/login` | Login page |
| GET | `/logout` | Sign out |
| GET | `/dashboard/` | Dashboard with job search and listings |
| GET | `/dashboard/add` | Post a new job (recruiter) |
| POST | `/dashboard/addNew` | Submit new job |
| POST | `/dashboard/edit/{id}` | Edit an existing job |
| GET | `/job-details-apply/{id}` | Job detail page |
| POST | `/job-details/apply/{id}` | Apply to a job |
| POST | `/job-details/save/{id}` | Save a job |
| GET | `/saved-jobs/` | View saved jobs |
| GET | `/job-seeker-profile/` | Edit job seeker profile |
| POST | `/job-seeker-profile/addNew` | Save job seeker profile |
| GET | `/job-seeker-profile/{id}` | View a candidate profile |
| GET | `/job-seeker-profile/downloadResume` | Download a resume file |
| GET | `/recruiter-profile/` | Edit recruiter profile |
| POST | `/recruiter-profile/addNew` | Save recruiter profile |

### Dashboard search parameters

The dashboard accepts optional query parameters for filtering:

| Parameter | Description |
|-----------|-------------|
| `job` | Job title keyword |
| `location` | City, state, or country |
| `partTime`, `fullTime`, `freelance` | Employment type filters |
| `remoteOnly`, `officeOnly`, `partialRemote` | Work arrangement filters |
| `today`, `days7`, `days30` | Date posted filters |

## Project Structure

```
src/main/java/com/projects/jobportal/
├── config/          # Security, MVC, auth success handler
├── controller/      # Web controllers
├── entity/          # JPA entities and DTOs
├── repository/      # Spring Data repositories
├── services/        # Business logic
└── util/            # User details, file upload/download helpers

src/main/resources/
├── templates/       # Thymeleaf HTML views
├── static/          # CSS, JS, Summernote assets
└── application.properties
```

## Data Model

| Entity | Purpose |
|--------|---------|
| `Users` | Account credentials and user type |
| `UsersType` | `Recruiter` or `Job Seeker` |
| `RecruiterProfile` | Recruiter name, location, company, photo |
| `JobSeekerProfile` | Candidate details, resume, photo, skills |
| `Skills` | Skills linked to a job seeker profile |
| `JobPostActivity` | Job listings |
| `JobCompany` | Company linked to a job |
| `JobLocation` | Location linked to a job |
| `JobSeekerApply` | Job applications (unique per user/job) |
| `JobSeekerSave` | Saved jobs (unique per user/job) |

## File Uploads

Uploaded files are stored on the local filesystem:

| Type | Path |
|------|------|
| Recruiter photos | `photos/recruiter/{userId}/` |
| Candidate photos & resumes | `photos/candidate/{userId}/` |

`MvcConfig` maps `/photos/**` to the local `photos/` directory. Ensure `MvcConfig` is registered as a Spring `@Configuration` bean for uploads to be served correctly.

## Development Notes

- CSRF protection is disabled in `WebSecurityConfig`.
- The home page search form posts to `/global-search/`, which is allowed by security config but has no controller — use `/dashboard/` with search query parameters after logging in, or add a redirect controller for anonymous search.
- Job seeker dashboard listings show **Applied** and **Saved** badges based on the current user's activity.
- Recruiters see candidate counts and applicant lists on job detail pages.

## License

This project is provided as-is for learning and development purposes.
