# Meal Planner

A Spring Boot web app for creating recipes, tracking meals by day, setting nutritional targets, and following other users' public recipes. It uses Thymeleaf for server-rendered pages, Spring Security for login, and PostgreSQL for storage.

## Requirements

- Java 21
- PostgreSQL (a local server or another reachable instance)

The Gradle wrapper is included, so a separate Gradle installation is unnecessary.

## Local setup

1. Create a PostgreSQL database named `mealplannerdb`. For example, from `psql` as a user allowed to create databases:

   ```sql
   CREATE DATABASE mealplannerdb;
   ```

2. Edit `.env` with the JDBC URL, username, and password for your database. The included `.env` retains the project's previous local settings; change its password if your PostgreSQL user uses a different one. For a fresh checkout, copy `.env.example` to `.env` first. `.env` is ignored by Git.
3. Make sure `java -version` reports Java 21. On Windows, set `JAVA_HOME` to your JDK 21 installation and add `%JAVA_HOME%\bin` to `PATH` if needed.
4. From the project root, run:

   ```powershell
   .\gradlew.bat bootRun
   ```

   On macOS or Linux, use `./gradlew bootRun`.
5. Open <http://localhost:8080/register>, create an account, and sign in.

Spring Boot reads the root `.env` file when launched from the project directory. Environment variables with the same names can also override its values. `DB_URL` is a PostgreSQL JDBC URL, `DB_USERNAME` and `DB_PASSWORD` are database credentials, and `JPA_SHOW_SQL` optionally enables SQL logging. If `.env` is absent, the app defaults to the local URL and `postgres` username, with an empty password.

## Checks

Run the test suite with `./gradlew test` (or `.\gradlew.bat test` on Windows). The existing context-load test needs a reachable PostgreSQL database using the configured credentials. To build without running tests, use `./gradlew assemble`.

## Notes

The app currently uses Hibernate `ddl-auto=update` to create and update tables on startup. This is convenient for local development; schema migrations should be added before production use. The previous database password was stored in the committed `application.properties`, so change that password if it was used beyond a disposable local database.
