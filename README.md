# Student Database Java App

A simple console application to manage student records using Java and a MySQL database.

## Tools Needed

* Java (JDK)
* Eclipse IDE
* XAMPP

## How to Set Up

### 1. Database Setup

1.  Start **XAMPP** (Apache & MySQL).
2.  Go to `http://localhost/phpmyadmin`.
3.  Create a new database named **`studentdb`**.
4.  Go to the **SQL** tab and run this command to create the table:

    ```sql
    CREATE TABLE students (
        id INT PRIMARY KEY AUTO_INCREMENT,
        name VARCHAR(50) NOT NULL,
        age INT
    );
    ```

### 2. Run the Project in Eclipse

1.  Import the project into your Eclipse workspace.
2.  Add the **MySQL Connector/J** JAR file to the project's build path.
3.  Open the `Main.java` file.
4.  Right-click and select **Run As > Java Application**.
5.  Use the menu in the console to manage students.
