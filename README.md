# Blood Bank Management System

A comprehensive desktop application for managing blood bank operations, built with Java Swing and SQL Server database integration.

## Table of Contents

- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Usage](#usage)
- [Database Setup](#database-setup)
- [Running the Application](#running-the-application)
- [Project Structure](#project-structure)
- [Dependencies](#dependencies)
- [Contributing](#contributing)
- [Author](#author)

## Features

- **User Authentication**: Secure login and signup system
- **Donor Management**: Add, update, and manage donor information
- **Blood Inventory**: Track blood types and availability
- **Search Functionality**: Search for specific blood types
- **Inventory Details**: View detailed blood bank inventory
- **User-Friendly Interface**: Intuitive GUI built with Java Swing

## Prerequisites

Before running this application, make sure you have the following installed:

- **Java Development Kit (JDK)**: Version 11 or higher
- **SQL Server**: Microsoft SQL Server (Local instance recommended)
- **Java Runtime Environment (JRE)**: For running the JAR file

## Installation

### Option 1: Run the Pre-built JAR File (Recommended)

1. **Download the Project**

   ```bash
   git clone https://github.com/plbth/Blood-Bank-Management.git
   cd Blood-Bank-Management
   ```
2. **Navigate to the dist folder**

   ```bash
   cd dist
   ```
3. **Run the Application**

   ```bash
   java -jar "Blood_Bank_Management.jar"
   ```

### Option 2: Build from Source

1. **Clone the Repository**

   ```bash
   git clone https://github.com/plbth/Blood-Bank-Management.git
   cd Blood-Bank-Management
   ```
2. **Open in NetBeans IDE**

   - Open NetBeans IDE
   - File → Open Project
   - Select the cloned project folder
3. **Build the Project**

   - Right-click on the project in NetBeans
   - Select "Build" or press F11

## Database Setup

This application uses SQL Server as the database backend. Follow these steps to set up the database:

1. **Install SQL Server** (if not already installed)

   - Download and install SQL Server Express or higher
   - Enable SQL Server Authentication
2. **Create Database**

   ```sql
   CREATE DATABASE BloodDonation;
   ```
3. **Configure Connection**

   - The application connects to: `localhost:1433`
   - Database name: `BloodDonation`
   - Update the connection credentials in `ConnectSQL.java` if needed:

   ```java
   // Update these values according to your SQL Server setup
   "user=admin; password=YourPassword;"
   ```
4. **Create Required Tables**

   - The application will create necessary tables automatically on first run
   - Or manually create tables for donors, inventory, and users as needed

## Running the Application

### Using the JAR File

```bash
# Navigate to the dist folder
cd dist

# Run the application
java -jar "Blood_Bank_Management.jar"
```

### From NetBeans IDE

1. Open the project in NetBeans
2. Press F6 or click the "Run Project" button
3. The application will start with the login screen

## Project Structure

```
Blood-Bank-Management/
├── src/
│   └── blood/bank/management/
│       ├── Main.java              # Application entry point
│       ├── Login.java             # Login form
│       ├── Signup.java            # User registration
│       ├── Home.java              # Main dashboard
│       ├── addDonor.java          # Add donor functionality
│       ├── updateDonorDetails.java# Update donor information
│       ├── InventoryDetails.java  # Blood inventory management
│       ├── searchBloodType.java   # Search blood types
│       └── ConnectSQL.java        # Database connection
├── dist/
│   ├── Blood_Bank_Management.jar  # Executable JAR file
│   └── lib/                       # Required libraries
├── nbproject/                     # NetBeans project files
└── build/                         # Compiled classes
```

## Dependencies

The application uses the following external libraries (included in `dist/lib/`):

- **AbsoluteLayout.jar**: Layout manager for GUI components
- **jcalendar-1.4.jar**: Date picker component
- **mssql-jdbc-12.6.2.jre11.jar**: SQL Server JDBC driver
- **rs2xml.jar**: ResultSet to XML conversion utility

## Usage

1. **Login/Signup**

   - Start the application
   - Create a new account or login with existing credentials
2. **Main Dashboard**

   - Access all features from the home screen
   - Navigate between different modules
3. **Donor Management**

   - Add new donors with their information
   - Update existing donor details
   - Search for donors by various criteria
4. **Inventory Management**

   - View current blood inventory
   - Track blood types and quantities
   - Search for specific blood types

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## Troubleshooting

### Common Issues:

1. **Database Connection Error**

   - Ensure SQL Server is running
   - Check connection string in `ConnectSQL.java`
   - Verify database name and credentials
2. **JAR File Won't Run**

   - Ensure Java is installed and in PATH
   - Run from command line to see error messages
   - Check that all lib files are in the same directory
3. **GUI Display Issues**

   - Update your Java version
   - Check display scaling settings

## License

This project is open source and available under the [MIT License](LICENSE).

## Author

**plbth** - [GitHub Profile](https://github.com/plbth)

---

## Support

If you encounter any issues or have questions, please [open an issue](https://github.com/plbth/Blood-Bank-Management/issues) on GitHub.

---

**Note**: Make sure to update the database connection settings in `ConnectSQL.java` according to your local SQL Server configuration before running the application.
