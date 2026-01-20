🚆 Railway Reservation Systems

A Spring Boot web application for managing railway reservations — including user registration, train booking, timetable management, station management, and admin approval workflows.

This project uses Spring Boot, Spring Data JPA, Thymeleaf, MySQL, and Hibernate to create a full-stack web application for booking and managing railway tickets.

🧠 Features
🧑‍💻 User Features

✔ User registration & login
✔ User login persistence
✔ Search and view trains
✔ Book tickets
✔ View booking history
✔ Cancel tickets

🛂 Admin Features

✔ Admin login
✔ Manage trains (Add/Update/Delete)
✔ Manage stations
✔ Manage timetables for trains
✔ View and approve/reject bookings
✔ Track bookings by users

🛠️ Tech Stack
Layer	Technology
Backend	Java 21, Spring Boot
Frontend	Thymeleaf templates (HTML)
ORM	Spring Data JPA, Hibernate
Database	MySQL
Build Tool	Maven
Server	Embedded Tomcat
📌 Project Structure
railway-reservation-systems_/
├── src/
│   ├── main/
│   │   ├── java/              # Java source code
│   │   └── resources/
│   │       ├── static/        # CSS / JS files
│   │       ├── templates/     # Thymeleaf HTML templates
│   │       └── application.properties
├── .gitignore
├── pom.xml                   # Maven build config

🗄 Database Design

This project uses MySQL as the database.
Tables likely include:

customer

train

station

timetable

booking

JPA Entities and Spring Data repositories manage mapping between Java objects and database tables.
