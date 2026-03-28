# 🏦 Bank Management System (Java + JDBC)

## 📌 Overview

This is a simple **Bank Management System** developed using **Java and JDBC**, which allows users to perform basic banking operations like creating accounts, depositing, withdrawing, viewing, and deleting accounts.

---

## 🚀 Features

* Create a new bank account
* Deposit money
* Withdraw money (with balance check)
* View account details
* Delete account

---

## 🛠️ Tech Stack

* **Java**
* **JDBC (Java Database Connectivity)**
* **MySQL**

---

## ⚙️ Setup Instructions

### 1. Clone the repository

```bash
git clone https://github.com/your-username/bank-management-system.git
```

### 2. Setup MySQL Database

* Create a database:

```sql
CREATE DATABASE bank_db;
```

* Create table:

```sql
CREATE TABLE accounts (
    account_number INT AUTO_INCREMENT PRIMARY KEY,
    account_holder VARCHAR(100),
    balance DOUBLE
);
```

### 3. Update Database Credentials

In `DBConnectionTest.java`, update:

```java
String url = "jdbc:mysql://localhost:3306/bank_db";
String username = "root";
String password = "your_password";
```

---

## ▶️ How to Run

* Open project in IntelliJ
* Run `Main.java`
* Use menu options to perform operations

---

## 📸 Sample Operations

* Create Account
* Deposit Amount
* Withdraw Amount
* View Account Details

---

## 💡 Future Improvements

* Add transaction support for safe withdrawals
* Add user authentication (login system)
* Convert project to Maven/Gradle
* Build GUI (JavaFX / Swing)

---

## 👩‍💻 Author

* Your Name

---

## ⭐ Notes

This project is built for learning and interview preparation. It demonstrates basic CRUD operations using JDBC.

---
