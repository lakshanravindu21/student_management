## 🧾 **README.md (for Non-Docker version)**

````markdown
# 🎓 Student Management System (Spring Boot + MySQL)

A RESTful **Student Management System** built using **Spring Boot**, **Spring Data JPA**, and **MySQL**.  
This application provides APIs to manage student records with full CRUD functionality, pagination, and sorting support.

---

## 🚀 Features

- Create, Read, Update, and Delete (CRUD) student records  
- Pagination and sorting support  
- Search students by ID  
- MySQL database integration  
- Tested using **Postman**  
- Well-structured layered architecture (Controller, Service, Repository)

---

## 🏗️ Tech Stack

- **Backend:** Spring Boot 3.x (Java 17)
- **Database:** MySQL 8
- **ORM:** Spring Data JPA / Hibernate
- **Build Tool:** Maven
- **API Testing:** Postman
- **IDE:** IntelliJ IDEA / VS Code / Eclipse

---

## ⚙️ Prerequisites

Before running this project, make sure you have installed:

- **Java 17+**
- **Maven 3.8+**
- **MySQL 8+**
- **Postman** (optional, for testing)

---

## 🗃️ Database Setup

1. Open MySQL and create the database:
   ```sql
   CREATE DATABASE studentdb;
````

2. Update the database configuration in `src/main/resources/application.properties` if needed:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/studentdb?useSSL=false&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
   ```

---

## 🧩 Project Setup

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/lakshanravindu21/student_management.git
cd student_management
```

### 2️⃣ Build the Project

```bash
mvn clean install
```

### 3️⃣ Run the Application

```bash
mvn spring-boot:run
```

### 4️⃣ Access the Application

* API runs at: [http://localhost:8080](http://localhost:8080)
* Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 🔗 API Endpoints

| Method     | Endpoint                               | Description                                                    |
| ---------- | -------------------------------------- | -------------------------------------------------------------- |
| **GET**    | `/api/students`                        | Get all students (supports pagination & sorting)               |
| **GET**    | `/api/students/{id}`                   | Get student by ID                                              |
| **POST**   | `/api/students`                        | Add a new student (validates email, name, course, age > 18)    |
| **PUT**    | `/api/students/{id}`                   | Update student by ID (validates email, name, course, age > 18) |
| **DELETE** | `/api/students/{id}`                   | Delete student by ID                                           |
| **GET**    | `/api/students/search?name={name}`     | Search students by name                                        |
| **GET**    | `/api/students/search?course={course}` | Search students by course                                      |


## 🧪 Postman Testing Steps

1. Open **Postman**
2. Use the above endpoints
3. Set header `Content-Type: application/json`
4. Example request body for **POST /api/students**:

   ```json
   {
     "name": "Ravindu Lakshan",
     "email": "ravindu@example.com",
     "age": 22,
     "department": "Computer Science"
   }
   ```

---

## 🧰 Project Structure

```
student-management/
 ├── src/
 │   ├── main/
 │   │   ├── java/com/university/studentapi/
 │   │   │   ├── controller/StudentController.java
 │   │   │   ├── service/StudentService.java
 │   │   │   ├── model/Student.java
 │   │   │   └── repository/StudentRepository.java
 │   │   └── resources/
 │   │       └── application.properties
 │   └── test/
 ├── pom.xml
 ├── studentdb.sql
 └── README.md
```

---

## 🧱 Build Jar (Optional)

You can also package the app into a jar file:

```bash
mvn clean package -DskipTests
```

Run the jar:

```bash
java -jar target/student-management-1.0.0.jar
```

---

## 🗃️ SQL File

If you want to import the sample database, you can use the provided `studentdb.sql` file:

```bash
mysql -u root -p studentdb < studentdb.sql
```

---

## 💬 Author

👤 **Lakshan Ravindu**
📧 [rlgalathura@gmail.com](mail to:rlgalathura@gmail.com)
🌐 [GitHub Profile](https://github.com/lakshanravindu21)

---

## 🏁 License

This project is licensed under the MIT License.

```

---

Would you like me to now generate the **second version of the README.md** — for the **Dockerized setup** (with Docker Compose, containers, etc.) next?  
That one will include commands like `docker-compose up --build`, container setup, and how to view logs.
```
