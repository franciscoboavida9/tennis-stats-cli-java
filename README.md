# Tennis Stats CLI (Java)

A strictly-typed, Java-based command-line application that fetches real-time ATP tennis statistics.

This project is a complete rewrite of my earlier Python CLI program. The goal is to move from a basic script to
a structured Java application using **Domain-Driven Design (DDD)**, **Separation of Concerns**, and native Java networking.

## Architecture

- **Domain Layer (`model`)**
    - `Player`, `PlayerProfile`, and `Match` classes strictly define and hold the data from the API.
- **Integration Layer (`api`)**
    - `TennisApiClient` uses native Java networking to securely connect to RapidAPI and fetch raw JSON strings.
- **Business Layer (`service`)**
    - // TODO: Build the logic to process data and calculate stats.
- **Presentation (`Main`)**
    - // TODO: Build the CLI menus and format the output.

## Tech Stack
* **Language:** Java 21
* **Networking:** Native `java.net.http.HttpClient` (No external libraries)
* **Version Control:** Git CLI
* **API:** Tennis API via RapidAPI

## How to Run
// TODO: Instructions will be added when the CLI is finished.