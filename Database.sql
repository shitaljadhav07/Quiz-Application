CREATE DATABASE quizdb1;

USE quizdb1;

-- Users Table
CREATE TABLE user(
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(50),
    password VARCHAR(50) NOT NULL
);

alter table users add column email VARCHAR(50) ;

select * from users;
-- Quiz Questions Table
CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question_text VARCHAR(255) NOT NULL,
    option_a VARCHAR(100),
    option_b VARCHAR(100),
    option_c VARCHAR(100),
    option_d VARCHAR(100),
    correct_option CHAR(1) NOT NULL
);

-- Question 1
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option)
VALUES ("What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "C");

-- Question 2
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option)
VALUES ("Which language is used for Android development?", "Java", "Swift", "C#", "Kotlin", "A");

-- Question 3
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option)
VALUES ("Which planet is known as the Red Planet?", "Earth", "Mars", "Jupiter", "Saturn", "B");

-- Question 4
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option)
VALUES ("Which company developed Windows OS?", "Apple", "Google", "Microsoft", "IBM", "C");

-- Question 5
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option)
VALUES ("2 + 2 × 2 = ?", "6", "8", "4", "2", "A");

select * from questions;

-- Quiz Score Table

CREATE TABLE scores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100),
    score INT,
    total INT,
    quiz_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
truncate table scores ;
select * from scores;