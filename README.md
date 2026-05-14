🎬 BookMyShow Clone – Movie Ticket Booking System

A backend-based movie ticket booking application inspired by BookMyShow, developed using Java and Spring Boot.
This project allows users to register, log in securely, browse movies, manage theatres and shows, and book seats online through REST APIs.

🚀 Features
🔐 User Authentication & Authorization using JWT
🎥 Movie Management
🏢 Theatre Management
🕒 Show Scheduling
🎫 Seat Booking System
📜 Booking History Tracking
🔄 RESTful API Architecture
🗄️ PostgreSQL Database Integration
🛡️ Spring Security Implementation
⚡ Layered Architecture (Controller-Service-Repository)
🛠️ Tech Stack
Backend: Java, Spring Boot
Security: Spring Security, JWT
Database: PostgreSQL
ORM: Hibernate / JPA
Build Tool: Gradle
API Testing: Postman
Version Control: Git & GitHub
📂 Project Structure
src
 ┣ 📂 controller
 ┣ 📂 service
 ┣ 📂 repository
 ┣ 📂 entity
 ┣ 📂 dto
 ┣ 📂 security
 ┣ 📂 config
 ┗ 📂 exception

🔑 Authentication Flow
User Registration
User Login
JWT Token Generation
Secure API Access using Token

📌 API Modules
👤 User APIs
Register User
Login User
Get User Details

🎬 Movie APIs
Add Movie
Update Movie
Delete Movie
View Movies

🏢 Theatre APIs
Add Theatre
Manage Shows

🎫 Booking APIs
Book Ticket
Cancel Ticket
View Booking History
⚙️ Installation & Setup
1️⃣ Clone Repository
git clone <your-github-repo-link>
2️⃣ Open Project in IntelliJ IDEA
3️⃣ Configure Database

Update application.properties

spring.datasource.url=jdbc:postgresql://localhost:5432/bookmyshow
spring.datasource.username=your_username
spring.datasource.password=your_password

4️⃣ Run Application
./gradlew bootRun
📸 Future Improvements
Online Payment Integration
Email Notifications
Seat Selection UI
Docker Deployment
Microservices Architecture
Admin Dashboard

📈 Key Achievements
Developed secure authentication using JWT and Spring Security.
Built scalable REST APIs for booking and theatre management.
Implemented efficient database relationships using Hibernate/JPA.
Applied Microservices concepts and clean backend architecture.
Improved backend development and API integration skills through hands-on project development.

👨‍💻 Author

Mohammad Rehan
Final Year Computer Science Student
Java Backend Developer | Spring Boot Enthusiast | Microservices Learner
