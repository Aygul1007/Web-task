# Practical Lab: Library Manager

A small library: a REST API and web pages for a list of books.
Java 17, Spring Boot 3.4, Spring Data JPA, H2, Thymeleaf.

## How to start

1. In IntelliJ IDEA: **File → Open**, choose the folder with `pom.xml`.
2. Wait for Maven to finish. If IntelliJ asks for an SDK, choose Java 17 or newer.
3. Run `LibraryApplication` (green triangle) and open http://localhost:8080/books

The tests are in `src/test/java`: right click → **Run**.

## Addresses

- http://localhost:8080/books — all books
- http://localhost:8080/books/new — add a book
- http://localhost:8080/api/books — the same books as JSON
- http://localhost:8080/h2-console — the database. JDBC URL: `jdbc:h2:mem:library`, user: `sa`, no password

## Where is what

| Package | What it does |
|---|---|
| `entity` | `Book`, one row of the table |
| `dto` | objects for JSON, for the pages and for the form |
| `mapper` | copies data between `Book` and the DTOs |
| `repository` | reads and writes the database |
| `service` | the rules, for example "no two books with one ISBN" |
| `controller` | REST API, pages and the site name |
| `exception` | our exceptions and the class that turns them into JSON |

The answers for subtasks 2.3, 4.2 and 4.3 are in [ANSWERS.md](ANSWERS.md).
The name of each picture in `screenshots/` starts with the number of its subtask.
