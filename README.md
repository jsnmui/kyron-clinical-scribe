# AI Clinical Scribe

## Overview

AI Clinical Scribe is a full-stack application that allows healthcare
providers to create patient encounters, generate AI-assisted SOAP notes,
edit notes, and maintain an audit trail through note versioning.

## Tech Stack

### Backend

-   Java
-   Spring Boot
-   Spring Security (JWT Authentication)
-   Spring Data JPA
-   Hibernate
-   Flyway Database Migration
-   MySQL (AWS RDS compatible)

### Frontend

-   React
-   Axios

## Features Implemented

### Authentication

-   Secure login
-   Role-based access (Admin and Provider)
-   JWT authentication

### Provider Features

-   Create patient encounters
-   Enter encounter transcripts
-   Generate AI SOAP notes
-   Edit SOAP notes
-   Save notes
-   Search ICD codes
-   View previous encounters created by the logged-in provider
-   Reopen existing encounters for editing

### AI Note Templates

-   Admin manages note templates
-   Provider selects a template before generating a note
-   AI generation changes based on the selected template

### Note Versioning

-   Every save creates a new note version
-   Previous versions are never overwritten
-   Version history is stored in the database
-   Each version records:
    -   Version number
    -   Saved by provider
    -   Timestamp
    -   SOAP note snapshot

### Administration

-   Create providers
-   Deactivate providers
-   Manage AI note templates

## Database

Current tables include: 
- provider 
- patient 
- encounter
- note_template 
- note_version 
- icd10_code

## Database Migrations

Flyway is used to manage database schema migrations.

Migration scripts are stored in: src/main/resources/db/migration

Flyway automatically applies versioned migrations when the application starts.

Examples:

- V1__init.sql
- V2__create_patient_encounter_tables.sql
- V3__add_patient_index.sql
- V4__create_note_version.sql

This ensures the database schema is version controlled and consistent across environments.

## API Highlights

-   Authentication
-   Provider encounter management
-   SOAP note generation
-   SOAP note updates
-   Note version history
-   Provider management
-   Template management

## Future Improvements

-   Better encounter search and filtering
-   Rich version comparison
-   Patient dashboard
-   Export notes to PDF
-   Enhanced UI styling

## Author

Developed as an AI Clinical Scribe project using Spring Boot, React, and
MySQL.


Test Accounts

**Admin Account**
```
username: admin
password: 123456
```
**Provider Account**
```
username: doctor1
password: 123456
```

**Provider Account**
```
username: doctor2
password: 123456
```

**Provider Account**
```
username: doctor3
password: 123456
```