# PostgreSQL Configuration Guide for KrrishMail

## 📋 Database Configuration Updated

Your KrrishMail application has been **updated to use PostgreSQL** instead of MySQL. All credentials are now managed through **environment variables** for security.

---

## 🔐 Environment Variables

The following environment variables are required:

### Required Variables
```bash
DB_HOST              # PostgreSQL host (e.g., ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech)
DB_PORT              # PostgreSQL port (default: 5432)
DB_NAME              # Database name (e.g., neondb)
DB_USERNAME          # Database username (e.g., neondb_owner)
DB_PASSWORD          # Database password
DB_SSLMODE           # SSL mode for connection (require for production, disable for local)
DB_CHANNEL_BINDING   # Channel binding (require for Neon.tech, disable for local)
```

### Optional Variables (with defaults)
```bash
DB_HOST              # Default: localhost
DB_PORT              # Default: 5432
DB_NAME              # Default: krrishmail
DB_USERNAME          # Default: postgres
DB_PASSWORD          # Default: postgres
DB_SSLMODE           # Default: disable
DB_CHANNEL_BINDING   # Default: disable
```

---

## 🎯 Neon.tech PostgreSQL Configuration

For your Neon.tech PostgreSQL database, use these environment variables:

```bash
DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
DB_PORT=5432
DB_NAME=neondb
DB_USERNAME=neondb_owner
DB_PASSWORD=herepassword
DB_SSLMODE=require
DB_CHANNEL_BINDING=require
```

---

## 🚀 Running the Application

### Option 1: Command Line with Environment Variables

```bash
# Development Mode
mvn spring-boot:run \
  -Dspring-boot.run.arguments=--spring.profiles.active=dev \
  -Dspring-boot.run.environment.DB_HOST=localhost \
  -Dspring-boot.run.environment.DB_PORT=5432 \
  -Dspring-boot.run.environment.DB_NAME=krrishmail \
  -Dspring-boot.run.environment.DB_USERNAME=postgres \
  -Dspring-boot.run.environment.DB_PASSWORD=postgres \
  -Dspring-boot.run.environment.DB_SSLMODE=disable \
  -Dspring-boot.run.environment.DB_CHANNEL_BINDING=disable

# Production Mode (with Neon.tech)
mvn spring-boot:run \
  -Dspring-boot.run.arguments=--spring.profiles.active=prod \
  -Dspring-boot.run.environment.DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech \
  -Dspring-boot.run.environment.DB_PORT=5432 \
  -Dspring-boot.run.environment.DB_NAME=neondb \
  -Dspring-boot.run.environment.DB_USERNAME=neondb_owner \
  -Dspring-boot.run.environment.DB_PASSWORD=herepassword \
  -Dspring-boot.run.environment.DB_SSLMODE=require \
  -Dspring-boot.run.environment.DB_CHANNEL_BINDING=require
```

### Option 2: Export Environment Variables

```bash
# Export variables
export DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
export DB_PORT=5432
export DB_NAME=neondb
export DB_USERNAME=neondb_owner
export DB_PASSWORD=herepassword
export DB_SSLMODE=require
export DB_CHANNEL_BINDING=require

# Run application
mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=prod
```

### Option 3: Create .env File

Create a `.env` file in project root:

```bash
# .env file
DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
DB_PORT=5432
DB_NAME=neondb
DB_USERNAME=neondb_owner
DB_PASSWORD=herepassword
DB_SSLMODE=require
DB_CHANNEL_BINDING=require
SPRING_PROFILES_ACTIVE=prod
JWT_SECRET=your-secure-secret-key
JWT_EXPIRATION=86400000
```

Then create a startup script:

```bash
#!/bin/bash
# startup.sh
source .env
mvn spring-boot:run \
  -Dspring-boot.run.environment.DB_HOST=$DB_HOST \
  -Dspring-boot.run.environment.DB_PORT=$DB_PORT \
  -Dspring-boot.run.environment.DB_NAME=$DB_NAME \
  -Dspring-boot.run.environment.DB_USERNAME=$DB_USERNAME \
  -Dspring-boot.run.environment.DB_PASSWORD=$DB_PASSWORD \
  -Dspring-boot.run.environment.DB_SSLMODE=$DB_SSLMODE \
  -Dspring-boot.run.environment.DB_CHANNEL_BINDING=$DB_CHANNEL_BINDING
```

### Option 4: Docker with Environment Variables

```bash
docker run -it \
  -e DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech \
  -e DB_PORT=5432 \
  -e DB_NAME=neondb \
  -e DB_USERNAME=neondb_owner \
  -e DB_PASSWORD=herepassword \
  -e DB_SSLMODE=require \
  -e DB_CHANNEL_BINDING=require \
  -e SPRING_PROFILES_ACTIVE=prod \
  -p 8080:8080 \
  krrishmail:latest
```

---

## 📝 Configuration Files Updated

### 1. **application.yml** (Default)
```yaml
datasource:
  url: jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:krrishmail}?sslmode=${DB_SSLMODE:disable}&channel_binding=${DB_CHANNEL_BINDING:disable}
  username: ${DB_USERNAME:postgres}
  password: ${DB_PASSWORD:postgres}
  driver-class-name: org.postgresql.Driver
```

### 2. **application-dev.yml** (Development)
```yaml
datasource:
  url: jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:krrishmail}?sslmode=${DB_SSLMODE:disable}&channel_binding=${DB_CHANNEL_BINDING:disable}
  username: ${DB_USERNAME:postgres}
  password: ${DB_PASSWORD:postgres}
  driver-class-name: org.postgresql.Driver
  hikari:
    maximum-pool-size: 10
    minimum-idle: 2
```

### 3. **application-prod.yml** (Production)
```yaml
datasource:
  url: jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}?sslmode=${DB_SSLMODE:require}&channel_binding=${DB_CHANNEL_BINDING:require}
  username: ${DB_USERNAME}
  password: ${DB_PASSWORD}
  driver-class-name: org.postgresql.Driver
  hikari:
    maximum-pool-size: 20
    minimum-idle: 5
```

---

## 🐳 Docker Compose with PostgreSQL

Update your `docker-compose.yml`:

```yaml
version: '3.8'

services:
  # PostgreSQL Database
  postgres:
    image: postgres:15-alpine
    container_name: krrishmail-postgres
    environment:
      POSTGRES_DB: ${DB_NAME:-krrishmail}
      POSTGRES_USER: ${DB_USERNAME:-postgres}
      POSTGRES_PASSWORD: ${DB_PASSWORD:-postgres}
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    networks:
      - krrishmail-network
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U ${DB_USERNAME:-postgres}"]
      interval: 10s
      timeout: 5s
      retries: 5

  # MongoDB for Chat
  mongodb:
    image: mongo:5.0
    container_name: krrishmail-mongodb
    environment:
      MONGO_INITDB_ROOT_USERNAME: root
      MONGO_INITDB_ROOT_PASSWORD: root
      MONGO_INITDB_DATABASE: krrishmail_chat
    ports:
      - "27017:27017"
    volumes:
      - mongo_data:/data/db
    networks:
      - krrishmail-network
    healthcheck:
      test: echo 'db.runCommand("ping").ok' | mongosh localhost/krrishmail_chat --quiet
      interval: 10s
      timeout: 5s
      retries: 5

  # KrrishMail Application
  krrishmail-app:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: krrishmail-app
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/${DB_NAME:-krrishmail}?sslmode=disable&channel_binding=disable
      SPRING_DATASOURCE_USERNAME: ${DB_USERNAME:-postgres}
      SPRING_DATASOURCE_PASSWORD: ${DB_PASSWORD:-postgres}
      SPRING_DATA_MONGODB_URI: mongodb://root:root@mongodb:27017/krrishmail_chat?authSource=admin
      JWT_SECRET: ${JWT_SECRET:-your-secret-key}
      JWT_EXPIRATION: ${JWT_EXPIRATION:-86400000}
      SPRING_PROFILES_ACTIVE: ${SPRING_PROFILES_ACTIVE:-dev}
    depends_on:
      postgres:
        condition: service_healthy
      mongodb:
        condition: service_healthy
    networks:
      - krrishmail-network

volumes:
  postgres_data:
  mongo_data:

networks:
  krrishmail-network:
    driver: bridge
```

Run with .env file:
```bash
docker-compose --env-file .env up
```

---

## 🔧 Local Development Setup

### For Local PostgreSQL (Development)

```bash
# 1. Install PostgreSQL
brew install postgresql

# 2. Start PostgreSQL
brew services start postgresql

# 3. Create database
createdb krrishmail

# 4. Create user
psql krrishmail -c "CREATE USER postgres WITH PASSWORD 'postgres';"
psql krrishmail -c "ALTER ROLE postgres CREATEDB;"

# 5. Run application
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=krrishmail
export DB_USERNAME=postgres
export DB_PASSWORD=postgres
export DB_SSLMODE=disable
export DB_CHANNEL_BINDING=disable

mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=dev
```

### For Neon.tech PostgreSQL (Production)

```bash
# 1. Export environment variables
export DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
export DB_PORT=5432
export DB_NAME=neondb
export DB_USERNAME=neondb_owner
export DB_PASSWORD=herepassword
export DB_SSLMODE=require
export DB_CHANNEL_BINDING=require

# 2. Build application
mvn clean package

# 3. Run application
java -jar target/krrish-mail-1.0.0.jar --spring.profiles.active=prod
```

---

## 📊 Connection String Format

### Neon.tech Format
```
postgresql://neondb_owner:herepassword@ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech/neondb?sslmode=require&channel_binding=require
```

### JDBC Format (Used by Application)
```
jdbc:postgresql://ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech:5432/neondb?sslmode=require&channel_binding=require
```

With environment variables:
```
jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}?sslmode=${DB_SSLMODE}&channel_binding=${DB_CHANNEL_BINDING}
```

---

## ✅ Verification

Test database connection:

```bash
# Using psql (for local)
psql -h localhost -U postgres -d krrishmail

# Using psql (for Neon.tech)
psql postgresql://neondb_owner:herepassword@ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech/neondb

# Using application logs
# When application starts, check for: "HikariPool - Connection is good"
```

---

## 🔐 Security Best Practices

### ✅ Never Commit Credentials
```bash
# Add to .gitignore
.env
.env.local
*.env
application-prod.yml (optional)
```

### ✅ Use Environment Variables
```bash
# Always use environment variables for sensitive data
export DB_PASSWORD=your_actual_password

# Never put in code:
# DB_PASSWORD=your_actual_password  # ❌ WRONG
```

### ✅ Use Secure URLs
```bash
# Always use SSL for production
sslmode=require
channel_binding=require

# Only disable for local development
sslmode=disable
channel_binding=disable
```

### ✅ Store Secrets Securely
```bash
# Use AWS Secrets Manager, Azure Key Vault, etc.
# Or use CI/CD secrets (GitHub, GitLab)
# Never use hardcoded credentials
```

---

## 📋 Maven Dependency Updated

The `pom.xml` has been updated to include PostgreSQL driver:

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.1</version>
    <scope>runtime</scope>
</dependency>
```

**Old dependency (MySQL) has been removed.**

---

## 🚀 Quick Start Commands

### Development (Local PostgreSQL)
```bash
mvn clean install

export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=krrishmail
export DB_USERNAME=postgres
export DB_PASSWORD=postgres
export DB_SSLMODE=disable
export DB_CHANNEL_BINDING=disable

mvn spring-boot:run
```

### Production (Neon.tech)
```bash
mvn clean package

export DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
export DB_PORT=5432
export DB_NAME=neondb
export DB_USERNAME=neondb_owner
export DB_PASSWORD=herepassword
export DB_SSLMODE=require
export DB_CHANNEL_BINDING=require
export SPRING_PROFILES_ACTIVE=prod

java -jar target/krrish-mail-1.0.0.jar
```

---

## 📚 Related Documentation

- **README.md** - Project overview
- **SETUP.md** - Installation guide
- **QUICKSTART.md** - Quick start guide
- **.env.example** - Example environment file

---

## ✨ Summary of Changes

| Component | Before | After |
|-----------|--------|-------|
| **Database** | MySQL 8.0 | PostgreSQL 15+ |
| **Driver** | mysql-connector-j | postgresql |
| **Credentials** | Hardcoded | Environment variables |
| **Connection Pool** | Default | Configurable (hikari) |
| **SSL Support** | Limited | Full SSL/TLS support |

---

## 🎉 Configuration Complete!

Your application is now configured to use PostgreSQL with environment variables for secure credential management.

**Next Steps:**
1. Set up your environment variables
2. Run the application
3. Verify database connection in logs

---

*Last Updated: March 5, 2026*
*PostgreSQL Configuration v1.0*

