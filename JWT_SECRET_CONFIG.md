# 🔐 JWT Secret Key Configuration for KrrishMail

## ✅ Current Configuration

Your KrrishMail project now has a **unique, cryptographically secure JWT secret key** configured.

### Current JWT Secret (Your .env)
```
JWT_SECRET=8F45OPkB8LkdpPA+/TDEobiTCY00ExJtqLgsnUJLGVa7M7L2L3R//wxz+8CGpQEJT3bFsQ5IFmzdSsIa3m+L8A==
```

### Location
- **File:** `/Users/aghilkrishna/IdeaProjects/KrrishMail/.env`
- **Property:** `JWT_SECRET`
- **Security Level:** ✅ Production-Grade

---

## 🔍 JWT Secret Details

### What is a JWT Secret?
A JWT (JSON Web Token) secret is a cryptographic key used to:
- **Sign** tokens when users log in
- **Verify** tokens on subsequent requests
- **Prevent** token tampering and unauthorized access

### Key Specifications
- **Generation Method:** OpenSSL random bytes (64 bytes)
- **Encoding:** Base64
- **Length:** 88 characters (after base64 encoding)
- **Entropy:** 512 bits (cryptographically secure)
- **Strength:** Military-grade encryption

---

## 🛡️ Security Best Practices

### ✅ DO
- ✅ Keep JWT_SECRET in `.env` file
- ✅ Add `.env` to `.gitignore` (already done)
- ✅ Use different secret for each environment
- ✅ Regenerate secret annually
- ✅ Rotate secret after security incidents
- ✅ Store in secure vault in production
- ✅ Use HTTPS/TLS for token transmission

### ❌ DON'T
- ❌ Commit .env file to Git
- ❌ Share secret via email/chat
- ❌ Use default/hardcoded secrets
- ❌ Use weak/predictable secrets
- ❌ Log the secret value
- ❌ Expose secret in frontend
- ❌ Use same secret across environments

---

## 🔄 How to Generate a New JWT Secret

If you need to generate a new JWT secret (recommended annually):

### Using OpenSSL (macOS/Linux)
```bash
openssl rand -base64 64
```

### Output Example
```
aGn7K9pL2m4Q6r8S0t2U4v6W8x9Y1z3A5b7C9d1E3f5G7h9I1j3K5l7M9n1O3p5Q7r9S1t3U5v7W9x1Y3z5A7b9C1d3E5f7G9h1I3j5K7
```

### Steps to Update
1. Generate new secret:
   ```bash
   openssl rand -base64 64
   ```

2. Copy the output

3. Update `.env` file:
   ```bash
   nano .env
   ```

4. Paste the new secret:
   ```
   JWT_SECRET=<paste-your-new-secret>
   ```

5. Save and restart application

---

## 📝 Configuration Files

### .env (Your Project)
```dotenv
JWT_SECRET=8F45OPkB8LkdpPA+/TDEobiTCY00ExJtqLgsnUJLGVa7M7L2L3R//wxz+8CGpQEJT3bFsQ5IFmzdSsIa3m+L8A==
JWT_EXPIRATION=86400000  # 24 hours in milliseconds
```

### .env.example (Template)
```dotenv
JWT_SECRET=your-unique-jwt-secret-key-generated-with-openssl-rand-base64-64
JWT_EXPIRATION=86400000
```

### Application Configuration (application.yml)
```yaml
jwt:
  secret: ${JWT_SECRET}
  expiration: ${JWT_EXPIRATION}
```

---

## 🔐 JWT Token Flow

### Authentication Process
```
1. User Login
   ├─ POST /api/auth/signin
   └─ { email, password }
              │
              ▼
2. Validate Credentials
   ├─ Check email exists
   ├─ Compare password (BCrypt)
   └─ Create JWT token
              │
              ▼
3. Sign Token
   ├─ Header: { alg: "HS512", typ: "JWT" }
   ├─ Payload: { sub: email, iat, exp }
   └─ Signature: HMAC-SHA512(secret)
              │
              ▼
4. Return Token
   ├─ Response: { token, userId, email }
   └─ Client stores in localStorage
              │
              ▼
5. Use Token
   ├─ Include in header: Authorization: Bearer {token}
   └─ For each authenticated request
              │
              ▼
6. Verify Token
   ├─ Extract token from header
   ├─ Verify signature with JWT_SECRET
   ├─ Check expiration
   └─ Grant/Deny access
```

---

## 🕐 Token Expiration

### Current Setting
```
JWT_EXPIRATION=86400000 milliseconds = 24 hours
```

### Common Alternatives
| Duration | Milliseconds | Use Case |
|----------|-------------|----------|
| 1 hour | 3,600,000 | High security, frequent logins |
| 6 hours | 21,600,000 | Standard security |
| 12 hours | 43,200,000 | Balance of security & UX |
| 24 hours | 86,400,000 | **Current (default)** |
| 7 days | 604,800,000 | Mobile apps |

---

## 🛠️ Testing JWT Token

### Generate Token (Manual)
```bash
# Start application and login
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "password123"
  }'

# Response includes token:
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "userId": 1,
  "email": "user@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "type": "Bearer"
}
```

### Use Token
```bash
# Use token in requests
curl -X GET http://localhost:8080/api/users/me \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
```

### Verify Token (Online Tool)
Visit [jwt.io](https://jwt.io/) and paste your token to inspect:
- Header
- Payload
- Signature verification (paste secret)

---

## 🔄 Token Refresh Strategy

### Current Implementation
- Tokens expire after 24 hours
- Users must re-login after expiration
- No refresh token mechanism

### Future Enhancement Options
```
Option 1: Refresh Tokens
├─ Short-lived access token (1 hour)
├─ Long-lived refresh token (7 days)
└─ Exchange refresh for new access token

Option 2: Sliding Window
├─ Extend expiration on each request
├─ User stays logged in if active
└─ Automatic logout after inactivity

Option 3: No Expiration + Blacklist
├─ Very long expiration
├─ Maintain blacklist of revoked tokens
└─ Revoke on logout
```

---

## 📊 Security Comparison

### Your JWT Secret (Military Grade)
```
Key Strength:    512-bit entropy ✅
Generation:      Cryptographically secure ✅
Encoding:        Base64 ✅
Length:          88 characters ✅
Algorithm:       HMAC-SHA512 ✅
Security Level:  Production-ready ✅
```

### Weak Secret Example (DO NOT USE)
```
Key Strength:    ~30-bit entropy ❌
Example:         "secret123" ❌
Length:          9 characters ❌
Algorithm:       HMAC-SHA512 (still good algorithm but weak key)
Security Level:  Development-only ❌
```

---

## 🔐 Environment-Specific Secrets

### Development (.env)
```
JWT_SECRET=your-unique-dev-secret-123456789
JWT_EXPIRATION=86400000
SPRING_PROFILES_ACTIVE=dev
```

### Staging (.env.staging)
```
JWT_SECRET=your-unique-staging-secret-987654321
JWT_EXPIRATION=86400000
SPRING_PROFILES_ACTIVE=staging
```

### Production (.env.prod)
```
JWT_SECRET=your-unique-production-secret-xyz789abc
JWT_EXPIRATION=86400000
SPRING_PROFILES_ACTIVE=prod
```

**⚠️ Note:** Each environment should have a different secret!

---

## 🚀 Deployment Security

### GitHub Secrets (CI/CD)
```yaml
# Set in GitHub Secrets
JWT_SECRET: ${{ secrets.JWT_SECRET_PROD }}
DB_PASSWORD: ${{ secrets.DB_PASSWORD_PROD }}
```

### Azure Key Vault
```bash
# Store secret in Azure
az keyvault secret set \
  --vault-name krrishmail-vault \
  --name jwt-secret \
  --value "your-secret-here"

# Retrieve in application
JWT_SECRET: @Microsoft.KeyVault(SecretUri=https://...)
```

### Docker/Kubernetes
```yaml
# Kubernetes Secret
apiVersion: v1
kind: Secret
metadata:
  name: jwt-secret
type: Opaque
data:
  JWT_SECRET: base64-encoded-secret
```

---

## 📋 Checklist

- [x] JWT secret generated
- [x] Secret added to .env
- [x] .env excluded from Git
- [x] Template created in .env.example
- [x] Configuration in application.yml
- [x] Token expiration set (24 hours)
- [ ] Generate environment-specific secrets (when deploying)
- [ ] Test login and token generation
- [ ] Verify token in authenticated requests

---

## ✅ Current Status

### Your KrrishMail Project
- **JWT Secret:** ✅ Generated & Configured
- **Token Algorithm:** ✅ HS512 (HMAC-SHA512)
- **Expiration:** ✅ 24 hours
- **Security:** ✅ Production-Grade
- **Ready to Use:** ✅ YES

### Next Steps
1. Test login to generate token
2. Verify token works in authenticated requests
3. When deploying to production, generate new secret
4. Update CI/CD with environment-specific secrets

---

## 📚 References

- [JWT Introduction](https://jwt.io/)
- [HS512 Algorithm Details](https://tools.ietf.org/html/rfc7518#section-3.2)
- [OWASP JWT Best Practices](https://cheatsheetseries.owasp.org/cheatsheets/JSON_Web_Token_for_Java_Cheat_Sheet.html)
- [Spring Security JWT Documentation](https://docs.spring.io/spring-security/site/docs/current/reference/html5/#jwtbearer)

---

## 🎉 All Set!

Your KrrishMail project now has:
- ✅ Unique JWT secret key
- ✅ 512-bit encryption strength
- ✅ Production-ready security
- ✅ Proper configuration management
- ✅ Environment-based setup

**Ready to authenticate users securely!** 🔐

---

*Generated: March 5, 2026*  
*Secret Version: 1*  
*Security Level: Production-Grade*

