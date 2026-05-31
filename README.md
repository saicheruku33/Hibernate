# Hibernate CRUD Application

A simple Java-based CRUD application developed using Hibernate ORM and MySQL to understand Object Relational Mapping (ORM) concepts and database operations.

---

## 🚀 Technologies Used

- Java
- Hibernate ORM
- MySQL
- Maven
- JPA Annotations

---

## 📌 Features

- Create Student Record
- Read Student Record
- Update Student Record
- Delete Student Record
- Hibernate Configuration using XML
- Annotation-based Entity Mapping

---

## 📂 Project Structure

```text
HibernateDemo/
│
├── src/main/java/com/sai/HibernateDemo
│   ├── App.java
│   └── Student.java
│
├── src/main/resources
│   └── hibernate.cfg.xml
│
├── pom.xml
└── README.md
```

---

## 🛠 Entity Class

```java
@Entity
@Table(name = "student")
public class Student {

    @Id
    @Column
    private int id;

    @Column
    private String name;

    @Column
    private String tech;

}
```

---

## ⚙️ Hibernate Concepts Used

- `Configuration`
- `SessionFactory`
- `Session`
- `Transaction`
- Entity Mapping
- CRUD Operations

---

## ▶️ How to Run

### 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPO_LINK
```

### 2. Configure Database

Update your `hibernate.cfg.xml` file with:
- MySQL username
- Password
- Database name

### 3. Run the Application

Run:

```bash
App.java
```

---

## 📖 Learning Outcomes

Through this project, I learned:

- Basics of Hibernate ORM
- Mapping Java objects to database tables
- Managing database transactions
- Performing CRUD operations using Hibernate
- Using Maven for dependency management

---

## 📸 Sample Operations

### Create
```java
session.persist(student);
```

### Read
```java
session.find(Student.class, 1);
```

### Update
```java
session.merge(student);
```

### Delete
```java
session.remove(student);
```

---

## 📚 Future Improvements

- Add Spring Boot Integration
- Develop REST APIs
- Add Validation
- Implement Layered Architecture
- Connect Frontend

---

## 👨‍💻 Author

Sai Cheruku
