# Database Configuration Guide for Spring Boot API

## 1. Add Database Dependencies to pom.xml

Add the following dependencies to your `pom.xml` file within the `<dependencies>` section:

### Option A: MySQL Database
```xml
<!-- MySQL Driver -->
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
    <scope>runtime</scope>
</dependency>
```

### Option B: PostgreSQL Database
```xml
<!-- PostgreSQL Driver -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

### Option C: H2 Database (for testing/development)
```xml
<!-- H2 Database -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

### Additional Recommended Dependencies
```xml
<!-- Lombok to reduce boilerplate code -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>

<!-- Validation -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

## 2. Configure application.properties

Add the following configuration to your `src/main/resources/application.properties`:

### For MySQL:
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/amlaki_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.properties.hibernate.format_sql=true
```

### For PostgreSQL:
```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/amlaki_db
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate Properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true
```

### For H2 (Development):
```properties
# Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# H2 Console (for debugging)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA/Hibernate Properties
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect
spring.jpa.properties.hibernate.format_sql=true
```

## 3. Common JPA Settings Explained

- **spring.jpa.hibernate.ddl-auto**: 
  - `create`: Creates the schema, destroying previous data
  - `create-drop`: Creates schema on startup, drops it on shutdown
  - `update`: Updates the schema (recommended for development)
  - `validate`: Validates the schema, makes no changes
  - `none`: No action (recommended for production)

- **spring.jpa.show-sql**: Shows SQL queries in console (useful for debugging)
- **spring.jpa.properties.hibernate.format_sql**: Formats SQL queries for better readability

## 4. Creating the Database

### MySQL:
```sql
CREATE DATABASE amlaki_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### PostgreSQL:
```sql
CREATE DATABASE amlaki_db;
```

## 5. After Configuration

1. Run `mvn clean install` to download dependencies
2. Start your application with `mvn spring-boot:run`
3. Spring Boot will automatically create tables based on your entities

## Notes

- Remember to change `yourpassword` to your actual database password
- For production, consider using environment variables for sensitive data
- The database name `amlaki_db` can be changed to your preference