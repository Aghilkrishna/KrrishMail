#!/usr/bin/env bash

# KrrishMail - Quick Setup Script
# This script automates the setup process for macOS

set -e  # Exit on error

echo "╔════════════════════════════════════════════════════════════╗"
echo "║         KrrishMail - Quick Setup Script                  ║"
echo "║         Gmail-like Email Application                      ║"
echo "║         Spring Boot 3.3.0 | Java 25 | Maven              ║"
echo "║         Database: PostgreSQL Only                         ║"
echo "╚════════════════════════════════════════════════════════════╝"
echo ""

# Colors for output
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print status
print_status() {
    echo -e "${GREEN}✓${NC} $1"
}

print_error() {
    echo -e "${RED}✗${NC} $1"
}

print_info() {
    echo -e "${YELLOW}ℹ${NC} $1"
}

echo ""
echo "Checking prerequisites..."
echo ""

# Check Java
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | head -n 1)
    print_status "Java is installed: $JAVA_VERSION"
else
    print_error "Java is not installed. Please install Java 25."
    exit 1
fi

# Check Maven
if command -v mvn &> /dev/null; then
    MVN_VERSION=$(mvn -version | head -n 1)
    print_status "Maven is installed: $MVN_VERSION"
else
    print_error "Maven is not installed. Installing Maven..."
    brew install maven
fi

# Check PostgreSQL
if command -v psql &> /dev/null; then
    print_status "PostgreSQL is installed"
else
    print_error "PostgreSQL is not installed. Installing PostgreSQL..."
    brew install postgresql
fi

# Check if PostgreSQL is running
if brew services list | grep -q "postgresql .*started"; then
    print_status "PostgreSQL is running"
else
    print_info "Starting PostgreSQL service..."
    brew services start postgresql
fi

echo ""
echo "Creating PostgreSQL database..."

# Create database
createdb krrishmail 2>/dev/null || print_info "Database 'krrishmail' already exists"

print_status "PostgreSQL database 'krrishmail' created/verified"

echo ""
echo "Building project..."
echo ""

# Build project
cd /Users/aghilkrishna/IdeaProjects/KrrishMail
mvn clean install -q

if [ $? -eq 0 ]; then
    print_status "Project built successfully"
else
    print_error "Build failed. Check logs above."
    exit 1
fi

echo ""
echo "╔════════════════════════════════════════════════════════════╗"
echo "║                 SETUP COMPLETE! 🎉                       ║"
echo "╚════════════════════════════════════════════════════════════╝"
echo ""
echo "Next steps:"
echo ""
echo "1. Create .env file:"
echo "   cp .env.example .env"
echo ""
echo "2. Update .env with your Neon.tech credentials (or local PostgreSQL)"
echo ""
echo "3. Start the application:"
echo "   ./start.sh"
echo ""
echo "4. Open your browser:"
echo "   http://localhost:8080"
echo ""
echo "5. Create your first account:"
echo "   - Email: user@example.com"
echo "   - Password: TestPass123!"
echo ""
echo "For more information, see:"
echo "  - README.md"
echo "  - POSTGRES_SETUP.md"
echo "  - POSTGRES_CONFIG.md"
echo ""
echo "Happy coding! 🚀"
echo ""


