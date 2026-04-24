# 📁 File Management System (Fullstack)

Backend API Management System untuk mengelola data karyawan (upload file gambar,create,update, delete, dan get).  
Dibangun menggunakan **Spring Boot** sebagai backend dan **MySQL** sebagai database.

---

## 🚀 Tech Stack

- Spring Boot
- Spring Data JPA
- MySQL

---

## 📂 Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/managementsystem/backend/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── entity/
│   │   │       ├── dto/
│   │   │       ├── config/
│   │   │       ├── exception/
│   │   │       └── ProjectApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       ├── application.yml
│   │       └── application.properties
│
├── target/
├── upload/
├── pom.xml
└── README.md
```

---

## ⚙️ Installation & Setup

### 1. Clone Repository

```
git clone https://github.com/fathirizkyy/management-system.git
cd management-system
```

---

#### Konfigurasi Database

Edit file `application.properties`:

```
spring.application.name=backend
spring.datasource.url=jdbc:mysql://localhost:3306/employee-directory
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

#### Run

Springboot berjalan di:

```
http://localhost:8080
```

---

## 🔗 API Endpoints

| Method | Endpoint                       | Description    |
| ------ | ------------------------------ | -------------- |
| GET    | `/api/employees?page=0&size=5` | Get all files  |
| GET    | `/api/employees/{id}`          | Get file by ID |
| POST   | `/api/files/upload`            | Upload file    |
| PUT    | `/api/employees/{id}`          | update file    |
| DELETE | `/api/employees/{id}`          | Delete file    |

---

## ✨ Features

- Upload file
- Create
- Update
- Delete file
- Get all
- Get by id
- Pagination

---

## 🧠 Future Improvements

- JWT Authentication
- Role-based access control
- Cloud storage (AWS S3)
- Unit testing

---

## 👤 Author

Nanda Fathi Rizky  
Backend / Fullstack Developer
