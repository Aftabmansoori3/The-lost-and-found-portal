# Lost & Found Portal (Spring Boot)

A simple campus Lost & Found web application built with **Java Spring Boot**, **Thymeleaf**, and **H2** database.

## Features
- User registration and login (simple session-based)
- Post Lost / Found items (title, description, location, contact)
- Browse latest Lost and Found
- Search by title
- View item details

## Tech stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Thymeleaf
- H2 embedded database

## Run locally
1. Install Java 17 and Maven.
2. Build: `mvn clean package`
3. Run: `mvn spring-boot:run`
4. Open `http://localhost:8080` in your browser.
5. H2 console available at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:./data/lostfounddb`)

## To upload to GitHub
1. Create repository on GitHub.
2. Initialize git: `git init`
3. Add files: `git add .`
4. Commit: `git commit -m "Initial commit - Lost & Found Portal"`
5. Add remote and push:
   ```
   git remote add origin https://github.com/yourusername/yourrepo.git
   git branch -M main
   git push -u origin main
   ```

## Notes for submission
- Include this README and a short report describing architecture, ER diagram, and screenshots.
- For a real deployment, replace H2 with MySQL/Postgres and add authentication security.

