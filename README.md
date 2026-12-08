# Dental Clinic Management System

A Java-based client-server application designed to support and manage the daily operations of a dental clinic. The system provides functionality for managing patients, dentists, appointments and billing-related records, tracking dental services, and generating business statistics.

Originally developed as a university project for the Software Design course, the application was further extended as part of my Bachelor's thesis, *Software System for Monitoring Dental Clinic Operations in the Java Environment*.

## Features

### Core Functionality

- **Patient Management** – Create, search, update, and delete patient records.
- **Dentist Management** – Manage dentist accounts and professional information, including specializations.
- **Authentication** – Secure login for dentists using username and password.
- **Invoice Management** – Create, search, and update invoices associated with patients and dentists.
- **Service Management** – Manage dental service types and invoice items.
- **Patient Categories** – Maintain different patient types.
- **Specialization Management** – Manage dentist specializations and their associated information.

### Additional Features

- **Patient Invoice Overview** – Display all invoices associated with a selected patient.
- **Date Range Filtering** – Search invoices using a date range with date picker components.
- **Dashboard and Statistics** – Display monthly statistics of services and a ranking of the five patients with the highest number of services.
- **Data Visualization** – Present service statistics using a custom bar chart implemented with Java Graphics2D.

## Architecture

The application follows a three-tier client-server architecture, consisting of three separate Java projects:

| Project | Description |
|---|---|
| `PSStomatOrd` | Shared model containing domain entities, data transfer objects, and communication-related classes. |
| `PSStomatOrdServer` | Server-side application responsible for handling client requests, executing business operations, and communicating with the database. |
| `PSStomatOrdKlijent` | Client-side desktop application providing the graphical user interface. |

### Client-Server Communication

Communication between the client and server is implemented using the Java Socket API.

The application follows a request-response communication model, using dedicated classes for sending and receiving messages. Client requests are processed on the server through a controller that dispatches operations to corresponding system operation classes.

### Database Access

The application uses JDBC for communication with a MySQL relational database.

Database access is organized through dedicated components:

- `DBBroker`
- `DBRepository`
- `DbConnectionFactory`

Business operations are implemented using a generic `OpstaSO` base class, which defines common execution steps through precondition validation and operation-specific logic.

## Database

The relational database consists of the following main entities:

- `Stomatolog`
- `Pacijent`
- `Racun`
- `StavkaRacuna`
- `VrstaUsluge`
- `TipPacijenta`
- `Specijalizacija`
- `SS` (dentist-specialization relationship)

The database schema and SQL initialization script are provided in `stomatord.sql`.

## Technologies and Tools

- **Programming Language:** Java
- **GUI:** Java Swing
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Client-Server Communication:** Java Socket API
- **Date Picker:** LGoodDatePicker
- **Testing:** JUnit 4
- **Build Environment:** Apache NetBeans IDE 23
- **Version Control:** Git

## Testing

JUnit 4 tests were implemented across all three projects.

The tests cover:

- Domain model functionality, including invoice search conditions and date-range filtering.
- Server-side business operation precondition validation.
- Client-side input validation through the reusable `Validator` class.
- Validation of dashboard-related operations.

The tests are designed to cover important application logic without requiring a live database connection for the tested validation scenarios.

## Getting Started

### Prerequisites

Before running the application, make sure you have:

- Java Development Kit (JDK)
- Apache NetBeans IDE 23 or a compatible Java IDE
- MySQL Server
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/TijanaLero/dental-clinic-management-system.git
```

### 2. Configure External Libraries

The repository includes the required external JAR dependencies in the `lib/` directory:

- MySQL Connector/J
- LGoodDatePicker

Make sure the libraries are available on the respective projects' classpaths when opening the projects in NetBeans.

### 3. Set Up the Database

1. Create a MySQL database.
2. Execute the SQL statements from `stomatord.sql` to initialize the database schema and sample data.
3. Navigate to `PSStomatOrdServer/config/`.
4. Create local configuration files based on the provided example files:
   - `dbconfig.example.properties`
   - `server.example.properties`
5. Rename the copies to `dbconfig.properties` and `server.properties`.
6. Update the configuration values according to your local MySQL and server environment.

The original local configuration files are excluded from version control.

### 4. Open the Projects

Open the three projects in Apache NetBeans IDE:

- `PSStomatOrd`
- `PSStomatOrdServer`
- `PSStomatOrdKlijent`

Build the projects and make sure their dependencies are correctly configured.

### 5. Run the Application

1. Start the MySQL database server.
2. Run `PSStomatOrdServer`.
3. Run `PSStomatOrdKlijent`.
4. Log in using one of the sample dentist accounts inserted by `stomatord.sql`.

Example login:

| Username | Password |
|---|---|
| `marijas` | `marija123` |

The SQL script also inserts additional sample dentist accounts. These credentials are for local demonstration and testing only; do not reuse them for real accounts.

## Author

**Tijana Lero**

Bachelor of Computer Science  
Master's Studies in Software Engineering and Artificial Intelligence

[GitHub](https://github.com/TijanaLero)