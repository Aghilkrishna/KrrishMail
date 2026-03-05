# KrrishMail API Documentation

## Overview

KrrishMail is a Gmail-like email application API built with Spring Boot 3.3.0 and Java 25. This documentation covers all available REST API endpoints and WebSocket connections.

## Base URL

- **Development**: `http://localhost:8080/api`
- **Production**: `https://your-domain.com/api`

## Authentication

All endpoints (except `/auth/signup` and `/auth/signin`) require JWT authentication.

### Authentication Header
```
Authorization: Bearer {JWT_TOKEN}
```

---

## Authentication Endpoints

### 1. Sign Up
Create a new user account.

**Endpoint**: `POST /auth/signup`

**Request Body**:
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "Password123!",
  "confirmPassword": "Password123!",
  "phoneNumber": "+1234567890"
}
```

**Response** (201 Created):
```json
{
  "success": true,
  "message": "User registered successfully",
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "userId": 1,
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "type": "Bearer"
}
```

**Validation Rules**:
- First Name: 2-50 characters, required
- Last Name: 2-50 characters, required
- Email: Valid email format, required
- Password: 8-100 characters, required
- Passwords must match

---

### 2. Sign In
Authenticate user and get JWT token.

**Endpoint**: `POST /auth/signin`

**Request Body**:
```json
{
  "email": "john@example.com",
  "password": "Password123!"
}
```

**Response** (200 OK):
```json
{
  "success": true,
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "userId": 1,
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "type": "Bearer"
}
```

**Error Response** (401 Unauthorized):
```json
{
  "success": false,
  "message": "Invalid email or password"
}
```

---

## User Endpoints

### 3. Get Current User Profile
Get the profile of the logged-in user.

**Endpoint**: `GET /users/me`

**Headers**: 
```
Authorization: Bearer {JWT_TOKEN}
```

**Response** (200 OK):
```json
{
  "id": 1,
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "fullName": "John Doe",
  "phoneNumber": "+1234567890",
  "bio": "Software developer",
  "profilePicture": "https://...",
  "isEmailVerified": false,
  "isActive": true,
  "createdAt": "2026-03-05T10:30:00",
  "updatedAt": "2026-03-05T10:30:00"
}
```

---

### 4. Get User by ID
Get profile of a specific user.

**Endpoint**: `GET /users/{userId}`

**Parameters**:
- `userId` (path): User ID

**Response** (200 OK):
```json
{
  "id": 2,
  "email": "jane@example.com",
  "firstName": "Jane",
  "lastName": "Smith",
  "fullName": "Jane Smith",
  "phoneNumber": "+0987654321",
  "bio": "Designer",
  "profilePicture": "https://...",
  "isEmailVerified": true,
  "isActive": true,
  "createdAt": "2026-03-04T15:20:00",
  "updatedAt": "2026-03-04T15:20:00"
}
```

---

### 5. Get All Users
Get list of all users.

**Endpoint**: `GET /users`

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "fullName": "John Doe",
    "phoneNumber": "+1234567890",
    "bio": "Software developer",
    "profilePicture": "https://...",
    "isEmailVerified": false,
    "isActive": true,
    "createdAt": "2026-03-05T10:30:00",
    "updatedAt": "2026-03-05T10:30:00"
  },
  {
    "id": 2,
    "email": "jane@example.com",
    "firstName": "Jane",
    "lastName": "Smith",
    "fullName": "Jane Smith",
    "phoneNumber": "+0987654321",
    "bio": "Designer",
    "profilePicture": "https://...",
    "isEmailVerified": true,
    "isActive": true,
    "createdAt": "2026-03-04T15:20:00",
    "updatedAt": "2026-03-04T15:20:00"
  }
]
```

---

### 6. Update User Profile
Update the logged-in user's profile.

**Endpoint**: `PUT /users/me`

**Request Body** (all fields optional):
```json
{
  "firstName": "John",
  "lastName": "Doe Updated",
  "phoneNumber": "+1234567890",
  "bio": "Updated bio",
  "profilePicture": "https://..."
}
```

**Response** (200 OK):
```json
{
  "id": 1,
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe Updated",
  "fullName": "John Doe Updated",
  "phoneNumber": "+1234567890",
  "bio": "Updated bio",
  "profilePicture": "https://...",
  "isEmailVerified": false,
  "isActive": true,
  "createdAt": "2026-03-05T10:30:00",
  "updatedAt": "2026-03-05T11:45:00"
}
```

---

## Email Endpoints

### 7. Compose Email (Save as Draft)
Save an email as draft.

**Endpoint**: `POST /emails/compose`

**Request Body**:
```json
{
  "subject": "Meeting Tomorrow",
  "body": "Let's discuss the project",
  "toRecipients": ["john@example.com"],
  "ccRecipients": [],
  "bccRecipients": [],
  "status": "DRAFT"
}
```

**Response** (201 Created):
```json
{
  "id": 5,
  "senderName": "Jane Smith",
  "subject": "Meeting Tomorrow",
  "body": "Let's discuss the project",
  "recipients": ["john@example.com"],
  "createdAt": "2026-03-05T14:00:00",
  "sentAt": null,
  "status": "DRAFT",
  "isStarred": false
}
```

---

### 8. Send Email
Send an email to recipients.

**Endpoint**: `POST /emails/send`

**Request Body**:
```json
{
  "subject": "Project Update",
  "body": "Here's the latest project status...",
  "toRecipients": ["john@example.com", "admin@example.com"],
  "ccRecipients": ["manager@example.com"],
  "bccRecipients": [],
  "status": "SENT"
}
```

**Response** (200 OK):
```json
{
  "id": 6,
  "senderName": "Jane Smith",
  "subject": "Project Update",
  "body": "Here's the latest project status...",
  "recipients": ["john@example.com", "admin@example.com"],
  "createdAt": "2026-03-05T14:15:00",
  "sentAt": "2026-03-05T14:15:00",
  "status": "SENT",
  "isStarred": false
}
```

**Validation**:
- Subject: Required
- Body: Required
- At least one TO recipient: Required
- CC/BCC: Optional

---

### 9. Get Inbox
Retrieve all emails in inbox.

**Endpoint**: `GET /emails/inbox`

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "senderName": "John Doe",
    "subject": "Hello",
    "body": "Hi Jane, how are you?",
    "recipients": ["jane@example.com"],
    "createdAt": "2026-03-05T10:00:00",
    "sentAt": "2026-03-05T10:00:00",
    "status": "SENT",
    "isStarred": false
  },
  {
    "id": 2,
    "senderName": "Admin",
    "subject": "Welcome",
    "body": "Welcome to KrrishMail",
    "recipients": ["jane@example.com"],
    "createdAt": "2026-03-05T09:00:00",
    "sentAt": "2026-03-05T09:00:00",
    "status": "SENT",
    "isStarred": true
  }
]
```

---

### 10. Get Drafts
Retrieve all draft emails.

**Endpoint**: `GET /emails/drafts`

**Response** (200 OK):
```json
[
  {
    "id": 5,
    "senderName": "Jane Smith",
    "subject": "Meeting Tomorrow",
    "body": "Let's discuss the project",
    "recipients": [],
    "createdAt": "2026-03-05T14:00:00",
    "sentAt": null,
    "status": "DRAFT",
    "isStarred": false
  }
]
```

---

### 11. Get Sent Emails
Retrieve all sent emails.

**Endpoint**: `GET /emails/sent`

**Response** (200 OK):
```json
[
  {
    "id": 6,
    "senderName": "Jane Smith",
    "subject": "Project Update",
    "body": "Here's the latest project status...",
    "recipients": ["john@example.com", "admin@example.com"],
    "createdAt": "2026-03-05T14:15:00",
    "sentAt": "2026-03-05T14:15:00",
    "status": "SENT",
    "isStarred": false
  }
]
```

---

### 12. Mark Email as Read
Mark an email as read.

**Endpoint**: `PUT /emails/{emailId}/read`

**Parameters**:
- `emailId` (path): Email ID

**Response** (200 OK):
```json
{
  "message": "Email marked as read"
}
```

---

### 13. Toggle Star on Email
Add or remove star from email.

**Endpoint**: `PUT /emails/{emailId}/star`

**Parameters**:
- `emailId` (path): Email ID

**Response** (200 OK):
```json
{
  "message": "Star toggled"
}
```

---

### 14. Delete Email
Delete an email.

**Endpoint**: `DELETE /emails/{emailId}`

**Parameters**:
- `emailId` (path): Email ID

**Response** (200 OK):
```json
{
  "message": "Email deleted successfully"
}
```

---

## Chat Endpoints

### 15. Send Chat Message
Send a chat message to another user.

**Endpoint**: `POST /chats/send`

**Request Body**:
```json
{
  "recipientId": 2,
  "message": "Hello, how are you?",
  "messageType": "TEXT",
  "attachmentUrl": null
}
```

**Response** (201 Created):
```json
{
  "id": "507f1f77bcf86cd799439011",
  "senderId": 1,
  "recipientId": 2,
  "senderName": "John Doe",
  "recipientName": "Jane Smith",
  "message": "Hello, how are you?",
  "sentAt": "2026-03-05T15:30:00",
  "isRead": false,
  "messageType": "TEXT",
  "attachmentUrl": null
}
```

---

### 16. Get Conversation
Get all messages in a conversation with a specific user.

**Endpoint**: `GET /chats/conversation/{userId}`

**Parameters**:
- `userId` (path): The other user's ID

**Response** (200 OK):
```json
[
  {
    "id": "507f1f77bcf86cd799439011",
    "senderId": 1,
    "recipientId": 2,
    "senderName": "John Doe",
    "recipientName": "Jane Smith",
    "message": "Hello, how are you?",
    "sentAt": "2026-03-05T15:30:00",
    "isRead": true,
    "messageType": "TEXT",
    "attachmentUrl": null
  },
  {
    "id": "507f1f77bcf86cd799439012",
    "senderId": 2,
    "recipientId": 1,
    "senderName": "Jane Smith",
    "recipientName": "John Doe",
    "message": "I'm doing great!",
    "sentAt": "2026-03-05T15:31:00",
    "isRead": false,
    "messageType": "TEXT",
    "attachmentUrl": null
  }
]
```

---

### 17. Get All Conversations
Get all conversations for current user.

**Endpoint**: `GET /chats/all`

**Response** (200 OK):
```json
[
  {
    "id": "507f1f77bcf86cd799439011",
    "senderId": 1,
    "recipientId": 2,
    "senderName": "John Doe",
    "recipientName": "Jane Smith",
    "message": "Hello, how are you?",
    "sentAt": "2026-03-05T15:30:00",
    "isRead": true,
    "messageType": "TEXT",
    "attachmentUrl": null
  }
]
```

---

### 18. Mark Chat Message as Read
Mark a chat message as read.

**Endpoint**: `PUT /chats/{messageId}/read`

**Parameters**:
- `messageId` (path): MongoDB Message ID

**Response** (200 OK):
```json
{
  "message": "Message marked as read"
}
```

---

### 19. Delete Chat Message
Delete a chat message.

**Endpoint**: `DELETE /chats/{messageId}`

**Parameters**:
- `messageId` (path): MongoDB Message ID

**Response** (200 OK):
```json
{
  "message": "Message deleted successfully"
}
```

---

## WebSocket Endpoints

### Real-time Chat using WebSocket

**Connection URL**: `ws://localhost:8080/api/ws/chat`

#### Send Public Message
```javascript
// Subscribe and send to public channel
stompClient.send("/app/chat.sendMessage", {}, 
  JSON.stringify({
    recipientId: 2,
    message: "Hello everyone!",
    messageType: "TEXT"
  })
);

// Subscribe to receive messages
stompClient.subscribe('/topic/public', function(message) {
  console.log(JSON.parse(message.body));
});
```

#### Send Private Message
```javascript
stompClient.send("/app/chat.privateMessage", {}, 
  JSON.stringify({
    recipientId: 2,
    message: "Hello Jane!",
    messageType: "TEXT"
  })
);

// Subscribe to private messages
stompClient.subscribe('/user/' + userId + '/queue/messages', function(message) {
  console.log(JSON.parse(message.body));
});
```

#### Add User to Chat
```javascript
stompClient.send("/app/chat.addUser", {}, 
  JSON.stringify({
    username: "John Doe"
  })
);
```

---

## Error Responses

### 400 Bad Request
```json
{
  "status": 400,
  "message": "Validation failed",
  "timestamp": "2026-03-05T15:45:00",
  "path": "uri=/api/emails/send",
  "error": "Validation Error"
}
```

### 401 Unauthorized
```json
{
  "status": 401,
  "message": "Invalid email or password",
  "timestamp": "2026-03-05T15:45:00",
  "path": "uri=/api/auth/signin",
  "error": "Unauthorized"
}
```

### 404 Not Found
```json
{
  "status": 404,
  "message": "User not found with id: 999",
  "timestamp": "2026-03-05T15:45:00",
  "path": "uri=/api/users/999",
  "error": "Resource Not Found"
}
```

### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "An error occurred: Database connection failed",
  "timestamp": "2026-03-05T15:45:00",
  "path": "uri=/api/emails/inbox",
  "error": "Internal Server Error"
}
```

---

## Status Codes

- `200 OK` - Request successful
- `201 Created` - Resource created successfully
- `400 Bad Request` - Invalid request parameters
- `401 Unauthorized` - Missing or invalid authentication
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

---

## Example Requests using cURL

### Sign Up
```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "Password123!",
    "confirmPassword": "Password123!",
    "phoneNumber": "+1234567890"
  }'
```

### Sign In
```bash
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "Password123!"
  }'
```

### Get Inbox (with token)
```bash
curl -X GET http://localhost:8080/api/emails/inbox \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
```

### Send Email
```bash
curl -X POST http://localhost:8080/api/emails/send \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>" \
  -d '{
    "subject": "Hello",
    "body": "Hi there!",
    "toRecipients": ["recipient@example.com"],
    "ccRecipients": [],
    "bccRecipients": []
  }'
```

---

## Rate Limiting

Currently, there is no rate limiting implemented. In production, consider adding:
- Request rate limiting per IP
- User-specific rate limits
- API key-based throttling

---

## Pagination

Future versions will include pagination support for large datasets:
- `/emails/inbox?page=0&size=20`
- `/chats/all?page=0&size=50`

---

## Sorting and Filtering

Future versions will support:
- Sort by date, sender, subject
- Filter by read status, starred, date range
- Full-text search in emails

---

## Version History

- **v1.0.0** (2026-03-05) - Initial release
  - User authentication with JWT
  - Email management (send, draft, inbox, sent)
  - Real-time chat with WebSocket
  - User profile management

---

**Last Updated**: 2026-03-05
**API Version**: 1.0.0

