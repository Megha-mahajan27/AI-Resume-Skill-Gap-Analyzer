# AI Resume Skill Gap Analyzer

An AI-powered Resume Skill Gap Analyzer built using Java, Spring Boot, MySQL, and Google Gemini AI. The application analyzes resumes against job descriptions, evaluates ATS compatibility, identifies missing skills, and generates personalized recommendations and learning roadmaps.

## Project Overview

Finding the right job requires more than just having a resume. Candidates need to understand whether their skills match a particular job description.

The AI Resume Skill Gap Analyzer helps candidates understand their resume strengths and weaknesses by comparing their resume with a target job description using AI.

It supports both text-based resume analysis and PDF resume uploads. User registration and login are protected using JWT authentication.

## Features

- **AI Resume Analysis:** Uses Google Gemini AI to analyze resume content.
- **PDF Resume Upload:** Upload PDF resumes directly for analysis.
- **ATS Score:** Evaluates resume compatibility with the job description.
- **Match Percentage:** Estimates how closely the resume matches the target role.
- **Matched Skills:** Identifies skills already present in the resume.
- **Missing Skills:** Highlights important skills missing from the resume.
- **Additional Skills:** Identifies other skills found in the resume.
- **AI Recommendations:** Provides suggestions to improve the resume.
- **Learning Roadmap:** Generates a learning roadmap based on skill gaps.
- **User Registration:** Allows new users to create accounts.
- **JWT Authentication:** Protects resume analysis endpoints.
- **Password Encryption:** Stores passwords using BCrypt hashing.
- **Input Validation:** Validates incoming API requests.
- **Global Exception Handling:** Handles application errors consistently.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot 4.2.1 | Backend framework |
| Spring Web MVC | REST API development |
| Spring Security | Application security |
| JWT | Token-based authentication |
| Spring Data JPA | Database operations |
| MySQL | Database |
| Google Gemini AI | AI-powered resume analysis |
| Apache PDFBox | PDF text extraction |
| Maven | Dependency management |
| Postman | API testing |

## Screenshots

Add your 10 actual project screenshots inside the `screenshots` folder using the filenames below.

### 1. Project Structure

![Project Structure](screenshots/01-project-structure.png)

### 2. Application Running Successfully

![Application Running](screenshots/02-application-running.png)

### 3. Health Check API

![Health Check](screenshots/03-health-check.png)

### 4. User Registration

![User Registration](screenshots/04-user-registration.png)

### 5. User Login and JWT Token

![User Login](screenshots/05-user-login.png)

### 6. Resume Analysis API

![Resume Analysis](screenshots/06-resume-analysis.png)

### 7. PDF Resume Upload

![PDF Upload](screenshots/07-pdf-upload.png)

### 8. ATS Score and Match Percentage

![ATS Score](screenshots/08-ats-score.png)

### 9. Matched and Missing Skills

![Skill Gap Analysis](screenshots/09-skill-gap-analysis.png)

### 10. AI Recommendations and Learning Roadmap

![AI Recommendations](screenshots/10-ai-recommendations.png)

## How to Download the Project

You can download the complete source code from GitHub.

### Option 1: Download ZIP

1. Open this repository:
   https://github.com/Megha-mahajan27/AI-Resume-Skill-Gap-Analyzer
2. Click the green **Code** button.
3. Select **Download ZIP**.
4. Extract the downloaded ZIP file.
5. Open the extracted project folder in your IDE.

### Option 2: Clone Using Git

Open CMD or terminal and run:

```bash
git clone https://github.com/Megha-mahajan27/AI-Resume-Skill-Gap-Analyzer.git
```

Move into the project directory:

```bash
cd AI-Resume-Skill-Gap-Analyzer
```

## Requirements

Install the following before running the application:

- JDK 21
- MySQL Server
- IntelliJ IDEA, Eclipse, or another Java IDE
- Git
- Google Gemini API key
- Postman (for API testing)

## Changes Required Before Running

After downloading or cloning the project, configure your local environment.

### 1. Create the MySQL Database

Open MySQL Workbench or MySQL command line and execute:

```sql
CREATE DATABASE ai_resume_analyzer_db;
```

### 2. Configure Database Connection

Open:

`src/main/resources/application.properties`

Update your MySQL username and password with your own local database credentials.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ai_resume_analyzer_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 3. Configure Google Gemini API Key

Generate your API key through Google AI Studio:

https://aistudio.google.com/

Set the environment variable in Windows CMD:

```cmd
set GEMINI_API_KEY=YOUR_GEMINI_API_KEY
```

The current application configuration reads it through:

```properties
gemini.api.key=${GEMINI_API_KEY:}
```

Keep your API key private. Never upload it to GitHub.

### 4. Check the JWT Configuration

The current project includes JWT authentication. Before deploying your own copy, replace the development signing key in `JWTService.java` with a securely generated secret stored in an environment variable. Never publish a signing secret in source code.

## How to Run the Application

### Step 1: Open the Project

Open the cloned or extracted project folder in IntelliJ IDEA or Eclipse.

### Step 2: Check Java Version

Make sure JDK 21 is configured.

```bash
java -version
```

### Step 3: Build the Project

On Windows CMD:

```cmd
mvnw.cmd clean install
```

### Step 4: Run the Application

```cmd
mvnw.cmd spring-boot:run
```

The application runs on:

`http://localhost:8091`

Wait until Spring Boot starts successfully.

## API Endpoints

Base URL:

`http://localhost:8091`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/resume/health` | Check application health |
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and receive JWT |
| POST | `/api/resume/analyze` | Analyze resume text |
| POST | `/api/resume/analyze-pdf` | Upload and analyze a PDF resume |

### Authentication Flow

1. Register a new user.
2. Login using the registered email and password.
3. Copy the JWT token returned by the login API.
4. For protected resume analysis endpoints, open the Authorization tab in Postman.
5. Select Bearer Token and paste the token.
6. Send the API request.

### Testing with Postman

**Registration**

`POST /api/auth/register`

Example request:

```json
{
  "name": "Test User",
  "email": "test@example.com",
  "password": "Password123"
}
```

**Login**

`POST /api/auth/login`

Example request:

```json
{
  "email": "test@example.com",
  "password": "Password123"
}
```

Use the returned JWT token for protected endpoints.

Resume Analysis

`POST /api/resume/analyze`

Select Body → raw → JSON and provide the fields defined in `ResumeAnalysisRequest.java`.

PDF Resume Analysis

`POST /api/resume/analyze-pdf`

Select Body → form-data:

- `file`: Select your PDF resume.
- `jobDescription`: Enter the target job description.

Add the Bearer token in the Authorization tab.

## How This Project Is Useful

### For Job Seekers

- Understand whether a resume matches a particular job.
- Identify missing technical skills.
- Improve resume content based on AI recommendations.
- Understand ATS compatibility.
- Get a personalized learning roadmap.
- Prepare for specific job roles more effectively.

### For Learning and Career Preparation

- Understand the relationship between job requirements and candidate skills.
- Identify areas that require additional learning.
- Prepare a focused skill-development plan.
- Improve resume quality before applying for jobs.

## Future Enhancements

The following features can be considered for future versions:

1. **Multiple Resume Format Support:** Support DOCX and additional document formats.
2. **Resume Version Comparison:** Compare different versions of a resume.
3. **Job Role Recommendations:** Recommend suitable job roles based on existing skills.
4. **Resume Improvement Generator:** Suggest improved resume bullet points.
5. **Skill Learning Resources:** Recommend courses and learning resources for missing skills.
6. **Resume History:** Maintain a history of previous resume analyses.
7. **Job Description Matching:** Analyze one resume against multiple job descriptions.
8. **Interview Preparation:** Generate interview questions based on missing skills.
9. **Export Analysis Report:** Download the AI analysis as a PDF report.
10. **Deployment:** Deploy the application using cloud infrastructure.

## Important Notes

- A working internet connection is required for Google Gemini AI requests.
- A valid Gemini API key is required for AI analysis.
- MySQL must be running before starting the application.
- Use your own database credentials and API key.
- Do not commit API keys, passwords, or JWT secrets to GitHub.
- ATS scores and AI-generated recommendations are estimates and should be reviewed by the candidate.

## License

This project is available for learning, experimentation, and educational purposes. Check the repository's licensing terms before redistributing or using it commercially.
