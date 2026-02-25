# Product Management Microservice

A simple yet robust Product Management microservice built with Spring Boot, providing full CRUD (Create, Read, Update, Delete) operations for product management with a web-based user interface.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Installation](#installation)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Usage](#usage)

## ✨ Features

- **Product Management**: Create, read, update, and delete products
- **Web UI**: User-friendly interface built with Thymeleaf
- **Database Persistence**: PostgreSQL database integration
- **RESTful Architecture**: Clean MVC pattern implementation
- **Spring Data JPA**: Simplified database operations
- **Responsive Design**: Basic styling for better user experience

## 🛠 Technology Stack

- **Framework**: Spring Boot 4.1.0-SNAPSHOT
- **Language**: Java 25
- **Build Tool**: Maven
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **Template Engine**: Thymeleaf
- **UI**: HTML/CSS
- **Code Simplification**: Lombok

### Dependencies

- `spring-boot-starter-data-jpa` - JPA data access
- `spring-boot-starter-webmvc` - Web MVC framework
- `spring-boot-starter-thymeleaf` - Thymeleaf template engine
- `postgresql` - PostgreSQL JDBC driver
- `lombok` - Reduce boilerplate code

## 📦 Prerequisites

Before running this application, ensure you have:

- **Java Development Kit (JDK) 25** or higher
- **Maven 3.6+**
- **PostgreSQL 12+** installed and running
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code recommended)

## 🗄 Database Setup

1. **Install PostgreSQL** if not already installed

2. **Create Database**:
   ```sql
   CREATE DATABASE product_db;
   ```

3. **Default Credentials** (configured in application.properties):
   - Username: `postgres`
   - Password: `1234`
   - Database: `product_db`
   - Port: `5432`

4. **Tables** are automatically created by Hibernate DDL auto-update feature

## 🚀 Installation

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd demo
   ```

2. **Configure Database** (if different from defaults):
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/product_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build the project**:
   ```bash
   mvn clean install
   ```

## ▶️ Running the Application

### Using Maven:
```bash
mvn spring-boot:run
```

### Using Java:
```bash
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Using Maven Wrapper (Windows):
```bash
mvnw.cmd spring-boot:run
```

### Using Maven Wrapper (Linux/Mac):
```bash
./mvnw spring-boot:run
```

The application will start on **http://localhost:8080**

## 🌐 API Endpoints

### Web Pages

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products` | View all products with add/edit form |
| GET | `/products/edit/{id}` | Edit specific product |
| POST | `/products/save` | Save or update a product |
| POST | `/products/delete` | Delete a product by ID |

### Entity Structure

**Product**:
```json
{
  "id": 1,
  "name": "Product Name",
  "price": 99.99
}
```

## 📁 Project Structure

```
demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java          # Main application class
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java    # Web controller for products
│   │   │   ├── entity/
│   │   │   │   └── Product.java              # Product entity/model
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java    # JPA repository
│   │   │   └── service/
│   │   │       ├── ProductService.java       # Service interface
│   │   │       └── impl/
│   │   │           └── ProductImpl.java      # Service implementation
│   │   └── resources/
│   │       ├── application.properties        # Application configuration
│   │       └── templates/
│   │           └── product-page.html         # Thymeleaf template
│   └── test/
│       └── java/com/example/demo/
│           └── DemoApplicationTests.java     # Test class
├── pom.xml                                    # Maven configuration
└── README.md                                  # This file
```

## ⚙️ Configuration

### Application Properties

Located at `src/main/resources/application.properties`:

```properties
# Application Name
spring.application.name=demo

# PostgreSQL Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/product_db
spring.datasource.username=postgres
spring.datasource.password=1234

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Configuration Options:

- `spring.jpa.hibernate.ddl-auto=update`: Automatically updates database schema
- `spring.jpa.show-sql=true`: Shows SQL queries in console (useful for debugging)

## 💡 Usage

### Adding a Product

1. Navigate to http://localhost:8080/products
2. Fill in the "Add New Product" form:
   - Enter product name
   - Enter product price
3. Click "Save" button

### Viewing Products

- All products are displayed in a table on the main page
- Shows ID, Name, Price, and Actions

### Editing a Product

1. Click "Edit" button next to the product you want to modify
2. The form will populate with current product details
3. Modify the values
4. Click "Update" button
5. Click "Cancel" to return without saving

### Deleting a Product

1. Click "Delete" button next to the product
2. Confirm deletion in the popup dialog
3. Product will be removed from the database

## 🏗️ Architecture

This application follows the **MVC (Model-View-Controller)** pattern with a service layer:

- **Model**: `Product` entity class
- **View**: Thymeleaf templates (`product-page.html`)
- **Controller**: `ProductController` handles HTTP requests
- **Service**: `ProductService` interface and implementation for business logic
- **Repository**: `ProductRepository` for database operations

## 🔧 Development

### Adding New Features

1. Add new entity fields in `Product.java`
2. Update the Thymeleaf template in `product-page.html`
3. Modify service methods if needed
4. Hibernate will auto-update the database schema

### Testing

Run tests with:
```bash
mvn test
```

## 📝 Notes

- The application uses Hibernate's `ddl-auto=update`, which automatically updates the database schema
- SQL queries are logged to console for debugging purposes
- The application uses constructor-based dependency injection
- Lombok annotations reduce boilerplate code (getters, setters, constructors)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is open source and available for educational purposes.

## 📧 Contact

For questions or support, please contact the development team.

---

**Built with ❤️ using Spring Boot**