# <span style="color:#4285F4">AI Resume</span> <span style="color:#34A853">Skill Gap</span> <span style="color:#EA4335">Analyzer</span>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2.1-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/MySQL-Database-blue?style=for-the-badge&logo=mysql" />
  <img src="https://img.shields.io/badge/Google-Gemini%20AI-8E75B2?style=for-the-badge&logo=googlegemini" />
  <img src="https://img.shields.io/badge/JWT-Authentication-black?style=for-the-badge&logo=jsonwebtokens" />
</p>

<p align="center">
  <b>Analyze Your Resume • Identify Skill Gaps • Improve Your Career</b>
</p>

---

## <span style="color:#4285F4">🚀 Project Overview</span>

An AI-powered Resume Skill Gap Analyzer built using Java, Spring Boot, MySQL, and Google Gemini AI.

It analyzes resumes against job descriptions, evaluates ATS compatibility, identifies missing skills, and generates personalized recommendations and learning roadmaps.

## <span style="color:#34A853">✨ Key Features</span>

- 🧠 **AI Resume Analysis**
- 📄 **PDF Resume Upload**
- 🎯 **ATS Score Evaluation**
- 📊 **Job Match Percentage**
- 🟢 **Matched Skills Identification**
- 🔴 **Missing Skills Detection**
- 💡 **AI-Powered Recommendations**
- 🗺️ **Personalized Learning Roadmap**
- 🔐 **JWT Authentication**
- 🔒 **BCrypt Password Encryption**
- ⚙️ **Input Validation**
- 🛡️ **Global Exception Handling**

## <span style="color:#FBBC04">🛠️ Technologies Used</span>

| Technology | Purpose |
|---|---|
| 🟠 Java 21 | Backend programming |
| 🟢 Spring Boot | Backend framework |
| 🔵 Spring Security | Application security |
| ⚫ JWT | Token authentication |
| 🔷 MySQL | Database |
| 🟣 Google Gemini AI | AI analysis |
| 📄 Apache PDFBox | PDF extraction |
| 🟤 Maven | Build management |
| 🟩 Postman | API testing |

## <span style="color:#EA4335">📸 Project Screenshots</span>

Add your 10 screenshots under the following headings:

### <span style="color:#4285F4">1. Project Structure</span>

### <span style="color:#34A853">2. Application Running Successfully</span>

### <span style="color:#FBBC04">3. Health Check API</span>

### <span style="color:#EA4335">4. User Registration</span>

### <span style="color:#8E75B2">5. User Login and JWT Token</span>

### <span style="color:#4285F4">6. Resume Analysis API</span>

### <span style="color:#34A853">7. PDF Resume Upload</span>

### <span style="color:#FBBC04">8. ATS Score and Match Percentage</span>

### <span style="color:#EA4335">9. Matched and Missing Skills</span>

### <span style="color:#8E75B2">10. AI Recommendations and Learning Roadmap</span>

## <span style="color:#4285F4">📥 Download and Installation</span>

### Option 1: Download ZIP

1. Open the GitHub repository.
2. Click **Code**.
3. Select **Download ZIP**.
4. Extract the project.
5. Open it in IntelliJ IDEA or Eclipse.

### Option 2: Clone Repository

```bash
git clone https://github.com/Megha-mahajan27/AI-Resume-Skill-Gap-Analyzer.git
cd AI-Resume-Skill-Gap-Analyzer
```

## <span style="color:#34A853">⚙️ Configuration</span>

Before running the application:

1. Install JDK 21 and MySQL.
2. Create the database `ai_resume_analyzer_db`.
3. Configure your local MySQL username and password in `application.properties`.
4. Set your own Google Gemini API key using `GEMINI_API_KEY`.
5. Configure a secure JWT signing secret.

Never upload API keys, passwords, or JWT secrets to GitHub.

## <span style="color:#FBBC04">▶️ Run the Application</span>

Build:

```cmd
mvnw.cmd clean install
```

Run:

```cmd
mvnw.cmd spring-boot:run
```

Application URL:

```text
http://localhost:8091
```

## <span style="color:#EA4335">🔗 API Endpoints</span>

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/resume/health` | Health check |
| POST | `/api/auth/register` | User registration |
| POST | `/api/auth/login` | User login |
| POST | `/api/resume/analyze` | Text resume analysis |
| POST | `/api/resume/analyze-pdf` | PDF resume analysis |

Protected endpoints require a valid JWT Bearer token.

## <span style="color:#8E75B2">💼 Project Uses</span>

- Helps job seekers identify missing skills.
- Evaluates resume compatibility with job descriptions.
- Provides AI-generated improvement suggestions.
- Helps candidates plan their learning journey.
- Supports better job application preparation.

## <span style="color:#4285F4">🔮 Future Enhancements</span>

- DOCX resume support.
- Resume version comparison.
- Job role recommendations.
- Resume improvement generator.
- Learning resource recommendations.
- Resume analysis history.
- Multiple job description matching.
- Interview question generation.
- PDF report export.
- Cloud deployment.

## <span style="color:#34A853">⚠️ Important Notes</span>

- Internet access is required for Gemini AI requests.
- A valid Gemini API key is required.
- MySQL must be running.
- AI-generated scores and recommendations are estimates, not hiring guarantees.

---

<p align="center">
  <b>Built with Java, Spring Boot, MySQL and Google Gemini AI</b>
</p>
