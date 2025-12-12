# Student Registration System

A Spring Boot web application for managing Students, Courses, and Classes.  
This project includes CRUD operations, a simple HTML-based UI, and Oracle DB integration.

---

## 🚀 Features

### 👩‍🎓 Student Management
- Add new students  
- View all students  
- Manage student records  

### 📘 Course Management
- Add courses  
- View available courses  

### 🏫 Class Management
- Create and manage class sections  
- Assign students and courses  

### 🗄 Database Integration
- Uses **Oracle Database (ojdbc8)**  
- Database operations handled with `DbUtil.java`

---

## 🛠 Technology Stack

| Layer | Technology |
|-------|------------|
| Backend | Java 17+, Spring Boot |
| Database | Oracle |
| Build Tool | Maven |
| Templates | HTML |
| Driver | ojdbc8.jar |

---

## 📂 Project Structure

2. Install dependencies & build
./mvnw clean install

3. Run the application
./mvnw spring-boot:run

4.Open in browser
http://localhost:8080

⚙️ Database Configuration

Edit:

src/main/resources/application.properties


Example Oracle DB configuration:

spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

🧪 Running Tests
./mvnw test

📡 REST Endpoints (Example)
Endpoint	Description
/students	List all students
/addStudent	Add new student
/courses	List courses
/classes	Manage classes
🧾 Git Commands (Quick Reference)
# Navigate to folder
cd ~/Documents/studentregistrationsystem

# Initialize repo
git init
git add .
git commit -m "Initial commit"

# Connect to GitHub
git remote add origin https://github.com/SindhuVarmaa/studentregistrationsystem.git
git branch -M main
git push -u origin main

# Build & run
./mvnw clean install
./mvnw spring-boot:run

