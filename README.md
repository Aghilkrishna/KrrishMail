# KrrishMail - Gmail-like Email Application

A comprehensive Spring Boot email application built with Java 25, featuring user authentication, email management, and real-time chat capabilities.

## Features

- **User Authentication**
  - Sign Up with validation
  - Sign In with JWT authentication
  - Secure password encryption using BCrypt
  - Session management with JWT tokens

- **Email Management**
  - Compose and send emails
  - Save drafts
  - View inbox, sent, and draft emails
  - Mark emails as read
  - Star/unstar emails
  - Delete emails
  - Support for CC and BCC recipients

- **Real-time Chat**
  - Individual chat between users
  - WebSocket support for real-time messaging
  - Message read status
  - Conversation history
  - REST API and WebSocket endpoints

- **Modern Tech Stack**
  - Spring Boot 3.3.0
  - Java 25
  - Maven Build Tool
  - MySQL Database
  - MongoDB for Chat Messages
  - JWT for Authentication
  - WebSocket for Real-time Communication
  - Thymeleaf for Frontend Templates
  - Bootstrap 5 for UI

## Prerequisites

Before running the application, ensure you have:

- Java 25 JDK installed
- Maven 3.8.1 or later
- MySQL 8.0 or later
- MongoDB 5.0 or later
- Git

## Installation & Setup

### 1. Clone and Navigate to Project

```bash
cd /Users/aghilkrishna/IdeaProjects/KrrishMail
```

### 2. Install Dependencies

```bash
mvn clean install
```

### 3. Database Setup

#### MySQL Setup
```bash
# Create database
CREATE DATABASE krrishmail;

# The application will auto-create tables using JPA
```

#### MongoDB Setup
```bash
# MongoDB should be running on default port 27017
# Create database (automatic)
use krrishmail_chat
```

### 4. Configure Application Properties

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/krrishmail
    username: root
    password: root  # Change to your MySQL password
  
  data:
    mongodb:
      uri: mongodb://localhost:27017/krrishmail_chat

jwt:
  secret: your-very-secret-key-change-this-in-production-environment-please-make-it-long-and-secure
```

### 5. Run the Application

```bash
mvn spring-boot:run
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/krrish-mail-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication Endpoints

- **POST** `/api/auth/signup` - Create a new user account
- **POST** `/api/auth/signin` - Login and get JWT token

### Email Endpoints

- **POST** `/api/emails/compose` - Save email as draft
- **POST** `/api/emails/send` - Send an email
- **GET** `/api/emails/inbox` - Get inbox emails
- **GET** `/api/emails/drafts` - Get draft emails
- **GET** `/api/emails/sent` - Get sent emails
- **PUT** `/api/emails/{id}/read` - Mark email as read
- **PUT** `/api/emails/{id}/star` - Toggle star on email
- **DELETE** `/api/emails/{id}` - Delete an email

### Chat Endpoints

- **POST** `/api/chats/send` - Send a chat message
- **GET** `/api/chats/conversation/{userId}` - Get conversation with a user
- **GET** `/api/chats/all` - Get all conversations
- **PUT** `/api/chats/{messageId}/read` - Mark message as read
- **DELETE** `/api/chats/{messageId}` - Delete a message

### WebSocket Endpoints

- **WS** `/api/ws/chat` - WebSocket endpoint for real-time chat
  - `/app/chat.sendMessage` - Send public message
  - `/app/chat.addUser` - Add user to chat
  - `/app/chat.privateMessage` - Send private message
  - `/topic/public` - Subscribe to public messages
  - `/user/{userId}/queue/messages` - Subscribe to private messages

## Frontend Pages

### Sign In Page
- Login with email and password
- Link to sign up page
- JWT token storage in localStorage

### Sign Up Page
- User registration with validation
- Email, password, and profile information
- Auto-login after successful registration

### Dashboard
- **Sidebar Navigation**
  - Inbox
  - Drafts
  - Sent
  - Chat

- **Inbox**
  - View all received emails
  - Email details with sender, date, subject, preview

- **Compose**
  - Write and send emails
  - Support for TO, CC, BCC recipients
  - Save as draft option

- **Drafts**
  - View saved drafts
  - Edit and send later

- **Sent**
  - View sent emails
  - Check delivery status and date

- **Chat**
  - Real-time chat with other users
  - Conversation list
  - Message history
  - Type and send messages instantly

## Project Structure

```
KrrishMail/
├── src/
│   ├── main/
│   │   ├── java/com/krrishmail/
│   │   │   ├── KrrishMailApplication.java
│   │   │   ├── config/
│   │   │   │   └── WebSocketConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── EmailController.java
│   │   │   │   ├── ChatController.java
│   │   │   │   ├── WebSocketChatController.java
│   │   │   │   └── ViewController.java
│   │   │   ├── document/
│   │   │   │   └── ChatMessage.java
│   │   │   ├── dto/
│   │   │   │   ├── SignUpRequest.java
│   │   │   │   ├── SignInRequest.java
│   │   │   │   ├── AuthResponse.java
│   │   │   │   ├── EmailRequest.java
│   │   │   │   ├── EmailResponse.java
│   │   │   │   ├── ChatMessageRequest.java
│   │   │   │   └── ChatMessageResponse.java
│   │   │   ├── entity/
│   │   │   │   ├── User.java
│   │   │   │   ├── Email.java
│   │   │   │   └── EmailRecipient.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── EmailRepository.java
│   │   │   │   ├── EmailRecipientRepository.java
│   │   │   │   └── ChatMessageRepository.java
│   │   │   ├── security/
│   │   │   │   ├── JwtUtil.java
│   │   │   │   ├── JwtAuthenticationFilter.java
│   │   │   │   └── SecurityConfig.java
│   │   │   └── service/
│   │   │       ├── AuthService.java
│   │   │       ├── EmailService.java
│   │   │       ├── ChatService.java
│   │   │       └── UserDetailsServiceImpl.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── templates/
│   │           ├── signin.html
│   │           ├── signup.html
│   │           └── dashboard.html
│   └── test/
│       └── java/
└── pom.xml
```

## Key Technologies Used

- **Spring Boot 3.3.0** - Latest Spring Boot framework
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Database ORM
- **Spring Data MongoDB** - NoSQL database support
- **Spring WebSocket** - Real-time communication
- **JWT (JJWT)** - Token-based authentication
- **MySQL Connector** - SQL database driver
- **Lombok** - Reduce boilerplate code
- **Thymeleaf** - Server-side template engine
- **Bootstrap 5** - Frontend styling
- **Java 25** - Latest Java language features

## Security Features

- **Password Encryption** - BCrypt password hashing
- **JWT Authentication** - Secure token-based authentication
- **CORS Configuration** - Cross-origin resource sharing
- **Role-based Access** - User roles and authorization
- **Secure Headers** - HTTP security headers

## Testing the Application

### 1. Create Users
- Sign up with two different accounts
- Example: user1@example.com and user2@example.com

### 2. Send Emails
- Login as user1
- Navigate to Inbox
- Click Compose
- Send email to user2@example.com

### 3. Check Inbox
- Login as user2
- View received emails in Inbox

### 4. Chat
- Send chat messages between users
- See real-time message delivery

## Future Enhancements

- Email attachments support
- Email search and filtering
- Email scheduling
- Contact list management
- Email templates
- Email forwarding
- Message read receipts
- Typing indicators
- User profile customization
- Email encryption
- Mobile app
- Email notifications

## Troubleshooting

### Database Connection Issues
- Ensure MySQL is running: `mysql -u root -p`
- Verify database exists: `SHOW DATABASES;`

### MongoDB Connection Issues
- Ensure MongoDB is running: `mongod`
- Check MongoDB connection string in `application.yml`

### Port Already in Use
- Change port in `application.yml`: `server.port: 8081`

### JWT Token Issues
- Clear localStorage and login again
- Ensure JWT secret is configured properly

## Contributing

Feel free to fork this project and submit pull requests for any improvements.

## License

This project is licensed under the MIT License - see LICENSE file for details.

## Support

For issues and questions, please create an issue in the repository.

---

**Created**: 2026
**Version**: 1.0.0
**Author**: Development Team

