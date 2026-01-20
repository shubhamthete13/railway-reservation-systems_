🚆 Railway Reservation Systems

A Spring Boot–based web application designed to manage railway reservations efficiently.
The system supports user registration, train booking, timetable and station management, along with an admin approval workflow.

This project demonstrates a full-stack web application using Spring Boot, Spring Data JPA, Thymeleaf, MySQL, and Hibernate for booking and managing railway tickets.

🧠 Features
🧑‍💻 User Features

User registration and login

Session-based login persistence

Search and view available trains

Book railway tickets

View booking history

Cancel booked tickets

🛂 Admin Features

Admin login

Manage trains (Add / Update / Delete)

Manage railway stations

Manage train timetables

View all bookings

Approve or reject ticket bookings

Track user booking activity

🛠️ Tech Stack
Layer	Technology
Backend	Java 21, Spring Boot
Frontend	Thymeleaf (HTML)
ORM	Spring Data JPA, Hibernate
Database	MySQL
Build Tool	Maven
Server	Embedded Tomcat
📌 Project Structure
railway-reservation-systems_/
├── src/
│   ├── main/
│   │   ├── java/                  # Java source code
│   │   └── resources/
│   │       ├── static/             # CSS / JavaScript files
│   │       ├── templates/          # Thymeleaf HTML templates
│   │       └── application.properties
├── .gitignore
├── pom.xml                         # Maven configuration

🗄️ Database Design

The application uses MySQL as the database.
Core tables include:

customer

train

station

timetable

booking

The database schema is managed using JPA Entities, and Spring Data repositories handle all database interactions and object–relational mapping.
