🚀 Unified Student and Contact Microservices
This project demonstrates a microservice architecture built with Spring Boot 3 (Java 21) and Maven, using a single PostgreSQL database to manage two distinct domains: Student records and Contact details. A single frontend client is used to fetch and merge data from both services.

Project Structure
This setup involves two independent microservices running on separate ports:

Service Name	Purpose	Technology	Port	Directory
Student Microservice	Manages Name, Age, and Major.	Spring Boot / JPA	8080	student-micro
Contact Microservice	Manages Name, Email, and Phone.	Spring Boot / JPA	8081	contact-service

Export to Sheets
🛠️ Prerequisites
Java 21 or later

Maven 3.x

PostgreSQL database instance running (default port 5432).

⚙️ Configuration Details
Both services use the same database connection configured in their respective application.yml files.

Database: student_db

Username: postgres

Password: yourpassword (As set in application.yml files)

The frontend client runs locally (typically on Live Server, e.g., http://127.0.0.1:5501), and both backend services (8080 and 8081) have CORS enabled to allow access from this origin.

🏃 Getting Started
To run the full application, you must start the PostgreSQL database and then launch both microservices in separate terminal windows.

Step 1: Start PostgreSQL
Ensure your PostgreSQL service is running and the database student_db is accessible.

Step 2: Start Student Microservice (Port 8080)
Open your first terminal and navigate to the Student Microservice directory:

Bash

cd /User/Desktop/java/student-micro
Run the application using the Maven Wrapper:

Bash

./mvnw spring-boot:run
(Wait for the message: Started StudentApplication)

Step 3: Start Contact Microservice (Port 8081)
Open a second terminal window and navigate to the Contact Microservice directory:

Bash

cd /Users/Desktop/java2/contact-service
Run the application:

Bash

mvn spring-boot:run
(Wait for the message: Started ContactApplication)

Step 4: Run the Unified Frontend
Locate the file combined-client.html.

Open it in your web browser (e.g., right-click in VS Code and select "Open with Live Server"). The URL will typically be http://127.0.0.1:5501/combined-client.html.

✨ Key Features & Functionality
The frontend client demonstrates data aggregation and synchronization between the two services:

Unified Display: Fetches data from 8080 and 8081 and merges it into a single table, linking student and contact information by Name.

Cross-Service Check: When adding or updating a contact (via the 8081 service), the frontend first performs a check against the 8080 service to verify if the entered name exists as a student.

CRUD for Contacts: Provides a form and actions (Edit, Delete) to manage records stored in the Contact Microservice (8081). Student records from 8080 are displayed as read-only.

⚠️ Troubleshooting Common Issues
Issue	Cause	Solution
CORS Error	Frontend port (5501) is blocked by the backend.	Ensure http://127.0.0.1:5501 is listed in the corsConfigurer() method of both StudentApplication.java (8080) and ContactApplication.java (8081), then restart both services.
"Cannot find symbol"	Lombok annotation processing failure.	Stop the service, then run mvn clean install in the service directory to force a fresh compilation with Lombok processing, then restart with mvn spring-boot:run.
Data Not Loading	Database connection failed or service not running.	Verify PostgreSQL is running. Check terminal logs for database connection errors or port conflicts.