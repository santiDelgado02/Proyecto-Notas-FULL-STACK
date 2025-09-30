    Frontend - Notes App

This frontend project was generated with Angular CLI version 18.2.0.
It provides the user interface for the Notes App, interacting with a Spring Boot backend API.

    Features

-Create, edit, and delete notes.
-Archive/unarchive notes.
-Add/remove categories to notes.
-Filter notes by category.
-Login with default user (admin/admin123).
-Categories are displayed in two groups: already used and available (avoiding duplicates).

    Development Server

-Run the following command for a dev server:

ng serve

Navigate to http://localhost:4200/
The application will automatically reload if you change any of the source files.


    Backend API

The frontend communicates with the backend API at:

http://localhost:8080/api


Make sure the backend is running before starting the frontend.
You can use the provided start.sh script to start both backend and frontend automatically.


    Code Scaffolding

Run the following command to generate a new component:
ng generate component component-name


You can also generate other artifacts:
ng generate directive|pipe|service|class|guard|interface|enum|module


    Build

To build the project for production:
ng build

The build artifacts will be stored in the dist/ directory.


    Running Unit Tests

Run unit tests via Karma:

ng test

    
    Running End-to-End Tests

Run end-to-end tests via a platform of your choice:
ng e2e


To use this command, you need to first add a package that implements end-to-end testing capabilities.


    Further Help

For more help on Angular CLI:
ng help

Or check the Angular CLI Overview and Command Reference.

    
    Notes

-Default login: admin / admin123.

-Recommended to run the full stack using ./start.sh from the project root for automatic setup of backend, frontend, and database.

-Frontend runs on port 4200, backend on port 8080.