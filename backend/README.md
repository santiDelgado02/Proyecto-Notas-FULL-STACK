# Notes App - Backend (Phase 1)

This is the **backend** of the Notes App, implemented with **Spring Boot 3 (Java 21)**.  
It provides a REST API to manage notes (create, update, delete, archive/unarchive, list active/archived).

---

## 📌 Technologies

- Java 21
- Spring Boot 3.x
- Spring Data JPA
- Hibernate
- PostgreSQL (or H2 for local testing)
- Maven

---

## ⚙️ Requirements

- Java 21
- Maven 3.9+
- PostgreSQL 14+ (if using Postgres)

---

## ▶️ How to Run

1. Clone the repository:
   ```bash
   git clone <your-private-repo-url>
   cd backend

2. Configure database in application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/notesdb
spring.datasource.username=youruser
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

3. Build and run:

mvn spring-boot:run

3. API will be available at:

http://localhost:8080/api/notes


📖 Endpoints (Phase 1)
Create a Note
POST /api/notes


Request Body:

{
  "title": "First Note",
  "content": "This is my first note"
}

List All Notes
GET /api/notes/all

List Active Notes
GET /api/notes/active

List Archived Notes
GET /api/notes/archived

Update a Note
PATCH /api/notes/{id}


Request Body:

{
  "title": "Updated Title",
  "content": "Updated content"
}

Delete a Note
DELETE /api/notes/{id}

Archive / Unarchive a Note
PATCH /api/notes/{id}/archive?archive=true
PATCH /api/notes/{id}/archive?archive=false

🛠️ Error Handling

Errors return structured JSON:

{
  "timestamp": "2025-09-03T11:35:18.3991382",
  "status": 400,
  "error": "Bad Request",
  "message": "Title is mandatory"
}

✅ Phase 1 Completed Features

-Create, edit, delete notes

-Archive/unarchive notes

-List active and archived notes

-Error handling with meaningful messages



Notes App - Backend (Phase 2)

This is the backend of the Notes App, implemented with Spring Boot 3 (Java 21).
It provides a REST API to manage notes and categories, including full CRUD, filtering, and category assignment.

📌 Technologies

Java 21

Spring Boot 3.x

Spring Data JPA

Hibernate

PostgreSQL (or H2 for local testing)

Maven

⚙️ Requirements

Java 21

Maven 3.9+

PostgreSQL 14+ (if using Postgres)

▶️ How to Run

Clone the repository:

git clone <your-private-repo-url>
cd backend


Configure the database in application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/notes_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update


Tip: You can use the start.sh script from the project root to automatically create the database, restore the dump, and start both backend and frontend.

Build and run:

mvn clean install
mvn spring-boot:run


API will be available at:

http://localhost:8080/api

📖 Endpoints (Phase 2)
Notes

Create a Note
POST /api/notes

{
  "title": "First Note",
  "content": "This is my first note"
}


List All Notes
GET /api/notes/all

List Active Notes
GET /api/notes/active

List Archived Notes
GET /api/notes/archived

Update a Note (partial allowed)
PATCH /api/notes/{id}

{
  "title": "Updated Title",         // optional
  "content": "Updated content",     // optional
  "categories": ["Work", "Urgent"]  // optional
}


Delete a Note
DELETE /api/notes/{id}

Archive / Unarchive a Note
PATCH /api/notes/{id}/archive?archive=true
PATCH /api/notes/{id}/archive?archive=false

Categories

List all categories
GET /api/categories

Create a category
POST /api/categories

{
  "name": "Work"
}


Delete a category
DELETE /api/categories/{id}

Assign/Remove categories from a note
Handled in the PATCH /api/notes/{id} endpoint using the categories array.

🔹 Features Added in Phase 2

Add/remove categories to notes

Filter notes by category

Partial updates of notes (title/content/categories optional)

Categories displayed in two groups: already assigned vs. available

Integrated with PostgreSQL dump for preloaded data

🛠️ Error Handling

All errors return structured JSON:

{
  "timestamp": "2025-09-04T13:18:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Title is mandatory"
}

✅ Completed Features

Create, edit, delete notes

Archive/unarchive notes

List active and archived notes

Add/remove categories to notes

Filter notes by category

Partial updates without requiring title or content

Database initialization via dump (dump-notes_app-202509041318.sql)

Error handling with meaningful messages