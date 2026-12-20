# Ottawa EV Data Analysis

A Java console-based reporting application developed by Hasan Alzangana as an academic project at Algonquin College. It retrieves electric vehicle (EV) counts and Ottawa postal-area information from MySQL and produces formatted reports grouped by Forward Sortation Area (FSA), the first three characters of a Canadian postal code.

## Features

- Joins EV counts with Ottawa FSA and city information.
- Calculates and displays battery electric vehicle (BEV), plug-in hybrid electric vehicle (PHEV), and combined totals.
- Displays postal-area records and geographic coordinates for the K2G region.
- Provides DAO interfaces and JDBC implementations for retrieving individual FSA records and ordered lists.
- Uses parameterized SQL in the FSA lookup methods and JavaDoc throughout the source.

## Technologies

Java 24 · Maven · MySQL · JDBC (MySQL Connector/J 8.4.0)

## Architecture

The project demonstrates layered application development and the DAO, DTO and Singleton design patterns.

| Component | Responsibility |
| --- | --- |
| `businesslayer.App` | Console entry point |
| `businesslayer.ReportService` | Executes reporting queries, aggregates totals and formats output |
| `dataaccesslayer` | JDBC connectivity, DAO interfaces and implementations |
| `transferobjects` | EV count and Ottawa postal-area data models |

The reporting service uses the shared JDBC data source directly for its joined reports; the separate DAO classes implement FSA lookups and list retrieval.

## Project structure

```text
.
├── pom.xml
├── README.md
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   ├── businesslayer/
        │   ├── dataaccesslayer/
        │   └── transferobjects/
        └── resources/
            └── database.properties.example
```

## Getting started

### Prerequisites

- JDK 24 (as configured in the original Maven build)
- Apache Maven
- A MySQL server with the required tables and data

### 1. Prepare the database

The application expects the following tables in the configured database (the example URL uses `evontario`):

| Table | Required columns |
| --- | --- |
| `ottawapostalcodes` | `Fsa`, `City`, `Province`, `Latitude`, `Longitude` |
| `evcounts` | `Fsa`, `Bev`, `Phev`, `TotalEv` |

Both tables are joined by FSA. The original archive does not contain a database dump, table creation script or dataset; provide compatible tables and authorized data before running. Use a dedicated read-only database account with SELECT access to the required tables. The application does not create or populate them.

### 2. Configure the connection

From the project root, copy the example file:

Windows (Command Prompt):

```bat
copy src\main\resources\database.properties.example src\main\resources\database.properties
```

macOS/Linux:

```bash
cp src/main/resources/database.properties.example src/main/resources/database.properties
```

Edit the new local `database.properties` file to match your database URL, username and password. It is excluded by `.gitignore`. Never commit real credentials or distribute build output containing the local configuration.

### 3. Build and run

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=businesslayer.App
```

The console displays an EV count report joined by FSA, column totals, and a separate K2G postal-area report.

## Scope and limitations

This is an educational console application, not a web service or production system. The original reporting logic is preserved. The source archive did not include automated tests or the database dataset. A full build and live database integration test are still required.

## Author

Hasan Alzangana — Computer Programming, Algonquin College.

Academic portfolio project. Redistribution should comply with the course's academic integrity rules and any applicable data or third-party rights.
