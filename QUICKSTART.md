# KrrishMail - Quick Start Guide (5 Minutes)

## 🚀 Get Running in 5 Minutes!

This guide will help you start the KrrishMail application immediately.

---

## ⚡ Prerequisites Check

Before starting, ensure you have:

```bash
# Check Java 25
java -version
# Should show: openjdk 25.0.x or similar

# Check Maven
mvn -version
# Should show: Apache Maven 3.8.1 or later

# Check MySQL is running
mysql --version
# If not running: brew services start mysql

# Check MongoDB is running
mongod --version
# If not running: brew services start mongodb-community
```

---

## 🎯 Start in 5 Steps

### Step 1: Navigate to Project (30 seconds)
```bash
cd /Users/aghilkrishna/IdeaProjects/KrrishMail
```

### Step 2: Verify MySQL Database Exists (1 minute)
```bash
# Connect to MySQL
mysql -u root -p root

# Inside MySQL console:
CREATE DATABASE krrishmail CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
SHOW DATABASES;  # You should see 'krrishmail'
EXIT;
```

### Step 3: Build the Application (2-3 minutes)
```bash
mvn clean install
```

This will:
- Download all dependencies
- Compile the code
- Verify the build is successful

**Expected output**: `BUILD SUCCESS`

### Step 4: Run the Application (30 seconds)
```bash
mvn spring-boot:run
```

Wait for output: `Started KrrishMailApplication in X.XXX seconds`

### Step 5: Access the Application (30 seconds)
Open your browser and go to:
```
http://localhost:8080
```

You should see the **Sign In** page.

---

## ✅ Verify It's Working

### Create Your First Account
1. Click **"Sign up here"** link
2. Fill in the form:
   - First Name: `John`
   - Last Name: `Doe`
   - Email: `john@example.com`
   - Password: `TestPassword123!`
   - Confirm Password: `TestPassword123!`
3. Click **"Create Account"**
4. You'll be redirected to the **Dashboard**

### Create Second Account (for testing)
1. Click your name (top-right) → **Sign Out**
2. Click **"Sign up here"** link
3. Fill in:
   - First Name: `Jane`
   - Last Name: `Smith`
   - Email: `jane@example.com`
   - Password: `TestPassword123!`
   - Confirm Password: `TestPassword123!`
4. Click **"Create Account"**

### Test Email Functionality
1. Click **Compose** button
2. Fill in:
   - To: `john@example.com`
   - Subject: `Hello John`
   - Body: `This is a test email`
3. Click **"Send Email"**
4. Check **Sent** folder - email appears there
5. Sign out and login as john@example.com
6. Check **Inbox** - see Jane's email!

### Test Chat Functionality
1. While logged as Jane, click **Chat** tab
2. In conversation list, look for John (if he sent a message, he'll appear)
3. Click on John's name to open chat
4. Type a message: `Hi John! How are you?`
5. Click **Send**
6. Sign out and login as John
7. Go to **Chat** tab
8. Click Jane's name
9. See the message in real-time
10. Reply: `Hi Jane! All good!`

---

## 🎨 Dashboard Overview

Once logged in, you'll see:

| Area | What It Does |
|------|-------------|
| **Compose** (blue button) | Opens modal to write new email |
| **Sidebar** | Navigate between Inbox, Drafts, Sent, Chat |
| **Inbox** | All emails received from others |
| **Drafts** | Emails you've started but not sent |
| **Sent** | All emails you've sent |
| **Chat** | Real-time messaging with other users |
| **User Profile** (top-right) | Shows your name and logout option |

---

## 📱 Key Features to Try

### ✉️ Email Management
- [ ] Send email to another user
- [ ] Save email as draft
- [ ] Check inbox
- [ ] Mark email as read
- [ ] Star an email
- [ ] Delete an email

### 💬 Real-time Chat
- [ ] Send a chat message
- [ ] View conversation history
- [ ] See real-time delivery
- [ ] Delete a message

### 👤 User Profile
- [ ] View your profile (click your name)
- [ ] Update profile info
- [ ] View other users' profiles

---

## 🔧 Common Commands

### Stop the Application
```bash
# Press Ctrl+C in the terminal
```

### Restart the Application
```bash
mvn spring-boot:run
```

### Build Without Running
```bash
mvn clean package
```

### Run Built JAR
```bash
java -jar target/krrish-mail-1.0.0.jar
```

### Check Application Logs
```bash
# Logs appear in the terminal where mvn spring-boot:run is running
# Look for [main] or errors after timestamps
```

### Access Database
```bash
# MySQL
mysql -u root -p root
USE krrishmail;
SHOW TABLES;

# MongoDB
mongosh
use krrishmail_chat
db.chat_messages.find()
```

---

## 🐛 Quick Troubleshooting

### Problem: "Bind exception - Port 8080 already in use"
```bash
# Find process using port 8080
lsof -i :8080

# Kill the process (use the PID from above)
kill -9 <PID>

# Or change port in application.yml
# server.port: 8081
```

### Problem: "MySQL connection refused"
```bash
# Start MySQL
brew services start mysql

# Verify it's running
brew services list | grep mysql
```

### Problem: "MongoDB connection refused"
```bash
# Start MongoDB
brew services start mongodb-community

# Verify it's running
brew services list | grep mongodb
```

### Problem: "Build fails - Cannot find Java"
```bash
# Verify Java 25 is installed
java -version

# If not, check JAVA_HOME
echo $JAVA_HOME

# Set JAVA_HOME in ~/.zshrc
export JAVA_HOME=/Library/Java/JavaVirtualMachines/openjdk-25.jdk/Contents/Home
source ~/.zshrc
```

### Problem: "No classes were found"
```bash
# Clean and rebuild
mvn clean install -U

# If still failing:
rm -rf ~/.m2/repository
mvn clean install
```

---

## 📚 Need More Help?

| Question | Find Answer In |
|----------|----------------|
| How do I install everything? | SETUP.md |
| What are all the API endpoints? | API_DOCUMENTATION.md |
| Project structure and details? | PROJECT_SUMMARY.md |
| All available files and features? | INDEX.md |
| Complete delivery summary? | DELIVERY_SUMMARY.md |
| Full README with features? | README.md |

---

## 🎓 What You Have

✅ **Complete Spring Boot Application**  
✅ **Email Management System** (like Gmail)  
✅ **Real-time Chat** with WebSocket  
✅ **User Authentication** with JWT  
✅ **MySQL & MongoDB** Databases  
✅ **Beautiful Dashboard** with Bootstrap 5  
✅ **20+ REST API Endpoints**  
✅ **Production-Ready Code**  
✅ **Docker Support**  
✅ **Comprehensive Documentation**  

---

## 🚀 Next Steps

After you've verified everything works:

1. **Read the documentation** (optional but recommended)
   - Start with README.md
   - Then SETUP.md
   - Then API_DOCUMENTATION.md

2. **Explore the code**
   - Look at service classes to understand business logic
   - Check controllers to understand API routes
   - Review entities to understand database structure

3. **Customize for your needs**
   - Change color scheme in HTML templates
   - Add new features (follow existing patterns)
   - Deploy to production (see SETUP.md)

4. **Deploy to production**
   - Update application-prod.yml
   - Build JAR: `mvn clean package`
   - Deploy to server
   - Set environment variables

---

## ⏱️ Time Breakdown

| Task | Time |
|------|------|
| Prerequisites check | 2 min |
| Navigate to project | 30 sec |
| Create database | 1 min |
| Build application | 2-3 min |
| Run application | 30 sec |
| Test features | 1-2 min |
| **Total** | **~7-9 minutes** |

---

## 📞 Quick Reference

```bash
# Start everything
cd /Users/aghilkrishna/IdeaProjects/KrrishMail
brew services start mysql
brew services start mongodb-community
mvn clean install
mvn spring-boot:run

# Access
# Browser: http://localhost:8080

# Stop
# Ctrl+C
```

---

## 🎉 You're All Set!

Your KrrishMail application is ready to use!

**Visit**: http://localhost:8080

**Sign up** and start using the application immediately!

---

**Happy emailing! 📧** 

Need help? Check the comprehensive documentation files included in your project.

---

*Version: 1.0.0*  
*Created: March 5, 2026*

