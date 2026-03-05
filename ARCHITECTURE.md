# KrrishMail - Architecture & System Design

## 🏗️ System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        CLIENT LAYER                              │
│  ┌──────────────┬──────────────┬──────────────┬──────────────┐  │
│  │  Sign In     │  Sign Up     │  Dashboard   │   Browser    │  │
│  │  (HTML)      │  (HTML)      │  (HTML)      │   Storage    │  │
│  └──────────────┴──────────────┴──────────────┴──────────────┘  │
│            │               │               │                      │
│            └───────────────┼───────────────┘                      │
│                            │                                      │
│                    HTTP/REST & WebSocket                          │
│                            │                                      │
└────────────────────────────┼──────────────────────────────────────┘
                             │
        ┌────────────────────┼────────────────────┐
        │                    │                    │
┌───────▼────────┐ ┌────────▼─────────┐ ┌───────▼────────┐
│  REST API      │ │   WebSocket      │ │  Authentication│
│  Endpoints     │ │   Endpoints      │ │  (JWT)         │
│  (20 routes)   │ │  (Real-time)     │ │                │
└────────────────┘ └──────────────────┘ └────────────────┘
        │                    │                    │
        └────────────────────┼────────────────────┘
                             │
┌────────────────────────────▼──────────────────────────────────────┐
│                      SPRING BOOT APPLICATION                       │
│ ┌────────────────────────────────────────────────────────────────┐│
│ │                       CONTROLLER LAYER                        ││
│ │  ┌──────────┐ ┌─────────┐ ┌────────┐ ┌────────┐ ┌──────────┐││
│ │  │  Auth    │ │  Email  │ │ Chat   │ │ User   │ │ WebSocket││
│ │  │Controller│ │Controller│ │Control │ │Control │ │Controller││
│ │  └──────────┘ └─────────┘ └────────┘ └────────┘ └──────────┘││
│ └────────────────────────────────────────────────────────────────┘│
│                             │                                      │
│ ┌────────────────────────────▼──────────────────────────────────┐│
│ │                       SERVICE LAYER                          ││
│ │  ┌──────────┐ ┌─────────┐ ┌────────┐ ┌──────────────────────┐││
│ │  │ Auth     │ │  Email  │ │ Chat   │ │ UserDetailsService   │││
│ │  │ Service  │ │ Service │ │Service │ │                      │││
│ │  └──────────┘ └─────────┘ └────────┘ └──────────────────────┘││
│ │                                                                ││
│ │  ┌──────────────────────────────────────────────────────────┐││
│ │  │           Security & Configuration                       │││
│ │  │  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐   │││
│ │  │  │ JWT Util     │  │ Auth Filter  │  │ Security     │   │││
│ │  │  │              │  │              │  │ Config       │   │││
│ │  │  └──────────────┘  └──────────────┘  └──────────────┘   │││
│ │  └──────────────────────────────────────────────────────────┘││
│ └────────────────────────────────────────────────────────────────┘│
│                             │                                      │
│ ┌────────────────────────────▼──────────────────────────────────┐│
│ │                    REPOSITORY LAYER                          ││
│ │  ┌──────────┐ ┌─────────┐ ┌──────────┐ ┌──────────────────┐││
│ │  │ User     │ │  Email  │ │ Email    │ │ ChatMessage      │││
│ │  │Repository│ │Repository│ │Recipient │ │ Repository       │││
│ │  │          │ │          │ │Repository│ │ (MongoDB)        │││
│ │  └──────────┘ └─────────┘ └──────────┘ └──────────────────┘││
│ └────────────────────────────────────────────────────────────────┘│
│                             │                                      │
└────────────────────────────┼──────────────────────────────────────┘
                             │
        ┌────────────────────┼────────────────────┐
        │                    │                    │
┌───────▼────────────┐ ┌────▼──────────────┐ ┌──▼─────────────────┐
│   MySQL Database   │ │ MongoDB Database  │ │ Cache/Session      │
│   (Relational)     │ │ (NoSQL - Docs)    │ │ (Optional)         │
│                    │ │                   │ │                    │
│ ┌────────────────┐ │ ┌─────────────────┐│ │                    │
│ │ users table    │ │ │ chat_messages   ││ │                    │
│ │ emails table   │ │ │ collection      ││ │                    │
│ │ email_recip... │ │ └─────────────────┘│ │                    │
│ └────────────────┘ │                   │ │                    │
└────────────────────┘ └───────────────────┘ └────────────────────┘
```

---

## 🔄 Request/Response Flow

### Email Sending Flow
```
User (Browser)
    │
    ├─ Click "Compose" → Opens Modal
    │
    ├─ Fill Form (To, CC, BCC, Subject, Body)
    │
    ├─ Click "Send Email"
    │
    └─ POST /api/emails/send
         │
         ├─ EmailController.sendEmail()
         │
         ├─ EmailService.sendEmail()
         │    ├─ Create Email entity
         │    ├─ Save to EmailRepository
         │    └─ Add recipients (EmailRecipient entities)
         │
         ├─ Add to EmailRecipientRepository
         │
         └─ Response: EmailResponse (201 Created)
              │
              ├─ Update UI: Show in "Sent" folder
              └─ Display success message
```

### Real-time Chat Flow
```
User A (Browser)
    │
    ├─ Open Chat with User B
    │
    ├─ Type message and click "Send"
    │
    └─ WebSocket Connection: /ws/chat
         │
         ├─ Send message via /app/chat.privateMessage
         │
         ├─ ChatService.sendMessage()
         │    ├─ Create ChatMessage document
         │    ├─ Save to MongoDB
         │    └─ Return ChatMessageResponse
         │
         ├─ Message broadcast to User B
         │
         └─ User B receives via /user/{userId}/queue/messages
              │
              ├─ Message appears in chat instantly
              ├─ Mark as read (optional)
              └─ Continue conversation
```

### Authentication Flow
```
New User
    │
    ├─ Fill Sign Up Form
    │
    ├─ POST /api/auth/signup
    │
    ├─ AuthController.signUp()
    │
    ├─ AuthService.signUp()
    │    ├─ Validate passwords match
    │    ├─ Check email not in use
    │    ├─ Hash password with BCrypt
    │    ├─ Create User entity
    │    ├─ Save to UserRepository
    │    ├─ Generate JWT token
    │    └─ Return AuthResponse with token
    │
    ├─ Store token in localStorage
    │
    ├─ Every subsequent request includes:
    │  Authorization: Bearer <JWT_TOKEN>
    │
    ├─ JwtAuthenticationFilter intercepts
    │  ├─ Extract token from header
    │  ├─ JwtUtil.validateToken()
    │  ├─ Extract username/email from token
    │  ├─ Load user from UserRepository
    │  └─ Set authentication context
    │
    └─ Request proceeds if token valid
```

---

## 📊 Database Schema Diagram

### MySQL Schema
```
┌─────────────────────┐
│       users         │
├─────────────────────┤
│ id (PK)             │
│ email (UNIQUE)      │
│ first_name          │
│ last_name           │
│ password (hashed)   │
│ phone_number        │
│ bio                 │
│ profile_picture     │
│ is_active           │
│ is_email_verified   │
│ created_at          │
│ updated_at          │
└─────────────────────┘
        │
        │ 1:N (sender)
        │
        ▼
┌─────────────────────┐          ┌──────────────────────┐
│      emails         │◄─────┐   │  email_recipients    │
├─────────────────────┤      │   ├──────────────────────┤
│ id (PK)             │      │   │ id (PK)              │
│ sender_id (FK)  ────┼──────┘   │ email_id (FK)    ────┼──────┐
│ subject             │          │ recipient_id (FK)────┼──────┼──┐
│ body                │          │ recipient_type       │      │  │
│ status              │          │ is_read              │      │  │
│ is_starred          │          │ is_deleted           │      │  │
│ created_at          │          │ is_archived          │      │  │
│ sent_at             │          │ read_at              │      │  │
└─────────────────────┘          └──────────────────────┘      │  │
                                         │                     │  │
                                         └─────────────────────┘  │
                                                 N:1              │
                                              (recipient)         │
                                                                 ▼
                                                          ┌──────────┐
                                                          │  users   │
                                                          │ (lookup) │
                                                          └──────────┘
```

### MongoDB Schema (Chat Messages)
```
┌──────────────────────────────────────────┐
│         chat_messages                    │
├──────────────────────────────────────────┤
│ _id (ObjectId)                           │
│ senderId (Number - Reference to User)    │
│ recipientId (Number - Reference to User) │
│ senderName (String)                      │
│ recipientName (String)                   │
│ message (String)                         │
│ messageType (String: TEXT, IMAGE, FILE)  │
│ attachmentUrl (String, optional)         │
│ sentAt (ISODate)                         │
│ isRead (Boolean)                         │
│ readAt (ISODate, optional)               │
└──────────────────────────────────────────┘
```

---

## 🔐 Security Architecture

```
┌─────────────────────────────────────────────────┐
│             SECURITY LAYERS                     │
├─────────────────────────────────────────────────┤
│                                                 │
│  Layer 1: Transport Security                    │
│  ├─ HTTPS (recommended in production)           │
│  └─ WebSocket over WSS                          │
│                                                 │
│  Layer 2: Authentication                        │
│  ├─ JWT Token (JJWT library)                    │
│  ├─ HS512 Algorithm                             │
│  ├─ Token in Authorization header               │
│  └─ Token expiration (24 hours default)         │
│                                                 │
│  Layer 3: Authorization                         │
│  ├─ Role-Based Access Control (RBAC)            │
│  ├─ Method-level security                       │
│  ├─ Resource-level validation                   │
│  └─ User ownership checks                       │
│                                                 │
│  Layer 4: Data Security                         │
│  ├─ Password hashing (BCrypt)                   │
│  ├─ Input validation                            │
│  ├─ SQL injection prevention (JPA)              │
│  ├─ CSRF protection (disabled for API)          │
│  └─ CORS configuration                          │
│                                                 │
│  Layer 5: Application Security                  │
│  ├─ Exception handling                          │
│  ├─ Logging & monitoring                        │
│  ├─ Dependency scanning (optional)              │
│  └─ Code reviews                                │
│                                                 │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│      JWT TOKEN STRUCTURE (JJWT)                │
├─────────────────────────────────────────────────┤
│                                                 │
│  Header:                                        │
│  {                                              │
│    "alg": "HS512",                              │
│    "typ": "JWT"                                 │
│  }                                              │
│                                                 │
│  Payload:                                       │
│  {                                              │
│    "sub": "user@example.com",                   │
│    "iat": 1234567890,                           │
│    "exp": 1234654290                            │
│  }                                              │
│                                                 │
│  Signature:                                     │
│  HMACSHA512(                                    │
│    base64UrlEncode(header) + "." +              │
│    base64UrlEncode(payload),                    │
│    secret_key                                   │
│  )                                              │
│                                                 │
└─────────────────────────────────────────────────┘
```

---

## 🔀 Component Dependencies

```
┌──────────────────────────────────────────────────────────────┐
│                  DEPENDENCY GRAPH                            │
└──────────────────────────────────────────────────────────────┘

KrrishMailApplication
├── SecurityConfig
│   ├── JwtUtil
│   ├── JwtAuthenticationFilter
│   └── PasswordEncoder (BCrypt)
│
├── WebSocketConfig
│   └── MessageBrokerRegistry
│
├── AuthController
│   └── AuthService
│       ├── UserRepository
│       ├── PasswordEncoder
│       └── JwtUtil
│
├── EmailController
│   └── EmailService
│       ├── EmailRepository
│       ├── EmailRecipientRepository
│       ├── UserRepository
│       └── SecurityContextHolder
│
├── ChatController
│   └── ChatService
│       ├── ChatMessageRepository
│       ├── UserRepository
│       └── SecurityContextHolder
│
├── UserController
│   ├── UserRepository
│   └── SecurityContextHolder
│
├── WebSocketChatController
│   ├── ChatService
│   └── SimpMessagingTemplate
│
└── ViewController
    └── (View routing)
```

---

## 📈 Scalability Considerations

```
Single Instance (Current)
┌─────────────────────────────────────────┐
│  Tomcat (Spring Boot embedded)          │
│  ├─ Max threads: 200                    │
│  └─ Max connections: 200                │
│                                         │
│  MySQL                                  │
│  ├─ Connection pool: 10                 │
│  └─ Max connections: 151 (default)      │
│                                         │
│  MongoDB                                │
│  ├─ Connection pool: 100                │
│  └─ Auto-scaling: Yes                   │
└─────────────────────────────────────────┘

For Production Scaling:
┌─────────────────────────────────────────┐
│  Load Balancer (Nginx/HAProxy)          │
│  │                                       │
│  ├─ KrrishMail Instance 1                │
│  ├─ KrrishMail Instance 2                │
│  └─ KrrishMail Instance 3                │
│                                         │
│  Shared Resources:                       │
│  ├─ MySQL Database (Master-Slave)        │
│  ├─ MongoDB Replica Set                  │
│  ├─ Redis Cache (optional)               │
│  └─ Message Queue (optional)             │
└─────────────────────────────────────────┘
```

---

## 🚀 Deployment Architecture

```
┌─────────────────────────────────────────────────────────┐
│              Development                                 │
│  Local machine with                                      │
│  ├─ Java 25                                              │
│  ├─ Maven                                                │
│  ├─ MySQL                                                │
│  └─ MongoDB                                              │
└─────────────────────────────────────────────────────────┘
                      ▼
┌─────────────────────────────────────────────────────────┐
│             Staging (Docker)                             │
│  Docker Compose with                                     │
│  ├─ MySQL container                                      │
│  ├─ MongoDB container                                    │
│  ├─ App container (JAR)                                  │
│  └─ Network bridge                                       │
└─────────────────────────────────────────────────────────┘
                      ▼
┌─────────────────────────────────────────────────────────┐
│          Production (Cloud/On-premise)                   │
│  ├─ Kubernetes (optional)                                │
│  ├─ Load Balancer                                        │
│  ├─ Auto-scaling Group                                   │
│  ├─ Managed MySQL (AWS RDS/Azure)                        │
│  ├─ Managed MongoDB (Atlas)                              │
│  ├─ CDN (CloudFront/Cloudflare)                          │
│  ├─ SSL/TLS Certificate                                  │
│  ├─ Monitoring & Logging                                 │
│  └─ Backup & Disaster Recovery                           │
└─────────────────────────────────────────────────────────┘
```

---

## 🔄 Data Flow Diagram

### Email Sending Process
```
1. User composes email
                │
                ▼
2. Frontend validates form
                │
                ▼
3. POST /api/emails/send
   {
     "subject": "Hello",
     "body": "Content",
     "toRecipients": ["recipient@example.com"]
   }
                │
                ▼
4. AuthFilter validates JWT token
                │
                ▼
5. EmailController receives request
                │
                ▼
6. EmailService processes:
   - Create Email entity
   - Save Email to MySQL
   - Find recipient users
   - Create EmailRecipient entries
   - Save to MySQL
                │
                ▼
7. Return EmailResponse
                │
                ▼
8. Frontend updates UI:
   - Add to Sent folder
   - Show success message
   - Clear form
```

### Chat Message Process
```
1. User types message
                │
                ▼
2. WebSocket connection (/ws/chat)
                │
                ▼
3. Send via /app/chat.privateMessage
   {
     "recipientId": 2,
     "message": "Hello!"
   }
                │
                ▼
4. WebSocketChatController receives
                │
                ▼
5. ChatService.sendMessage():
   - Create ChatMessage document
   - Save to MongoDB
   - Return ChatMessageResponse
                │
                ▼
6. SimpMessagingTemplate broadcasts
   to /user/{recipientId}/queue/messages
                │
                ▼
7. Recipient's browser:
   - Receives message via WebSocket
   - Updates chat UI immediately
   - Message appears in real-time
                │
                ▼
8. Optional: Mark as read
```

---

## 📊 Technology Stack Layers

```
┌──────────────────────────────────────────────────────┐
│              Presentation Layer                      │
│  ┌────────────────────────────────────────────────┐ │
│  │  HTML (Thymeleaf Templates)                    │ │
│  │  CSS (Bootstrap 5)                             │ │
│  │  JavaScript (Vanilla + Fetch API)              │ │
│  └────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────┘
                       ▲
                       │
                 HTTP/REST/WS
                       │
                       ▼
┌──────────────────────────────────────────────────────┐
│              API Layer (Spring Web)                  │
│  ┌────────────────────────────────────────────────┐ │
│  │  Controllers (REST endpoints)                  │ │
│  │  WebSocket handlers                            │ │
│  │  Request/Response mapping                      │ │
│  └────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────┘
                       ▲
                       │
                (Spring Dependency)
                       │
                       ▼
┌──────────────────────────────────────────────────────┐
│           Business Logic Layer (Services)            │
│  ┌────────────────────────────────────────────────┐ │
│  │  AuthService                                   │ │
│  │  EmailService                                  │ │
│  │  ChatService                                   │ │
│  │  UserDetailsService                            │ │
│  └────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────┘
                       ▲
                       │
                (Spring Dependency)
                       │
                       ▼
┌──────────────────────────────────────────────────────┐
│         Data Access Layer (Repositories)             │
│  ┌────────────────────────────────────────────────┐ │
│  │  Spring Data JPA (MySQL)                       │ │
│  │  Spring Data MongoDB (MongoDB)                 │ │
│  │  Query methods                                 │ │
│  └────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────┘
                       ▲
                       │
                  (JDBC/Mongo Driver)
                       │
                       ▼
┌──────────────────────────────────────────────────────┐
│            Database Layer                            │
│  ┌─────────────────────┬──────────────────────────┐ │
│  │  MySQL 8.0+         │  MongoDB 5.0+            │ │
│  │  Relational DB      │  Document DB             │ │
│  │  (Users, Emails)    │  (Chat Messages)         │ │
│  └─────────────────────┴──────────────────────────┘ │
└──────────────────────────────────────────────────────┘
```

---

## 🎯 Request Lifecycle

```
1. Request Enters Application
        │
        ▼
2. Spring Security Filter Chain
        ├─ JwtAuthenticationFilter
        │  ├─ Extract token from header
        │  ├─ Validate token with JwtUtil
        │  └─ Set authentication context
        │
        └─ Continue if valid, reject if invalid
                │
                ▼
3. DispatcherServlet Routes to Controller
                │
                ▼
4. Controller Method Executes
        ├─ Validate request parameters
        ├─ Extract authentication from context
        └─ Call appropriate service method
                │
                ▼
5. Service Layer Processes
        ├─ Business logic
        ├─ Database operations via repositories
        └─ Return result/entity
                │
                ▼
6. Controller Maps Response
        ├─ Convert to DTO
        ├─ Set HTTP status code
        └─ Return ResponseEntity
                │
                ▼
7. Response Serialization
        ├─ Convert to JSON (Jackson)
        └─ Add headers
                │
                ▼
8. Response Sent to Client
                │
                ▼
9. Client Receives & Updates UI
```

---

## 📱 Technology Versions & Compatibility

```
Java 25
├─ Modern language features (records, sealed classes)
└─ Latest performance improvements

Spring Boot 3.3.0
├─ Spring Framework 6.1.x
├─ Spring Security 6.x
├─ Spring Data JPA/MongoDB
└─ Latest Spring ecosystem

MySQL 8.0+
├─ InnoDB storage engine
├─ JSON data type support
└─ Window functions

MongoDB 5.0+
├─ Transactions support
├─ Time-series collections
└─ Flexible schema

Maven 3.8.1+
├─ Enhanced security
└─ Dependency resolution
```

---

This architecture provides:
✅ **Scalability** - Can handle multiple concurrent users  
✅ **Security** - Multiple layers of authentication & authorization  
✅ **Maintainability** - Clear separation of concerns  
✅ **Flexibility** - Easy to add new features  
✅ **Reliability** - Transaction support, error handling  
✅ **Performance** - Connection pooling, caching support  

---

*Version: 1.0.0*  
*Created: March 5, 2026*

