
# Habit Tracker

A simple Java Maven project for tracking habits using Hibernate ORM and H2 in-memory database.

## Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

## Build
Run the following command to build the project:
```
mvn clean install
```

## Run
Run the main application:
```
java -cp target/habittracker-1.0-SNAPSHOT.jar com.example.habittracker.App
```

## Project Structure
- Entity: Habit.java - represents a habit entity.
- DAO: HabitDao and HabitDaoImpl - data access layer using Hibernate.
- Service: HabitService and HabitServiceImpl - business logic layer.
- Util: HibernateUtil - manages Hibernate SessionFactory.
- Main: App.java - demonstrates usage of the service.
- Tests: JUnit 5 tests for DAO and Service layers.

## Notes
- Uses H2 in-memory database, data resets on application shutdown.
- Hibernate configured to show SQL statements.
