# Spring Boot Todo List (MVC + Thymeleaf)

Folder structure matches Controller / Model / View / Repository / DB.
- Java 17, Spring Boot 3.3, Maven
- H2 in-memory DB (with `db/schema.sql` and `db/data.sql`)
- Thymeleaf UI (add, list, toggle, delete)

## Run
```bash
mvn spring-boot:run
# then open http://localhost:8080
```
H2 console: `http://localhost:8080/h2` (JDBC URL: `jdbc:h2:mem:todo`).
