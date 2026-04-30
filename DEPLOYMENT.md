# Deployment Guide

## Render.com Deployment

### Step 1: Prepare Your Repository
1. Push your code to GitHub
2. Ensure `render.yaml` is in the root directory
3. Ensure `Dockerfile` is in the root directory

### Step 2: Create Render Account
1. Go to [render.com](https://render.com) and sign up
2. Connect your GitHub account

### Step 3: Create Services
1. Click "New" and select "Blueprint"
2. Connect your repository
3. Render will automatically detect `render.yaml`
4. Click "Apply" to create both the web service and database

### Step 4: Configure Environment Variables
After creation, add these environment variables in Render dashboard:
- `OPENAI_API_KEY`: Your OpenAI API key
- `ADMIN_EMAIL`: Your admin email (default: admin@leadsguru.com)
- `ADMIN_PASSWORD`: Your admin password (default: admin123)

### Step 5: Deploy
1. Render will automatically deploy on first creation
2. Subsequent pushes to `main` branch will auto-deploy

### Database Connection
Render automatically sets:
- `DATABASE_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

### Health Check
The application exposes `/actuator/health` for Render health checks.

## Docker Deployment

### Local Development
```bash
docker-compose up -d
```

### Production Build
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

## Environment Variables Reference

| Variable | Description | Required | Default |
|----------|-------------|----------|---------|
| `DATABASE_URL` | PostgreSQL JDBC URL | Yes | - |
| `DB_USERNAME` | Database username | Yes | - |
| `DB_PASSWORD` | Database password | Yes | - |
| `OPENAI_API_KEY` | OpenAI API key | Yes | - |
| `JWT_SECRET` | JWT signing secret | Yes | auto-generated |
| `ADMIN_EMAIL` | Default admin email | No | admin@leadsguru.com |
| `ADMIN_PASSWORD` | Default admin password | No | admin123 |
| `PORT` | Server port | No | 8080 |

## Post-Deployment

1. Access your app at the Render-provided URL
2. Log in with default admin credentials
3. Change admin password immediately
4. Configure OpenAI API key if not set
5. Customize FAQ content via admin dashboard

## Troubleshooting

### Database Connection Issues
- Verify PostgreSQL is running
- Check connection string format
- Ensure firewall allows connections

### AI Chatbot Not Responding
- Verify `OPENAI_API_KEY` is set correctly
- Check application logs for API errors
- Ensure API key has available quota

### Build Failures
- Verify Java 21 is installed
- Run `mvn clean compile` locally first
- Check for dependency conflicts
