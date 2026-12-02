# Clinical Data Management System

A Spring Boot REST API for storing patient clinical records and analysing health data. It keeps every reading (for example blood pressure, heart rate, height and weight), returns the latest value of each metric per patient, returns the full history of a metric for trend charts, and calculates BMI automatically.

## Features
- Register patients and store their clinical readings
- **Analyze endpoint**: latest reading for each metric per patient
- **Trend data**: full history of one metric (e.g. heart rate) for charting in a front end
- **BMI calculation** from height and weight readings
- Relational data model (Patient one-to-many ClinicalData) with Spring Data JPA and Hibernate
- MySQL database persistence

## Tech Stack
Java, Spring Boot, Spring MVC, Spring Data JPA, Hibernate, MySQL, Maven

## API Endpoints
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/patients` | List all patients |
| GET | `/api/patient/{id}` | Get one patient with clinical data |
| POST | `/api/patients` | Create a patient |
| GET | `/api/patients/analyze/{id}` | Latest reading per metric, with BMI |
| POST | `/api/clinicals` | Add a clinical reading |
| GET | `/api/clinicals/{patientId}/{componentName}` | History of one metric for a patient |

## Project Structure
```
src/main/java/com/manish/clinicalsapi
- controllers  (PatientController, ClinicalDataController)
- model        (Patient, ClinicalData)
- dtos         (ClinicalDataRequest)
- repos        (Spring Data JPA repositories)
- util         (BMICalculator)
```

## How to run
1. Create a MySQL database and set its URL, username and password in `src/main/resources/application.properties`.
2. Run `./mvnw spring-boot:run`
3. Call the API at `http://localhost:8080/api/patients`

## Future Improvements
- Update and delete endpoints
- Spring Security and JWT
- Interactive dashboard with charts
- Swagger/OpenAPI documentation
- Docker and unit/integration tests

Author: Manish Kumar
