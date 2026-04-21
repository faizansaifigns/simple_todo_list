# 📝 To-Do List App (Java + JDBC)

## 📌 Overview

This is a simple **console-based To-Do List application** built using **Java and JDBC**. It helps users manage daily tasks with basic operations.

---

## 🚀 Features

* Add task
* View tasks
* Mark task as complete
* Delete task

---

## 🛠️ Tech Stack

* Java
* JDBC
* MySQL

---

## ⚙️ Setup

1. Create database:

```sql
CREATE DATABASE todo_db;
```

2. Create table:

```sql
CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    description TEXT,
    status VARCHAR(50) DEFAULT 'PENDING'
);
```

3. Update DB credentials in `DBConnection.java`

4. Run `Main.java`

---

## 🎮 Usage

Choose options from menu:

1. Add Task
2. View Tasks
3. Delete Task
4. Complete Task

---

## 👨‍💻 Author

Faizan Saifi
