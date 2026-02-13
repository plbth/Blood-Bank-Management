# Blood Bank Management System (Web Application)

A web-based application for managing blood bank operations, built with Spring Boot, Thymeleaf, and PostgreSQL.

## Features

- **User Authentication**: Secure login and signup system
- **Donor Management**: Add, update, and manage donor information
- **Blood Inventory**: Track blood types and availability
- **User-Friendly Interface**: Clean web interface (accessible via browser)

## Prerequisites

- **Java Development Kit (JDK)**: Version 17 or higher
- **PostgreSQL**: Database server
- **Maven**: Build tool (or use `./mvnw` if included, but I used system maven)

## Installation & Setup

1. **Clone the Repository**

   ```bash
   git clone https://github.com/plbth/Blood-Bank-Management.git
   cd Blood-Bank-Management
   ```

2. **Database Setup**

   - Install PostgreSQL.
   - Create a database named `BloodDonation`.
   - Update database credentials in `src/main/resources/application.properties` if they differ from default:
     ```properties
     spring.datasource.username=postgres
     spring.datasource.password=password
     ```

3. **Build and Run**

   Using Maven:
   ```bash
   mvn spring-boot:run
   ```

   The application will start at `http://localhost:8080`.

## Usage

1. **Login/Signup**
   - Navigate to `http://localhost:8080`.
   - Sign up for a new account (staff ID, username, password).
   - Login with your credentials.

2. **Dashboard**
   - Access Donors and Inventory from the navigation bar.

3. **Donor Management**
   - Add new donors.
   - Search donors by blood type.
   - Update or delete donor records.

4. **Inventory Management**
   - View current stock.
   - Add new stock items.
   - Update quantities.

## Project Structure

```
src/
├── main/
│   ├── java/com/bloodbank/management/
│   │   ├── controller/      # Web controllers
│   │   ├── entity/          # Database entities
│   │   ├── repository/      # Data access layer
│   │   └── service/         # Business logic
│   └── resources/
│       ├── static/css/      # CSS styles
│       ├── templates/       # Thymeleaf HTML templates
│       └── application.properties # Configuration
```

## Running with H2 (for testing)

To run with an in-memory H2 database (no PostgreSQL required):

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

## License

MIT License
