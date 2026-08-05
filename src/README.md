# Tennis Stats CLI (Java Edition)

A strictly-typed, Java-based command-line application that fetches real-time ATP tennis statistics.

This project is a complete rewrite of my earlier Python CLI program. The goal is to move from a basic script to 
a structured Java application using **Domain-Driven Design (DDD)**, **Separation of Concerns**, and native Java networking.

## Architecture

- **Phase 1: Domain Layer (`model`)**
    - **Done:** Created `Player`, `PlayerProfile`, and `Match` classes to strictly define and hold the data we get from the API.
- **Phase 2: Integration Layer (`api`)**
    - // TODO: Build the client to connect to RapidAPI.
- **Phase 3: Business Layer (`service`)**
    - // TODO: Build the logic to process data and calculate stats.
- **Phase 4: Presentation (`Main`)**
    - // TODO: Build the CLI menus and format the output.

## Tech Stack
* **Language:** Java 21
* **Networking:** Native `java.net.http.HttpClient` (No external libraries)
* **Version Control:** Git CLI
* **API:** Tennis API via RapidAPI

## How to Run
// TODO: Instructions will be added when the CLI is finished.