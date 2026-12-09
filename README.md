# Password Generator

A Java application that generates strong, random passwords based on the length and character types you choose.

## Features
- Generate random passwords of custom length
- Choose character types: uppercase, lowercase, numbers, symbols
- [Password strength check]
- [Save generated passwords to a MySQL database]
- Unit tests with JUnit

## Tech Stack
| Layer | Technology |
|---|---|
| Language | Java |
| Database | [MySQL, via JDBC driver] |
| Testing | JUnit |
| IDE | IntelliJ IDEA |

## Project Structure
```
Password-Generator/
  Password Generator/      Source code
  download-junit.bat       Downloads the JUnit library
  download-mysql-driver.bat  Downloads the MySQL JDBC driver
```

## How to Run
1. Install JDK 17 or later
2. Clone the repo:
```bash
git clone https://github.com/Yasaswini-8/Password-Generator.git
```
3. Run `download-junit.bat` and `download-mysql-driver.bat` to get the libraries
4. Open the project in IntelliJ IDEA
5. [Set your database details if the app uses MySQL]
6. Run the `Main` class

## Example
```
Enter password length: 12
Generated password: aB3$kL9#xP2!
```

## Future Improvements
- [Add a GUI with JavaFX or Swing]
- [Add a copy to clipboard button]

## Author
Yasaswini Tungala
