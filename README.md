👨‍💼 Employee Task Management System

A desktop-based Employee Task Management System developed using JavaFX and MySQL. This application allows users to assign tasks to employees, select task statuses, and save task information in a MySQL database.

📌 Project Overview

The Employee Task Management System is designed to simplify the process of assigning and tracking employee tasks through a simple graphical user interface.

Users can enter employee details, assign tasks, choose a task status, and save the information directly to the database.

✨ Features

- ➕ Enter employee names
- 📋 Assign tasks to employees
- 🔄 Select task status (Pending / Completed)
- 💾 Save task information in MySQL database
- 📊 Display employee names, task names, and statuses in a table
- ⚠️ Input validation for empty fields
- ✅ Success and error notifications

🛠️ Technologies Used

Technology| Purpose
Java| Core programming language
JavaFX| Graphical User Interface
MySQL| Database management
JDBC| Database connectivity
VS Code| Development environment

📂 Project Structure

Employee_Task_Management_System/
│
├── Main.java
├── Database.java
├── lib/
├── javafx-sdk-21.0.12/
└── .vscode/

⚙️ Database Configuration

This project uses MySQL with the database name:

"employee_management_db"

Create the database and tasks table using the following SQL commands:

CREATE DATABASE employee_management_db;

USE employee_management_db;

CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_name VARCHAR(100),
    task_name VARCHAR(255),
    status VARCHAR(50)
);

Configure your MySQL connection credentials in "Database.java". Do not commit passwords or other database credentials to GitHub.

🚀 Installation and Setup

1. Install Java JDK 21.
2. Install MySQL Server.
3. Install JavaFX SDK 21.
4. Clone this repository:

git clone https://github.com/LALITHA-E/Employee_Task_Management_System.git

5. Open the project in Visual Studio Code.
6. Configure JavaFX and MySQL Connector/J.
7. Create the database and table using the SQL commands above.
8. Configure your database connection.
9. Run "Main.java".

🖥️ Application Workflow

1. Enter the employee name.
2. Enter the task name.
3. Select the task status.
4. Click the Save Task button.
5. The task information is stored in MySQL and displayed in the table.

🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Java application development
- JavaFX GUI development
- MySQL database connectivity
- JDBC implementation
- Handling user input and validation
- Connecting frontend applications with databases

🔮 Future Improvements

- Add employee update and delete options.
- Add task editing functionality.
- Display previously saved tasks when the application starts.
- Improve the user interface.
- Add employee search and filtering.

👩‍💻 Author

Lalitha E

AI & Machine Learning Engineering Student

GitHub: "@LALITHA-E" (https://github.com/LALITHA-E)

---

⭐ If you find this project interesting, feel free to explore the repository and share your feedback!
