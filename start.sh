#!/bin/bash

# KrrishMail Startup Script with PostgreSQL
# This script loads environment variables and starts the application

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo -e "${GREEN}╔════════════════════════════════════════════════════════════╗${NC}"
echo -e "${GREEN}║   KrrishMail - PostgreSQL Application Startup            ║${NC}"
echo -e "${GREEN}╚════════════════════════════════════════════════════════════╝${NC}"
echo ""

# Check if .env file exists
if [ ! -f .env ]; then
    echo -e "${YELLOW}⚠ .env file not found!${NC}"
    echo "Creating .env from .env.example..."

    if [ -f .env.example ]; then
        cp .env.example .env
        echo -e "${GREEN}✓ .env file created from .env.example${NC}"
        echo ""
        echo -e "${YELLOW}Please update .env with your PostgreSQL credentials and re-run this script.${NC}"
        exit 1
    else
        echo -e "${RED}✗ .env.example not found!${NC}"
        exit 1
    fi
fi

# Load environment variables
echo "Loading environment variables from .env..."
export $(cat .env | grep -v '^#' | xargs)
echo -e "${GREEN}✓ Environment variables loaded${NC}"
echo ""

# Display configuration (mask password)
echo "Configuration:"
echo "  Database Host:     $DB_HOST"
echo "  Database Port:     $DB_PORT"
echo "  Database Name:     $DB_NAME"
echo "  Database User:     $DB_USERNAME"
echo "  Database Password: $(printf '%s' "$DB_PASSWORD" | sed 's/./*/g')"
echo "  SSL Mode:          $DB_SSLMODE"
echo "  Active Profile:    ${SPRING_PROFILES_ACTIVE:-dev}"
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo -e "${RED}✗ Maven is not installed${NC}"
    exit 1
fi

echo -e "${GREEN}✓ Maven is installed${NC}"
echo ""

# Check if running for the first time
if [ ! -d target ]; then
    echo "Building project for the first time..."
    mvn clean install
    echo -e "${GREEN}✓ Project built successfully${NC}"
    echo ""
fi

# Start the application
echo "Starting KrrishMail application..."
echo "Profile: ${SPRING_PROFILES_ACTIVE:-dev}"
echo ""

mvn spring-boot:run \
  -Dspring-boot.run.arguments="--spring.profiles.active=${SPRING_PROFILES_ACTIVE:-dev}" \
  -Dspring-boot.run.environment.DB_HOST="$DB_HOST" \
  -Dspring-boot.run.environment.DB_PORT="$DB_PORT" \
  -Dspring-boot.run.environment.DB_NAME="$DB_NAME" \
  -Dspring-boot.run.environment.DB_USERNAME="$DB_USERNAME" \
  -Dspring-boot.run.environment.DB_PASSWORD="$DB_PASSWORD" \
  -Dspring-boot.run.environment.DB_SSLMODE="$DB_SSLMODE" \
  -Dspring-boot.run.environment.DB_CHANNEL_BINDING="$DB_CHANNEL_BINDING" \
  -Dspring-boot.run.environment.JWT_SECRET="$JWT_SECRET" \
  -Dspring-boot.run.environment.JWT_EXPIRATION="$JWT_EXPIRATION"

