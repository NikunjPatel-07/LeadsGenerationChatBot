# LeadsGuru AI Chatbot - Complete Setup Guide

## Prerequisites

- **Java 21+** (Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use [SDKMAN](https://sdkman.io/))
- **Maven 3.9+** (Download from [maven.apache.org](https://maven.apache.org/download.cgi))
- **PostgreSQL 16+** (Download from [postgresql.org](https://www.postgresql.org/download/))
- **OpenAI API Key** (Get from [platform.openai.com](https://platform.openai.com/))
- **Git** (for version control)
- **Docker** (optional, for containerized deployment)

## Step-by-Step Local Setup

### 1. Clone and Navigate
```bash
git clone <your-repo-url>
cd leadsguru-chatbot
```

### 2. Configure Database

#### Option A: Local PostgreSQL
```bash
# Create database
psql -U postgres -c "CREATE DATABASE leadsguru;"

# Create user (optional)
psql -U postgres -c "CREATE USER leadsguru WITH PASSWORD 'your_password';"
psql -U postgres -c "GRANT ALL PRIVILEGES ON DATABASE leadsguru TO leadsguru;"
```

#### Option B: Docker PostgreSQL
```bash
docker run -d \
  --name leadsguru-db \
  -e POSTGRES_DB=leadsguru \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  postgres:16-alpine
```

### 3. Configure Environment Variables

Create a `.env` file in the project root:

```env
# Database
DATABASE_URL=jdbc:postgresql://localhost:5432/leadsguru
DB_USERNAME=postgres
DB_PASSWORD=postgres

# Security (generate a strong secret)
JWT_SECRET=your-super-secret-jwt-key-minimum-32-characters-long

# AI (required for chatbot functionality)
OPENAI_API_KEY=sk-your-openai-api-key-here

# Admin (change these in production!)
ADMIN_EMAIL=admin@leadsguru.com
ADMIN_PASSWORD=admin123
```

### 4. Build and Run

#### Using Maven
```bash
# Build
./mvnw clean package -DskipTests

# Run
./mvnw spring-boot:run
```

#### Using Docker Compose
```bash
docker-compose up -d
```

### 5. Verify Installation

Open your browser and navigate to:
- **Application**: http://localhost:8080
- **Health Check**: http://localhost:8080/actuator/health
- **API Docs**: See `API.md` in project root

### 6. Default Login Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@leadsguru.com | admin123 |

**Important**: Change the admin password immediately after first login!

## Project Structure

```
leadsguru-chatbot/
├── src/
│   ├── main/
│   │   ├── java/com/leadsguru/chatbot/
│   │   │   ├── LeadsGuruChatbotApplication.java
│   │   │   ├── config/          # Security, Web, JWT Config
│   │   │   ├── controller/
│   │   │   │   ├── api/         # REST API Controllers
│   │   │   │   └── web/         # Thymeleaf Page Controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # JPA Entities
│   │   │   ├── exception/       # Global Exception Handler
│   │   │   ├── repository/      # Spring Data Repositories
│   │   │   ├── security/        # JWT, Authentication
│   │   │   ├── service/         # Business Logic Interfaces
│   │   │   ├── service/impl/    # Service Implementations
│   │   │   └── util/            # Data Initializer
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── db/migration/    # Flyway SQL Migrations
│   │       ├── static/
│   │       │   ├── css/         # styles.css, admin.css
│   │       │   └── js/          # main.js, admin.js
│   │       └── templates/
│   │           ├── fragments/
│   │           │   └── layout.html
│   │           ├── admin/
│   │           │   └── dashboard.html
│   │           ├── index.html
│   │           ├── about.html
│   │           ├── services.html
│   │           ├── affiliate.html
│   │           ├── pricing.html
│   │           ├── faq.html
│   │           ├── contact.html
│   │           ├── login.html
│   │           └── register.html
│   └── test/                    # Unit & Integration Tests
├── docker/
├── .github/workflows/            # CI/CD Pipeline
├── Dockerfile
├── docker-compose.yml
├── render.yaml                  # Render.com Blueprint
├── pom.xml
├── README.md
├── API.md                       # API Documentation
├── DEPLOYMENT.md                # Deployment Guide
├── SETUP.md                     # This file
└── LICENSE
```

## Key Features Implemented

### Backend (Spring Boot 3.2)
- **REST API** with full CRUD operations
- **JWT Authentication** with role-based access control
- **AI Chatbot** powered by OpenAI GPT-4o-mini via Spring AI
- **PostgreSQL Database** with Flyway migrations
- **Lead Capture System** with status tracking
- **Admin Dashboard** with real-time statistics
- **FAQ Management** with search and categorization
- **Contact Form** handling
- **Global Exception Handling**
- **CORS Configuration**
- **Actuator Health Checks**

### Frontend (Thymeleaf + Vanilla JS)
- **Responsive Design** mobile-first approach
- **Dark/Light Mode** with persistent preference
- **AI Chatbot Widget** with typing animation
- **FAQ Accordion** with category filtering
- **Pricing Toggle** monthly/annual
- **Smooth Scroll Animations**
- **Toast Notifications**
- **Form Validation**
- **SEO Optimized** meta tags and structured data

### Security
- **BCrypt Password Encoding** (strength 12)
- **JWT Tokens** with 24h expiration
- **Role-Based Access** (USER, ADMIN, AFFILIATE)
- **CORS Protection**
- **Input Validation** with Bean Validation
- **SQL Injection Protection** via JPA/Hibernate

### DevOps
- **Docker** multi-stage build
- **Docker Compose** for local development
- **Render.com** blueprint for one-click deploy
- **GitHub Actions** CI/CD pipeline
- **Flyway** database migrations

## Configuration Reference

### application.properties

| Property | Description | Default |
|----------|-------------|---------|
| `server.port` | Application port | 8080 |
| `spring.datasource.url` | Database URL | jdbc:postgresql://localhost:5432/leadsguru |
| `spring.jpa.hibernate.ddl-auto` | Schema strategy | validate |
| `spring.ai.openai.chat.options.model` | AI Model | gpt-4o-mini |
| `app.jwt.expiration-ms` | Token expiry | 86400000 (24h) |
| `app.chatbot.max-history` | Chat context | 10 messages |

## Troubleshooting

### Port Already in Use
```bash
# Find process using port 8080
lsof -i :8080
# Kill process
kill -9 <PID>
```

### Database Connection Failed
1. Verify PostgreSQL is running: `pg_isready`
2. Check credentials in `.env`
3. Ensure database `leadsguru` exists
4. Check firewall settings

### AI Chatbot Not Responding
1. Verify `OPENAI_API_KEY` is set correctly
2. Check API key has available quota
3. Review application logs for errors
4. Ensure network allows outbound HTTPS

### Build Failures
```bash
# Clean build
./mvnw clean compile

# Skip tests
./mvnw package -DskipTests

# Verbose output
./mvnw package -X
```

## Next Steps

1. **Customize Content**: Update FAQ questions, testimonials, and service descriptions in `DataInitializer.java`
2. **Styling**: Modify CSS variables in `styles.css` for brand colors
3. **Integrations**: Add email service (SendGrid/Mailgun) for lead notifications
4. **Analytics**: Add Google Analytics or Plausible tracking
5. **Custom Domain**: Configure in Render dashboard after deployment

## Support

- **Documentation**: See `API.md` and `DEPLOYMENT.md`
- **Issues**: Check application logs at `/actuator/health`
- **Community**: Join our Discord/Slack (coming soon)

---

Built with ❤️ by the LeadsGuru Team
