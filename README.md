# JDBC Example - Retrieve Staff from MySQL

This project is a simple Java JDBC example that connects to a MySQL database called `dreamhome`, executes a query on the `Staff` table, and writes the results to the console.

## Project Structure

The project contains:

- `src/JDBCExample.java`  
  The Java source file containing the JDBC example.

- `lib/mysql-connector-j-9.4.0.jar`  
  The MySQL JDBC driver used by the example to connect to the MySQL database.

- `lib/mssql-jdbc-12.10.1.jre11.jar`  
  The Microsoft JDBC Driver for SQL Server. This jar is **not required** for the MySQL example shown in `JDBCExample.java`, but it has been included so that the project can also support JDBC examples that connect to SQL Server.

## Database Credentials

The example reads the database username and password from the environment variables `DB_USER` and `DB_PASSWORD` rather than hard-coding them in the source code. This is a better approach than storing credentials directly in the Java file.

In Eclipse, these variables can be set in the run configuration for the project:

1. Open **Run > Run Configurations...**
2. Expand **Java Application**
3. Select the run configuration for `JDBCExample`
4. Open the **Environment** tab
5. Add a variable named `DB_USER` and set its value to your database username
6. Add a variable named `DB_PASSWORD` and set its value to your database password
7. Click **Apply** and then **Run**

The program will then read these values at runtime using `System.getenv("DB_USER")` and `System.getenv("DB_PASSWORD")`.

## What the Example Does

The program:

1. Connects to the MySQL database `dreamhome`
2. Executes the SQL query:

   ```sql
   SELECT * FROM Staff