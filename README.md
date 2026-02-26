# 📖 Library Management

A comprehensive Spring Boot application for managing library operations including book management, student tracking, and book issue/return system.
## 🚀 Features

✅ Book Management (Add, View, Search, Delete) 
✅ Student Management  
✅ Book Issue & Return System  
✅ Automatic Fine Calculation  
✅ Admin Dashboard with Statistics  
✅ Authentication & Authorization (Spring Security)  
✅ Password Encryption (BCrypt)  
✅ Responsive UI Design  

## 🛠️ Tech Stack

| Layer        | Technology |
|-------------|------------|
| Backend      | Spring Boot |
| Security     | Spring Security (Session-based) |
| ORM          | Spring Data JPA / Hibernate |
| Database     | MySQL |
| Frontend     | HTML, CSS, JavaScript |
| Template     | Thymeleaf |
| Build Tool   | Maven |


## 📋 Requirements

- Java 17+
- MySQL 8+
- Maven 3.6+

## ⚙️ Installation & Setup

### 1️⃣ Clone Repository
Create Database
```bash
git clone <repository-url>
cd library-management
```
### 2️⃣ Create Database
```sql
CREATE DATABASE library_db;


```

### 3️⃣ Configure `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

### 4️⃣ Run Application

```bash
mvn clean install
mvn spring-boot:run
```

---

### 5️⃣ Access Application

```
URL: http://localhost:8080
```

### 🔐 Default Login

| Username | Password |
|----------|----------|
| admin    | admin123 |

---

## 📁 Project Structure

```
library-management/
│
├── src/main/java/com/library/library-management/
│   ├── config/          # Security configuration
│   ├── controller/      # Controllers
│   ├── entity/          # JPA entities
│   ├── repository/      # Repositories
│   └── service/         # Business logic
│
├── src/main/resources/
│   ├── static/
│   │   ├── css/
│   │   └── js/
│   └── templates/       # Thymeleaf templates
│
├── pom.xml
└── README.md
```

---

## 📊 Database Schema

### 📚 books
| Column      | Type    | Description |
|------------|--------|------------|
| id          | Long    | Primary Key |
| title       | String  | Book title |
| author      | String  | Book author |
| category    | String  | Category |
| is_issued   | Boolean | Issue status |

---

### 👨‍🎓 students
| Column | Type | Description |
|--------|------|------------|
| id     | Long | Primary Key |
| name   | String | Student name |
| email  | String | Email address |
| phone  | String | Contact number |

---

### 📖 issue_records
| Column      | Type | Description |
|------------|------|------------|
| id          | Long | Primary Key |
| book_id     | Long | FK → books |
| student_id  | Long | FK → students |
| issue_date  | LocalDateTime | Issue date |
| return_date | LocalDateTime | Return date |
| status      | Integer | 0 = Issued, 1 = Returned |

---

## 📱 Application Pages

| Page | URL |
|------|-----|
| Login | `/login` |
| Dashboard | `/` |
| Books | `/books` |
| Add Book | `/books/add` |
| Students | `/students` |
| Add Student | `/students/add` |
| Issue Book | `/issue` |
| Return Book | `/return` |

---

## 📝 How to Use

### ➕ Add Book
1. Go to **Books → Add Book**
2. Enter details
3. Click **Save**

### 👨‍🎓 Register Student
1. Go to **Students → Add Student**
2. Enter details
3. Click **Save**

### 📤 Issue Book
1. Open **Issue Book**
2. Select Book
3. Select Student
4. Click **Issue**

### 📥 Return Book
1. Open **Return Book**
2. Select issued book
3. Click **Return**
4. Fine will be calculated automatically (if overdue)

---

## 🧪 Quick Start Commands

```bash
# Build
mvn clean install

# Run
mvn spring-boot:run
```

---

## 🛑 Common Issues

| Issue | Solution |
|-------|----------|
| MySQL connection error | Check MySQL service is running |
| Port 8080 already in use | Change `server.port` |
| No books visible | Add books from `/books/add` |
| Database not created | Run `CREATE DATABASE library_db;` |

---
Screenshoot
<img width="1365" height="613" alt="1" src="https://github.com/user-attachments/assets/8ae4de66-2839-40d7-83c6-161a00c6125b" />
<img width="1361" height="607" alt="2" src="https://github.com/user-attachments/assets/7500f01c-8420-4249-9a6a-e6010b4aed5e" />
<img width="1354" height="616" alt="3" src="https://github.com/user-attachments/assets/8a145082-4b23-418a-b897-4e391e2421d1" />
<img width="1357" height="604" alt="4" src="https://github.com/user-attachments/assets/027683a5-f60a-4358-8fc7-a28b56e4ffe4" />
<img width="1347" height="616" alt="5" src="https://github.com/user-attachments/assets/b994e0fd-ebb7-4bdf-a434-28fcba9ba6e2" />
<img width="1356" height="611" alt="6" src="https://github.com/user-attachments/assets/c5e3e6ee-f89a-440b-8f46-e49e960fc875" />
<img width="1342" height="609" alt="7" src="https://github.com/user-attachments/assets/6bb64503-d108-4a4e-bb34-008b09963a38" />
<img width="1349" height="596" alt="8" src="https://github.com/user-attachments/assets/8a386ba6-b856-4c47-9605-5cc59d843391" />
<img width="1355" height="611" alt="9" src="https://github.com/user-attachments/assets/dcd8de9b-8f98-4075-828b-2c15e0ac4334" />

---

⭐ If you found this project helpful, please give it a star!
