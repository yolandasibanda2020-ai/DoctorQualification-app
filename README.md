 Doctor and Qualification System

 Project Overview

The Doctor and  Qualification  System is a Kotlin-based application designed to manage doctors and their professional qualifications.

The application provides functionality for adding, viewing, updating and deleting doctors and qualifications. It also includes searching, filtering and reporting features.

## Technologies Used

- Kotlin
- Gradle
- JUnit 5
- IntelliJ IDEA
- GitHub
- GitHub Actions

## Features

### Doctor Management
- Add new doctors
- View all doctors
- Search doctors
- Update doctor information
- Delete doctors
- Validate doctor information

### Qualification Management
- Add qualifications
- View all qualifications
- Search qualifications
- Update qualifications
- Delete qualifications
- Associate qualifications with doctors

### Search and Filtering
- Search doctors by name, speciality or email
- Search qualifications by level or specialism
- Filter doctors by speciality
- Filter qualifications by level, specialism and cost

### Reports
- Doctor report
- Qualification report
- Qualifications per doctor
- Total qualification cost

## Data Storage

The application uses in-memory storage through mutable lists in the repository classes.

Data is stored while the application is running and is not permanently saved after the application closes.


## Running the Application

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Allow Gradle to synchronise.
4. Run `Main.kt`.

## Testing

The project uses JUnit 5 for automated testing.

Tests cover doctor and qualification service functionality, including adding records and validating relationships.

To run tests using Gradle:

```bash
./gradlew test
```

On Windows:

```bash
gradlew.bat test
```

## GitHub Actions

GitHub Actions is configured to run Gradle tests automatically when code is pushed to the master branch or a pull request targets master.

This project was developed using a feature branch and GitHub pull request workflow.

## Author

Doctor and  Qualification  System – Kotlin Software Development Tools Project.
