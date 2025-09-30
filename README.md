Full Stack Notes App

A full stack application for managing notes with categories, filtering, and basic login. Implemented as a Single Page Application (SPA) with Angular in the frontend and Spring Boot in the backend, persisting data in PostgreSQL.

1. Requirements / Intro

The application allows users to:

Create, edit, and delete notes.

Archive and unarchive notes.

List active and archived notes.

Add or remove categories from notes.

Filter notes by category.

Important considerations:

Data is persisted in PostgreSQL using Spring Data JPA.

In-memory storage or mocks are not allowed.

The project is separated into frontend and backend, each in its own folder (frontend, backend).

2. Deliverables

The repository includes:

Backend code (Spring Boot + Maven) in backend/.

Frontend code (Angular + npm) in frontend/.

Startup script start.sh that:

Creates the database notes_db.

Restores the dump dump-notes_app-202509041318.sql.

Installs backend and frontend dependencies.

Starts the backend (http://localhost:8080) and frontend (http://localhost:4200) automatically.

README with required tools, versions, setup, and execution instructions.

Logs for debugging:

Backend → backend.log

Frontend → frontend.log

3. Technologies

Backend: Java 17+, Spring Boot 3.2.x, Maven, PostgreSQL, Swagger UI, DTOs and validation.

Frontend: Angular 17+, TypeScript, HTML, CSS.

Database: PostgreSQL.

Startup script: Bash (start.sh).

Architecture: SPA with clear separation of layers: Controller → Service → Repository.

Recommended versions:

Tool	  Version
Java JDK	17+
Maven	    3.9+
Node.js	    20+
npm	         9+
PostgreSQL	15+
Angular CLI	17+


4. User Stories
Phase 1 (mandatory)

Create, edit, and delete notes.

Archive/unarchive notes.

List active and archived notes.

Phase 2 (extra points)

Add/remove categories from notes.

Filter notes by category.

Display categories in two groups: already used and available (avoiding duplicates).

Update notes without requiring title or description (just modify categories).

5. Extra Functional and Non-Functional Requirements

Login:
Default user: admin
Password: admin123

Logs:

Backend → backend.log

Frontend → frontend.log

Swagger UI:
http://localhost:8080/swagger-ui.html

Live deployment (optional):
Add the URL here if deployed to a live server.

6. Setup / Execution

Clone the repository:

git clone <repo-url>
cd <repo-folder>


Ensure PostgreSQL is running and the postgres user has privileges.

Run the startup script:

./start.sh

This will:

Create the notes_db database.

Restore the dump from dump-notes_app-202509041318.sql.

Install backend and frontend dependencies.

Start the backend (http://localhost:8080) and frontend (http://localhost:4200).

Check logs if needed:

cat backend.log
cat frontend.log

7. API Endpoints

Backend base URL: http://localhost:8080/api

Swagger UI documentation: http://localhost:8080/swagger-ui.html
