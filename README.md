<h1>🚆 Railway Reservation Systems</h1>

<p>
A <strong>Spring Boot–based web application</strong> designed to manage railway reservations efficiently.
The system supports <strong>user registration, train booking, timetable management, station management</strong>,
and an <strong>admin approval workflow</strong>.
</p>

<p>
This project demonstrates a <strong>full-stack web application</strong> using
<strong>Spring Boot, Spring Data JPA, Thymeleaf, MySQL, and Hibernate</strong>
for booking and managing railway tickets.
</p>

<hr>

<h2>🧠 Features</h2>

<h3>🧑‍💻 User Features</h3>
<ul>
  <li>User registration and login</li>
  <li>Session-based login persistence</li>
  <li>Search and view available trains</li>
  <li>Book railway tickets</li>
  <li>View booking history</li>
  <li>Cancel booked tickets</li>
</ul>

<h3>🛂 Admin Features</h3>
<ul>
  <li>Admin login</li>
  <li>Manage trains (Add / Update / Delete)</li>
  <li>Manage railway stations</li>
  <li>Manage train timetables</li>
  <li>View all bookings</li>
  <li>Approve or reject ticket bookings</li>
  <li>Track user booking activity</li>
</ul>

<hr>

<h2>🛠️ Tech Stack</h2>

<table border="1" cellpadding="8" cellspacing="0">
  <tr>
    <th>Layer</th>
    <th>Technology</th>
  </tr>
  <tr>
    <td>Backend</td>
    <td>Java 21, Spring Boot</td>
  </tr>
  <tr>
    <td>Frontend</td>
    <td>Thymeleaf (HTML)</td>
  </tr>
  <tr>
    <td>ORM</td>
    <td>Spring Data JPA, Hibernate</td>
  </tr>
  <tr>
    <td>Database</td>
    <td>MySQL</td>
  </tr>
  <tr>
    <td>Build Tool</td>
    <td>Maven</td>
  </tr>
  <tr>
    <td>Server</td>
    <td>Embedded Tomcat</td>
  </tr>
</table>

<hr>

<h2>📌 Project Structure</h2>

<pre>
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
</pre>

<hr>

<h2>🗄️ Database Design</h2>

<p>
The application uses <strong>MySQL</strong> as the database.
Core tables include:
</p>

<ul>
  <li><code>customer</code></li>
  <li><code>train</code></li>
  <li><code>station</code></li>
  <li><code>timetable</code></li>
  <li><code>booking</code></li>
</ul>

<p>
Database interaction is handled using <strong>JPA Entities</strong> and
<strong>Spring Data repositories</strong>, which manage object–relational mapping
and database operations efficiently.
</p>

<hr>

<h2>📄 License</h2>
<p>This project is intended for <strong>educational purposes</strong>.</p>

<h2>👨‍💻 Author</h2>
<p>
<strong>Shubham Thete</strong><br>
GitHub: <a href="https://github.com/shubhamthete13">https://github.com/shubhamthete13</a>
</p>
