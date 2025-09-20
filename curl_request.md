
Base URL: `http://localhost:8080`

## 🔐 Authentication APIs

### 1. Register User (Student)
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_student",
    "password": "password123",
    "roles": ["STUDENT"]
  }'
```

### 2. Register User (Teacher)
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "jane_teacher",
    "password": "password123",
    "roles": ["TEACHER"]
  }'
```

### 3. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_student",
    "password": "password123"
  }'
```

**Response:** `{"token":"eyJhbGciOiJIUzI1NiJ9..."}`

---

## 👨‍🎓 Student Management APIs

**Note:** Replace `YOUR_JWT_TOKEN` with the token received from login

### 1. Create Student
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@school.com",
    "grade": "10th"
  }'
```

### 2. Get All Students (Cached)
```bash
curl -X GET http://localhost:8080/api/students \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 3. Get Student by ID (Cached)
```bash
curl -X GET http://localhost:8080/api/students/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 4. Update Student
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "firstName": "John",
    "lastName": "Smith",
    "email": "john.smith@school.com",
    "grade": "11th"
  }'
```

### 5. Delete Student
```bash
curl -X DELETE http://localhost:8080/api/students/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

---

## 👨‍🏫 Teacher Management APIs

### 1. Create Teacher
```bash
curl -X POST http://localhost:8080/api/teachers \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "name": "Jane Smith",
    "subject": "Mathematics"
  }'
```

### 2. Get All Teachers (Cached)
```bash
curl -X GET http://localhost:8080/api/teachers \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 3. Get Teacher by ID (Cached)
```bash
curl -X GET http://localhost:8080/api/teachers/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 4. Update Teacher
```bash
curl -X PUT http://localhost:8080/api/teachers/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "name": "Jane Johnson",
    "subject": "Advanced Mathematics"
  }'
```

### 5. Delete Teacher
```bash
curl -X DELETE http://localhost:8080/api/teachers/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

---

## 🔄 Complete Workflow Example

### Step 1: Register and Login
```bash
# Register a student user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username": "student1", "password": "pass123", "roles": ["STUDENT"]}'

# Login to get token
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "student1", "password": "pass123"}' | jq -r '.token')

echo "Token: $TOKEN"
```

### Step 2: Create and Manage Students
```bash
# Create student
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"firstName": "Alice", "lastName": "Johnson", "email": "alice@school.com", "grade": "9th"}'

# Get all students
curl -X GET http://localhost:8080/api/students \
  -H "Authorization: Bearer $TOKEN"
```

### Step 3: Create and Manage Teachers
```bash
# Create teacher
curl -X POST http://localhost:8080/api/teachers \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"name": "Dr. Smith", "subject": "Physics"}'

# Get all teachers
curl -X GET http://localhost:8080/api/teachers \
  -H "Authorization: Bearer $TOKEN"
```

---

## 🗄️ Database Console (Development)

### H2 Console Access (Dev Mode)
```bash
# Access H2 Console
open http://localhost:8080/h2-console

# Connection Details:
# JDBC URL: jdbc:h2:mem:school_management
# Username: sa
# Password: (leave empty)
```

---

## 📊 Response Examples

### Successful Login Response
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJzdHVkZW50MSIsInJvbGVzIjpbIlNUVURFTlQiXSwiaWF0IjoxNjk5MzY0ODAwLCJleHAiOjE2OTkzNjg0MDB9.signature"
}
```

### Student Response
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@school.com",
  "grade": "10th",
  "userAccount": null
}
```

### Teacher Response
```json
{
  "id": 1,
  "name": "Jane Smith",
  "subject": "Mathematics"
}
```

---

## ⚠️ Error Responses

### 401 Unauthorized
```json
{
  "error": "Unauthorized",
  "message": "Invalid credentials"
}
```

### 404 Not Found
```json
{
  "error": "Not Found",
  "message": "Student not found with id 999"
}
```