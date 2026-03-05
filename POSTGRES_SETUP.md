# ✅ PostgreSQL Configuration - Setup Guide

## 🎯 Overview

Your KrrishMail application has been **updated to use PostgreSQL** with **environment variable configuration**. This guide will help you set up and run the application with your Neon.tech PostgreSQL database.

---

## 📋 Changes Made

### Configuration Files Updated
- ✅ **application.yml** - Default configuration with environment variables
- ✅ **application-dev.yml** - Development profile (local PostgreSQL)
- ✅ **application-prod.yml** - Production profile (Neon.tech)
- ✅ **pom.xml** - PostgreSQL driver added, MySQL removed

### New Files Created
- ✅ **.env.example** - Example environment file
- ✅ **POSTGRES_CONFIG.md** - Detailed PostgreSQL guide
- ✅ **start.sh** - Startup script with environment loading
- ✅ **POSTGRES_SETUP.md** - This file

### Security Improvements
- ✅ No hardcoded credentials
- ✅ Environment variables for all sensitive data
- ✅ .env files excluded from git
- ✅ Different SSL settings for dev/prod

---

## 🚀 Quick Start (3 Steps)

### Step 1: Create .env File
```bash
cd /Users/aghilkrishna/IdeaProjects/KrrishMail
cp .env.example .env
```

### Step 2: Update .env with Your Credentials
```bash
# Edit .env
nano .env  # or use your preferred editor
```

Update with your Neon.tech credentials:
```bash
DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
DB_PORT=5432
DB_NAME=neondb
DB_USERNAME=neondb_owner
DB_PASSWORD=herepassword  # Replace with actual password
DB_SSLMODE=require
DB_CHANNEL_BINDING=require
SPRING_PROFILES_ACTIVE=prod
```

### Step 3: Run the Application
```bash
chmod +x start.sh
./start.sh
```

---

## 🔧 Detailed Setup Instructions

### Option A: Using the Startup Script (Recommended)

```bash
# 1. Navigate to project
cd /Users/aghilkrishna/IdeaProjects/KrrishMail

# 2. Copy example .env file
cp .env.example .env

# 3. Edit .env with your credentials
nano .env

# 4. Make script executable
chmod +x start.sh

# 5. Run the application
./start.sh
```

The script will:
- Load environment variables from .env
- Display configuration
- Build project (first time only)
- Start the application with all environment variables

### Option B: Manual Setup with Export

```bash
# 1. Navigate to project
cd /Users/aghilkrishna/IdeaProjects/KrrishMail

# 2. Export environment variables
export DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
export DB_PORT=5432
export DB_NAME=neondb
export DB_USERNAME=neondb_owner
export DB_PASSWORD=herepassword
export DB_SSLMODE=require
export DB_CHANNEL_BINDING=require
export SPRING_PROFILES_ACTIVE=prod

# 3. Build and run
mvn clean install
mvn spring-boot:run
```

### Option C: Using Docker

```bash
# 1. Build Docker image
docker build -t krrishmail:latest .

# 2. Run with environment variables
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

## 📝 Environment Variables Reference

### Required Variables
```bash
DB_HOST              # PostgreSQL host address
DB_PORT              # PostgreSQL port number
DB_NAME              # Database name
DB_USERNAME          # Database username
DB_PASSWORD          # Database password
DB_SSLMODE           # SSL mode (require for Neon, disable for local)
DB_CHANNEL_BINDING   # Channel binding (require for Neon, disable for local)
```

### Optional Variables
```bash
JWT_SECRET           # JWT signing secret (default: provided)
JWT_EXPIRATION       # Token expiration (default: 24 hours)
SPRING_PROFILES_ACTIVE # Active profile (dev, prod)
SERVER_PORT          # Application port (default: 8080)
```

### For Neon.tech
```bash
DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
DB_PORT=5432
DB_NAME=neondb
DB_USERNAME=neondb_owner
DB_PASSWORD=herepassword
DB_SSLMODE=require
DB_CHANNEL_BINDING=require
SPRING_PROFILES_ACTIVE=prod
```

### For Local PostgreSQL (Development)
```bash
DB_HOST=localhost
DB_PORT=5432
DB_NAME=krrishmail
DB_USERNAME=postgres
DB_PASSWORD=postgres
DB_SSLMODE=disable
DB_CHANNEL_BINDING=disable
SPRING_PROFILES_ACTIVE=dev
```

---

## 🔐 Security Notes

### ✅ DO
- ✅ Use .env file for local development
- ✅ Add .env to .gitignore (already done)
- ✅ Use environment variables in CI/CD
- ✅ Store secrets in vault/secrets manager
- ✅ Use SSL for production (sslmode=require)
- ✅ Rotate passwords regularly

### ❌ DON'T
- ❌ Commit .env files to git
- ❌ Hardcode credentials in code
- ❌ Share .env files via email/chat
- ❌ Use weak passwords
- ❌ Disable SSL in production
- ❌ Log sensitive information

---

## 📊 Connection Verification

### Test Database Connection

**From Terminal:**
```bash
# Using psql (install if needed: brew install postgresql)
psql postgresql://neondb_owner:herepassword@ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech/neondb

# Should show: neondb=>
```

**From Application Logs:**
After running the application, look for:
```
HikariPool - Connection is good
Hibernate: select version()
```

---

## 🐛 Troubleshooting

### Problem: "Cannot connect to database"

**Solution 1: Check environment variables**
```bash
# Verify variables are set
echo $DB_HOST
echo $DB_PASSWORD  # Should show masked password

# Re-export if needed
export DB_PASSWORD=your_actual_password
```

**Solution 2: Verify connection string**
```bash
# Test psql connection
psql postgresql://neondb_owner:herepassword@ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech/neondb

# If fails, check:
# - Password is correct
# - Host is accessible
# - SSL settings are correct
```

**Solution 3: Check application.yml**
```bash
# Verify datasource URL in logs shows correct host
# Should see something like:
# HikariPool - Added connection conn_id_0: jdbc:postgresql://ep-flat-scene-a115bs3k...
```

### Problem: "SSL connection error"

**Solution:**
```bash
# Verify SSL settings in .env
export DB_SSLMODE=require
export DB_CHANNEL_BINDING=require

# Check logs for SSL errors
# Look for: "FATAL: ssl_channel_binding mismatch"
```

### Problem: "Cannot read .env file"

**Solution:**
```bash
# Verify .env exists
ls -la .env

# Verify file has read permissions
chmod 644 .env

# Verify format (no extra spaces)
cat .env | head -5

# Check for carriage returns (Windows line endings)
file .env  # Should show: ASCII text
```

### Problem: "Build fails with PostgreSQL driver"

**Solution:**
```bash
# Clear Maven cache
rm -rf ~/.m2/repository/org/postgresql

# Rebuild
mvn clean install -U

# Check pom.xml has PostgreSQL dependency
grep -A 3 "postgresql" pom.xml
```

---

## ✅ Verification Checklist

After setup, verify:
- [ ] .env file created with correct credentials
- [ ] .env is NOT committed to git
- [ ] Database connection test successful
- [ ] Application starts without errors
- [ ] Tables created in PostgreSQL
- [ ] Application accessible at http://localhost:8080

---

## 📚 Files Modified

| File | Changes |
|------|---------|
| **application.yml** | Updated to use PostgreSQL, added env vars |
| **application-dev.yml** | Updated to PostgreSQL with dev settings |
| **application-prod.yml** | Updated to PostgreSQL with prod settings |
| **pom.xml** | MySQL removed, PostgreSQL driver added |
| **.gitignore** | Added .env patterns |

## 📚 Files Created

| File | Purpose |
|------|---------|
| **.env.example** | Example environment file |
| **start.sh** | Startup script |
| **POSTGRES_CONFIG.md** | Detailed PostgreSQL guide |
| **POSTGRES_SETUP.md** | This file |

---

## 🎯 Next Steps

1. **Create .env file:**
   ```bash
   cp .env.example .env
   ```

2. **Edit with your credentials:**
   ```bash
   nano .env
   ```

3. **Make script executable:**
   ```bash
   chmod +x start.sh
   ```

4. **Start application:**
   ```bash
   ./start.sh
   ```

5. **Verify success:**
   - Check logs for "Started KrrishMailApplication"
   - Visit http://localhost:8080

---

## 💡 Tips

### For Development
```bash
# Use local PostgreSQL for faster iteration
DB_HOST=localhost
DB_SSLMODE=disable
SPRING_PROFILES_ACTIVE=dev
```

### For Production
```bash
# Use Neon.tech for reliability
DB_HOST=ep-flat-scene-a115bs3k-pooler.ap-southeast-1.aws.neon.tech
DB_SSLMODE=require
SPRING_PROFILES_ACTIVE=prod
```

### Quick Commands
```bash
# View current configuration
cat .env | grep -v ^# | grep -v ^$

# Test connection
psql "postgresql://$DB_USERNAME:$DB_PASSWORD@$DB_HOST:$DB_PORT/$DB_NAME"

# View application logs
tail -f application.log

# Restart application (in another terminal)
./start.sh
```

---

## 📞 Support

If you encounter issues:

1. Check **POSTGRES_CONFIG.md** for detailed information
2. Review **Troubleshooting** section above
3. Check application logs for error messages
4. Verify environment variables: `env | grep DB_`
5. Verify .env file format

---

## 🎉 You're All Set!

Your KrrishMail application is now configured to use PostgreSQL with secure environment variable management.

**Start with:**
```bash
./start.sh
```

Then visit: http://localhost:8080

---

*Last Updated: March 5, 2026*
*PostgreSQL Configuration Setup v1.0*

