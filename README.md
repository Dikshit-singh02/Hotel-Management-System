# Hotel Management System

A desktop-based Hotel Management System developed using **Core Java, Java Swing, JDBC, and MySQL** to simplify hotel operations such as customer management, room booking, employee management, and check-in/check-out processes.

## Features

* Customer Registration
* Room Booking Management
* Customer Information Management
* Employee Management
* Check-In / Check-Out System
* Search Room Functionality
* Driver Information Management
* Reception Dashboard
* MySQL Database Integration

## Tech Stack

* **Programming Language:** Core Java
* **GUI Framework:** Java Swing
* **Database:** MySQL
* **Database Connectivity:** JDBC
* **IDE:** NetBeans

## Project Structure

```text
HotelManagementSystem
│── src/
│── build/
│── nbproject/
│── test/
│── README.md
│── manifest.mf
```

## Installation and Setup

### Clone Repository

```bash
git clone https://github.com/Dikshit-singh02/Hotel-Management-System.git
```

### Open Project

1. Open NetBeans IDE
2. Click File → Open Project
3. Select the HotelManagementSystem folder

### Database Setup

1. Install MySQL
2. Create database and tables
3. Update database credentials in `conn.java`

Example:

```java
Connection c = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/hotelmanagement",
"root",
"password");
```

## Run Project

* Build and run the project using NetBeans
* Start with Login page
* Navigate through hotel modules

## Learning Outcomes

* Applied Object-Oriented Programming concepts
* Implemented Event Handling in Java Swing
* Integrated MySQL using JDBC
* Developed CRUD operations
* Improved problem-solving and Java development skills

## Author

Dikshit Singh

LinkedIn: https://linkedin.com/in/dikshitsingh99

GitHub: https://github.com/Dikshit-singh02
