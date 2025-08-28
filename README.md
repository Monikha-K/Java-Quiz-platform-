# Java-Quiz-platform-
Online Mock Test & Competition Platform (Phase 1 – Console Version)

Project Overview

This is a Java-based console application for conducting online mock tests and competitions.
It allows users to log in, attempt multiple-choice tests, review their answers, and submit for scoring.
An admin module is included to view users' profiles and scores.

Features

A.User Module

1.Login with username and password
2.Enter test details (unique key)
3.View number of questions & time duration
4.Start test and answer multiple-choice questions
5.Review answers before submission
6.Submit test and view score

B.Admin Module

1.Login as admin
2.View all registered users’ profiles and test scores

C.Technologies Used

1.Java SE
2.Console Input/Output
3.Collections Framework (HashMap, ArrayList)

How to Run

Compile the program
              javac OnlineMockTest.java
Run the program
           java OnlineMockTest

Sample Input & Output

A.User Taking Test

Login as User/Admin: User
Enter Username: user1
Enter Password: pass1
Login Successful!
Enter Test Unique Key: ABC123
Press 'START' to begin: START
Q1. Java is a ___ language?
A. Object-Oriented
B. Procedural
C. Functional
D. Machine
Your Answer (A/B/C/D): A
...
Type 'SUBMIT' to submit your test: SUBMIT
Test Submitted Successfully!
Your Score: 3/3


B.Admin Viewing Profiles

Login as User/Admin: Admin
Enter Admin Username: admin
Enter Password: admin123
Admin Login Successful!
===== User Profiles =====
Username: user1 | Score: 3

Project Structure
OnlineMockTest/
│
├─ OnlineMockTest.java       # Main Java program
├─ README.md                 # Project documentation

Next Steps
        Phase 2: Integrate a database (MySQL) to store users, questions, and results.
        Phase 3: Create a GUI using JavaFX for enhanced user experience.
