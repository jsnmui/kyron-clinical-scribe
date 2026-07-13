# AI Clinical Scribe

## Overview

AI Clinical Scribe is a full-stack healthcare documentation platform that helps providers create patient encounters, generate AI-assisted SOAP notes, edit documentation, save drafts, and maintain an audit trail through note version history.

The application provides separate workflows for Providers and Administrators with secure JWT-based authentication and role-based access control.

---

# Tech Stack

## Backend

- Java 17
- Spring Boot
- Spring Security (JWT Authentication)
- Spring Data JPA
- Hibernate ORM
- Flyway Database Migration
- PostgreSQL Database

## Frontend

- React 18
- Vite
- Axios
- JavaScript
- CSS

---

# Features Implemented

## Authentication & Authorization

- Secure login using JWT authentication
- Role-based access control
    - Provider role
    - Admin role
- Protected API endpoints using Spring Security

---

# Provider Workflow

Providers have a dedicated workspace for managing clinical encounters.

## Create New Encounter

Providers can:

- Enter patient information:
    - First name
    - Last name
    - Date of birth

- Enter encounter transcript or clinical observations

When an encounter is created:

1. A patient record is created or reused if the patient already exists.
2. A new encounter is saved to the database.
3. The encounter is marked as a draft.
4. The provider can continue editing the clinical note.

---

## AI SOAP Note Generation

Providers can:

- Select an AI note template
- Generate a SOAP note from the encounter transcript

Generated documentation includes:

- Subjective
- Objective
- Assessment
- Plan

The generated note can then be reviewed and edited by the provider before finalizing.

---

## SOAP Note Editing

Providers can manually update:

- Subjective section
- Objective section
- Assessment section
- Plan section

Notes are stored in the database and associated with the encounter.

---

## Draft Management

The application supports unfinished encounter drafts.

Workflow:

1. Provider creates an encounter.
2. Encounter is stored as a draft.
3. Provider can continue editing the note.
4. Draft changes are saved to the database.
5. Provider can resume unfinished drafts later.

Draft information includes:

- Transcript
- SOAP sections
- Last edited timestamp
- Provider ownership

Drafts are stored server-side, allowing restoration across browsers and devices.

---

## Encounter History

Providers can:

- View previous encounters they created
- Open existing encounters
- Review saved SOAP documentation
- Continue editing encounter notes

---

# ICD-10 Code Search

Providers can search ICD-10 diagnosis codes while documenting encounters.

---

# AI Note Templates

Administrators can manage note templates.

Providers can:

- View available templates
- Select a template before generating documentation

Different templates allow AI-generated notes to follow different documentation styles.

---

# Note Versioning / Audit Trail

The application maintains a history of saved note versions.

Each version stores:

- Version number
- SOAP note snapshot
- Provider who saved the version
- Timestamp

Previous versions are preserved and never overwritten.

Providers can:

- View version history
- Review previous SOAP note snapshots

---

# Administration Workflow

Administrators can:

- Create providers
- Manage provider accounts
- Deactivate providers
- Create and manage AI note templates

---

# Database

PostgreSQL is used as the persistence layer.

Current tables include:

- provider
- patient
- encounter
- note_template
- note_version
- icd10_code

---

# Database Migration

Flyway is used for database schema version control.

Migration scripts are located: src/main/resources/db/migration

Flyway automatically applies migrations when the application starts.

Example migrations:
V1__init.sql
V2__create_patient_encounter_tables.sql
V3__add_patient_index.sql
V4__create_note_version.sql


This ensures database changes are tracked and reproducible across environments.

---

# API Features

Implemented REST APIs include:

## Authentication

- User login
- JWT token generation

## Provider APIs

- Create encounters
- Retrieve encounters
- Update drafts
- Generate SOAP notes
- Search ICD-10 codes
- Retrieve note versions

## Admin APIs

- Provider management
- Template management

---

# Application Workflow Summary

## Provider
Login
|
v
Provider Dashboard
|
+--> Create New Encounter
|
+--> Enter Transcript
|
+--> Generate AI SOAP Note
|
+--> Edit SOAP Sections
|
+--> Save Draft / Create Versions
|
+--> Review Previous Encounters
|
+--> View Version History

## Admin
Login
|
v
Admin Dashboard
|
+--> Manage Providers
|
+--> Manage AI Note Templates


---

# Future Improvements

- Real-time AI streaming using Server-Sent Events (SSE) or WebSockets
- Better encounter search and filtering
- Rich side-by-side version comparison
- Patient portal
- Export clinical notes to PDF
- Enhanced UI styling
- Additional AI documentation templates

---

# Test Accounts

## Admin Account

username: admin
password: 123456


## Provider Accounts

username: doctor1
password: 123456

username: doctor2
password: 123456

username: doctor3
password: 123456














