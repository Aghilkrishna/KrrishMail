# KrrishMail - Installation & Setup Guide

## Complete Step-by-Step Setup Instructions

### System Requirements

- **Java**: Java 25 JDK
- **Maven**: 3.8.1 or later
- **MySQL**: 8.0 or later
- **MongoDB**: 5.0 or later
- **Git**: Latest version

### Quick Start (macOS)

#### 1. Install Required Software

##### Install Java 25
```bash
# Using Homebrew
brew install openjdk@25

# Verify installation
java -version
```

##### Install Maven
```bash
# Using Homebrew
brew install maven

# Verify installation
mvn -version
```

##### Install MySQL
```bash
# Using Homebrew
brew install mysql

# Start MySQL service
brew services start mysql

# Verify installation
mysql --version
```

##### Install MongoDB
```bash
# Using Homebrew
brew install mongodb-community

# Start MongoDB service
brew services start mongodb-community

# Verify installation
mongod --version
```

#### 2. Create Databases

##### MySQL Setup
```bash
# Connect to MySQL
mysql -u root

# Create database
CREATE DATABASE krrishmail CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# Verify creation
SHOW DATABASES;
EXIT;
```

##### MongoDB Setup
```bash
# MongoDB database will be created automatically by the application
# Verify MongoDB is running
mongo --version
```

#### 3. Clone and Setup Project

```bash
# Navigate to your projects directory
cd /Users/aghilkrishna/IdeaProjects/KrrishMail

# If not already there, initialize git repo
git init

# Install Maven dependencies
mvn clean install

# This will download all required dependencies (may take a few minutes)
```

#### 4. Configure Application Properties

Edit `src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: krrish-mail
  
  datasource:
    url: jdbc:mysql://localhost:3306/krrishmail
    username: root
    password: root  # Change if you set a MySQL password
    driver-class-name: com.mysql.cj.jdbc.Driver
  
  jpa:
    hibernate:
      ddl-auto: update  # Creates/updates tables automatically
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect
        format_sql: true
  
  data:
    mongodb:
      uri: mongodb://localhost:27017/krrishmail_chat
  
  servlet:
    multipart:
      max-file-size: 10MB
      max-request-size: 10MB

server:
  port: 8080
  servlet:
    context-path: /api

jwt:
  secret: your-very-secret-key-change-this-in-production-environment-please-make-it-long-and-secure
  expiration: 86400000 # 24 hours

logging:
  level:
    root: INFO
    com.krrishmail: DEBUG
```

**⚠️ IMPORTANT**: For production, generate a strong JWT secret:
```bash
# Generate a random secret (macOS)
openssl rand -base64 32
```

#### 5. Run the Application

##### Using Maven
```bash
cd /Users/aghilkrishna/IdeaProjects/KrrishMail
mvn spring-boot:run
```

##### Using Java Command
```bash
mvn clean package
java -jar target/krrish-mail-1.0.0.jar
```

##### Using IDE (IntelliJ IDEA)
1. Open the project in IntelliJ
2. Right-click on `KrrishMailApplication.java`
3. Click "Run 'KrrishMailApplication.main()'"

The application will start with output:
```
Started KrrishMailApplication in X.XXX seconds
```

Access the application at: `http://localhost:8080`

#### 6. Test the Application

##### Create Test Users

**User 1:**
- Email: alice@example.com
- Password: Password123!
- Name: Alice Smith

**User 2:**
- Email: bob@example.com
- Password: Password123!
- Name: Bob Johnson

1. Open `http://localhost:8080/signup`
2. Fill in the registration form
3. Click "Create Account"

##### Send an Email

1. Login as Alice (alice@example.com)
2. Click "Compose"
3. Fill in:
   - To: bob@example.com
   - Subject: Test Email
   - Body: Hello Bob!
4. Click "Send Email"

##### Check Inbox

1. Logout
2. Login as Bob (bob@example.com)
3. Check inbox - you should see Alice's email

##### Test Chat

1. While logged as Bob, click "Chat" tab
2. Click on "Alice Smith" in conversations (if she hasn't chatted, send from Alice first)
3. Type a message and send
4. Logout and login as Alice to see the message

### Troubleshooting

#### MySQL Connection Error
```
Error: Unable to load authentication plugin 'caching_sha2_password'
```

Solution:
```bash
mysql -u root
ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY 'root';
FLUSH PRIVILEGES;
EXIT;
```

#### Port 8080 Already in Use
```bash
# Find process using port 8080
lsof -i :8080

# Kill the process
kill -9 <PID>

# Or change port in application.yml:
server:
  port: 8081
```

#### MongoDB Connection Failed
```bash
# Start MongoDB service
brew services start mongodb-community

# Check if running
brew services list
```

#### Maven Build Issues
```bash
# Clear Maven cache
mvn clean
rm -rf ~/.m2/repository

# Rebuild
mvn clean install
```

#### Java Version Issues
```bash
# Check current Java version
java -version

# Set JAVA_HOME (add to ~/.zshrc)
export JAVA_HOME=/Library/Java/JavaVirtualMachines/openjdk-25.jdk/Contents/Home

# Apply changes
source ~/.zshrc
```

### Docker Setup (Alternative)

#### Docker Compose Configuration

Create a `docker-compose.yml` file in the project root:

```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    environment:
      MYSQL_DATABASE: krrishmail
      MYSQL_ROOT_PASSWORD: root
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql

  mongodb:
    image: mongo:5.0
    ports:
      - "27017:27017"
    volumes:
      - mongo_data:/data/db

volumes:
  mysql_data:
  mongo_data:
```

Run with Docker:
```bash
docker-compose up -d
```

### Environment Variables (Production)

Create `.env` file in project root:

```env
JAVA_VERSION=25
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/krrishmail
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=your_password
SPRING_DATA_MONGODB_URI=mongodb://localhost:27017/krrishmail_chat
JWT_SECRET=your_generated_secret_key
JWT_EXPIRATION=86400000
SERVER_PORT=8080
SPRING_PROFILES_ACTIVE=prod
```

### IDE Setup

#### IntelliJ IDEA
1. File → Open → Select KrrishMail folder
2. Trust the project when prompted
3. Wait for Maven dependencies to download
4. Run → Run 'KrrishMailApplication'

#### VS Code
1. Install extensions:
   - Extension Pack for Java
   - Spring Boot Extension Pack
2. File → Open Folder → Select KrrishMail
3. Run → Start Debugging

#### Eclipse
1. File → Import → Existing Maven Projects
2. Select KrrishMail folder
3. Right-click project → Run As → Spring Boot App

### Project Structure Verification

Ensure all these files exist:

```
KrrishMail/
├── pom.xml ✓
├── README.md ✓
├── SETUP.md ✓ (this file)
├── .gitignore ✓
├── src/main/
│   ├── java/com/krrishmail/
│   │   ├── KrrishMailApplication.java ✓
│   │   ├── controller/ ✓
│   │   ├── service/ ✓
│   │   ├── repository/ ✓
│   │   ├── entity/ ✓
│   │   ├── document/ ✓
│   │   ├── dto/ ✓
│   │   ├── security/ ✓
│   │   ├── config/ ✓
│   │   └── exception/ ✓
│   └── resources/
│       ├── application.yml ✓
│       └── templates/ ✓
└── target/ (generated after build)
```

### Next Steps

After successful installation:

1. **Read API Documentation** - See API endpoints in README.md
2. **Explore Frontend** - Visit http://localhost:8080
3. **Test Features** - Create accounts and send emails
4. **Customize** - Modify templates in `src/main/resources/templates/`
5. **Deploy** - Build JAR and deploy to server

### Getting Help

If you encounter any issues:

1. Check logs: `src/main/resources/application.yml` (logging level)
2. Verify services are running: MySQL, MongoDB
3. Clear cache: `mvn clean` and rebuild
4. Check ports: 8080 (app), 3306 (MySQL), 27017 (MongoDB)
5. Review error messages in console

### Production Deployment

For production deployment:

1. Update `application.yml` with production database credentials
2. Change JWT secret to a strong, random value
3. Set `spring.jpa.hibernate.ddl-auto` to `validate`
4. Enable HTTPS
5. Configure proper CORS origins
6. Use environment variables for sensitive data
7. Enable logging and monitoring

---

**Created**: 2026
**Version**: 1.0.0

