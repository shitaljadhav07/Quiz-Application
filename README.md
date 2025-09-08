📝 Online Quiz System

📌 Project Overview

The Online Quiz System is a Java-based desktop application built with Swing and JDBC.
It allows users to register, login, take quizzes, and view their results.

This project is useful for practicing Java, SQL, GUI programming, and database connectivity.


---

🚀 Features

🔑 User Registration & Login

🏠 Home Dashboard with personalized welcome

📖 Quiz with multiple-choice questions

⏱ Timer-based quiz functionality

📊 Results saved in the database

🎨 Background images for UI design



---

🛠 Technologies Used

Java (Swing, AWT) – GUI

MySQL – Database

JDBC – Database connectivity

Eclipse IDE – Development environment



---

📂 Project Structure

OnlineQuizSystem/
│── src/
│   └── Quiz/
│       ├── DBConnection.java
│       ├── Home.java
│       ├── Index.java
│       ├── Login.java
│       ├── Question.java
│       ├── QuizFrame.java
│       ├── Register.java
│── images/
│   ├── B1.jpg
│   ├── b10.png
│   ├── b3.jpg
│   ├── back1.png
│   ├── back2.jpg
│   └── login.jpg
│── database/
│   └── onlinequiz.sql
│── README.md
│── .gitignore


---

🗄 Database Setup

1. Create a database in MySQL:

CREATE DATABASE quizdb1;


2. Import the SQL file:

USE quizdb1;


3. Update DBConnection.java with your MySQL credentials:

String URL = "jdbc:mysql://localhost:3306/quizdb1";
String USER = "root";
String PASSWORD = "yourpassword";




---

▶ How to Run

1. Clone the repository:

git clone https://github.com/shitaljadhav07/QuizApplication.git


2. Open the project in Eclipse (or any IDE).


3. Add MySQL Connector JAR to your project libraries.


4. Run Index.java → Navigate to Login/Register → Start Quiz 🎉



---

✨ Future Enhancements

Add admin panel for managing questions.

Export quiz results to PDF/Excel.

Add more question types (True/False, Fill in the blanks).

Online version with Spring Boot + React.



---

👨‍💻 Author

Developed by [Shital Jadhav]
📧 Email: shitaljadhav3781@gmail.com
🔗 GitHub: shitaljadhav07

