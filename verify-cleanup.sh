#!/bin/bash

# CLEANUP VERIFICATION SCRIPT
# This script verifies that all MySQL and MongoDB references have been removed

set -e

echo "════════════════════════════════════════════════════════════"
echo "  KrrishMail - PostgreSQL-Only Cleanup Verification"
echo "════════════════════════════════════════════════════════════"
echo ""

ERRORS=0
WARNINGS=0
CHECKS=0

# Function to check for patterns
check_pattern() {
    local pattern=$1
    local exclude=$2
    local description=$3

    CHECKS=$((CHECKS + 1))

    if grep -r "$pattern" --include="*.java" --include="*.yml" --include="*.yaml" --include="*.xml" --include="*.sh" . 2>/dev/null | grep -v "$exclude" > /dev/null; then
        echo "❌ FAILED: Found $description"
        ERRORS=$((ERRORS + 1))
        grep -r "$pattern" --include="*.java" --include="*.yml" --include="*.yaml" --include="*.xml" --include="*.sh" . 2>/dev/null | grep -v "$exclude" | head -3
    else
        echo "✅ PASSED: No $description found"
    fi
}

echo "Running verification checks..."
echo ""

# Check for MongoDB references
echo "MongoDB Cleanup Verification:"
check_pattern "mongodb" "CLEANUP_SUMMARY\|POSTGRES_CONFIG\|POSTGRES_SETUP\|POSTGRES_MIGRATION" "MongoDB references"
check_pattern "MongoRepository" "CLEANUP_SUMMARY" "MongoRepository references"
check_pattern "@Document" "CLEANUP_SUMMARY" "@Document annotations"
check_pattern "mongo:" "docker-compose.yml" "MongoDB services"
echo ""

# Check for MySQL references
echo "MySQL Cleanup Verification:"
check_pattern "mysql" "CLEANUP_SUMMARY\|POSTGRES_CONFIG\|POSTGRES_SETUP\|README" "MySQL references"
check_pattern "mysql:" "README\|CLEANUP_SUMMARY" "MySQL configuration"
check_pattern "mysql:" "docker-compose.yml" "MySQL services"
echo ""

# Check for PostgreSQL setup
echo "PostgreSQL Configuration Verification:"
if grep -r "postgresql" --include="*.yml" --include="*.yaml" . 2>/dev/null | grep -q "datasource"; then
    echo "✅ PASSED: PostgreSQL datasource configured"
else
    echo "❌ FAILED: PostgreSQL datasource not found"
    ERRORS=$((ERRORS + 1))
fi

if grep -r "PostgreSQL94Dialect" --include="*.yml" . 2>/dev/null > /dev/null; then
    echo "✅ PASSED: PostgreSQL Hibernate dialect configured"
else
    echo "❌ FAILED: PostgreSQL dialect not configured"
    ERRORS=$((ERRORS + 1))
fi

echo ""

# Check for JPA configuration
echo "JPA/Hibernate Configuration:"
if grep -r "@Entity" --include="*.java" src/main/java 2>/dev/null | grep -q "ChatMessage"; then
    echo "✅ PASSED: ChatMessage is JPA Entity"
else
    echo "❌ FAILED: ChatMessage not properly configured as Entity"
    ERRORS=$((ERRORS + 1))
fi

if grep -r "JpaRepository" --include="*.java" src/main/java 2>/dev/null | grep -q "ChatMessageRepository"; then
    echo "✅ PASSED: ChatMessageRepository uses JpaRepository"
else
    echo "❌ FAILED: ChatMessageRepository not properly configured"
    ERRORS=$((ERRORS + 1))
fi

echo ""

# Summary
echo "════════════════════════════════════════════════════════════"
echo "Verification Summary:"
echo "════════════════════════════════════════════════════════════"
echo ""
echo "Total Checks: $CHECKS"
echo "Passed: $((CHECKS - ERRORS - WARNINGS))"
echo "Failed: $ERRORS"
echo "Warnings: $WARNINGS"
echo ""

if [ $ERRORS -eq 0 ]; then
    echo "✅ ALL CHECKS PASSED!"
    echo ""
    echo "Your KrrishMail application is successfully cleaned up"
    echo "and configured for PostgreSQL exclusive use."
    echo ""
    exit 0
else
    echo "❌ SOME CHECKS FAILED"
    echo ""
    echo "Please review the errors above and fix them."
    echo ""
    exit 1
fi

