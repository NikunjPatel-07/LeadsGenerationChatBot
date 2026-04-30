# LeadsGuru AI Chatbot Platform

A production-ready AI-powered chatbot platform for online business and affiliate marketing, built with Spring Boot 3, PostgreSQL, and OpenAI.

## Features

- **AI-Powered Chatbot** - GPT-4o-mini powered conversational assistant
- **Lead Capture** - Automated lead generation and management
- **Admin Dashboard** - Full CRUD for FAQs, leads, users, and analytics
- **JWT Authentication** - Secure stateless auth with role-based access
- **Responsive UI** - Mobile-first design with dark/light mode
- **SEO Optimized** - Meta tags, structured data, semantic HTML
- **Docker Ready** - Multi-stage Dockerfile for production
- **Render Deploy** - One-click deployment with render.yaml

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 21, Spring Boot 3.2 |
| Security | Spring Security, JWT |
| AI | Spring AI, OpenAI GPT-4o-mini |
| Frontend | Thymeleaf, Vanilla JS |
| Database | PostgreSQL 16 |
| Migration | Flyway |
| Build | Maven |
| Deploy | Docker, Render |

## Quick Start

### Prerequisites
- Java 21+
- Maven 3.9+
- PostgreSQL 16+
- OpenAI API Key

### Local Development

```bash
# Clone repository
git clone <repo-url>
cd leadsguru-chatbot

# Set environment variables
export OPENAI_API_KEY=your-key-here
export JWT_SECRET=your-secret-key

# Run with Maven
./mvnw spring-boot:run

# Or with Docker
docker-compose up -d
```

### Environment Variables

| Variable | Description | Required |
|----------|-------------|----------|
| `DATABASE_URL` | PostgreSQL connection string | Yes |
| `DB_USERNAME` | Database username | Yes |
| `DB_PASSWORD` | Database password | Yes |
| `OPENAI_API_KEY` | OpenAI API key | Yes |
| `JWT_SECRET` | JWT signing secret | Yes |
| `ADMIN_EMAIL` | Default admin email | No (default: admin@leadsguru.com) |
| `ADMIN_PASSWORD` | Default admin password | No (default: admin123) |

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration
- `GET /api/auth/me` - Current user info

### Chatbot
- `POST /api/chat/message` - Send message to chatbot
- `GET /api/chat/welcome` - Get welcome message

### Public
- `GET /api/public/services` - Active service packages
- `GET /api/public/testimonials` - Active testimonials
- `GET /api/public/faqs` - Active FAQs
- `POST /api/public/contact` - Submit contact form

### Leads
- `POST /api/leads/capture` - Capture new lead
- `GET /api/leads` - List all leads (Admin)
- `PUT /api/leads/{id}/status` - Update lead status (Admin)

### Admin
- `GET /api/admin/dashboard` - Dashboard statistics
- `GET /api/admin/users` - List all users
- `GET /api/admin/leads` - List all leads
- `GET /api/admin/contacts` - List contact messages

## Deployment

### Render.com
1. Fork this repository
2. Create a new Web Service on Render
3. Connect your GitHub repository
4. Render will auto-detect `render.yaml`
5. Add your `OPENAI_API_KEY` environment variable
6. Deploy!

### Docker
```bash
docker build -t leadsguru-chatbot .
docker run -p 8080:8080 \
  -e DATABASE_URL=jdbc:postgresql://host:5432/leadsguru \
  -e DB_USERNAME=postgres \
  -e DB_PASSWORD=password \
  -e OPENAI_API_KEY=your-key \
  -e JWT_SECRET=your-secret \
  leadsguru-chatbot
```

## Default Credentials

- **Admin**: admin@leadsguru.com / admin123
- Change immediately after first login!

## License

MIT License - See LICENSE file
