# LeadsGuru API Documentation

## Base URL
```
https://your-app.onrender.com/api
```

## Authentication
Most endpoints require Bearer token authentication:
```
Authorization: Bearer <your-jwt-token>
```

## Endpoints

### Authentication

#### POST /auth/login
Login with email and password.

**Request:**
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIs...",
    "tokenType": "Bearer",
    "expiresIn": 86400,
    "user": {
      "id": 1,
      "email": "user@example.com",
      "fullName": "John Doe",
      "role": "USER"
    }
  }
}
```

#### POST /auth/register
Create new account.

**Request:**
```json
{
  "fullName": "John Doe",
  "email": "user@example.com",
  "password": "password123",
  "phone": "+1234567890",
  "company": "Acme Inc"
}
```

### Chatbot

#### POST /chat/message
Send message to AI chatbot.

**Request:**
```json
{
  "message": "How does affiliate marketing work?",
  "sessionId": "optional-existing-session-id"
}
```

**Response:**
```json
{
  "success": true,
  "data": {
    "message": "Affiliate marketing is a performance-based model where you earn commissions by promoting products...",
    "sessionId": "uuid-session-id",
    "intent": "affiliate_inquiry",
    "suggestedActions": ["Join Affiliate Program", "View Commission Structure"],
    "containsCta": true,
    "timestamp": "2026-04-30T10:30:00"
  }
}
```

### Leads

#### POST /leads/capture
Capture a new lead (public endpoint).

**Request:**
```json
{
  "name": "Jane Smith",
  "email": "jane@example.com",
  "phone": "+1234567890",
  "company": "Smith Co",
  "message": "Interested in Pro plan",
  "source": "chatbot"
}
```

#### GET /leads (Admin)
List all leads.

### FAQs

#### GET /faqs
List all active FAQs.

#### POST /faqs (Admin)
Create new FAQ.

**Request:**
```json
{
  "question": "What is LeadsGuru?",
  "answer": "LeadsGuru is an AI-powered platform...",
  "category": "General",
  "tags": "getting started, overview",
  "displayOrder": 1,
  "active": true
}
```

### Public

#### GET /public/services
List active service packages.

#### GET /public/testimonials
List active testimonials.

#### POST /public/contact
Submit contact form.

### Admin

#### GET /admin/dashboard
Get dashboard statistics.

**Response:**
```json
{
  "success": true,
  "data": {
    "totalUsers": 1250,
    "totalLeads": 3420,
    "totalChatSessions": 8900,
    "totalMessages": 45600,
    "totalFaqs": 25,
    "newLeadsToday": 45,
    "chatSessionsToday": 120,
    "conversionRate": 38.4
  }
}
```

## Error Responses

```json
{
  "timestamp": "2026-04-30T10:30:00",
  "status": 400,
  "errors": {
    "email": "Valid email required",
    "password": "Password must be at least 8 characters"
  }
}
```

## Rate Limits
- Chatbot: 50 requests per minute per IP
- API: 100 requests per minute per user

## Status Codes
- `200` - Success
- `201` - Created
- `400` - Bad Request
- `401` - Unauthorized
- `403` - Forbidden
- `404` - Not Found
- `500` - Internal Server Error
