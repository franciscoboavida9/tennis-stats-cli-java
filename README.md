# 🎾 Tennis Stats CLI (Java)

A strictly-typed, Java-based command-line application that fetches real-time ATP tennis statistics.

This project is a complete rewrite of my earlier Python CLI program. The goal is to move from a basic script to
a structured Java application using **Domain-Driven Design (DDD)**, **Separation of Concerns**, and native Java networking.

## 🏗️ Architecture

- 📦 **`model`**: Core application data structures and JSON DTOs for parsing the API response.
- 🔌 **`api`**: Handles raw HTTP communication and secure connection to RapidAPI.
- ⚙️ **`service`**: Deserializes JSON, maps DTOs into clean domain models, and isolates API logic.
- 💻 **`cli`**: Application entry point (`Main`) and command-line interface handling menus, user input, 
and ASCII table formatting.

## 💡 Architecture Decisions
During the development of the Business Layer, I made a few specific architectural choices to ensure the app is scalable and efficient:

1. 🛡️ **Isolating API Changes (DTOs vs Models):**
   Instead of polluting my core `Player` domain model with API-specific annotations (like `@SerializedName`), 
I built separate DTOs. This ensures that if the external API changes its JSON structure in the future my core 
application logic remains perfectly safe.
2. ⚡ **Strategic Caching (Memory Management):**
   When fetching ATP Rankings, the `StatsService` caches the results in a `HashMap<String, Player>`. If the user
searches for multiple players in one session, the app pulls them from memory in O(1) time, saving API calls. 
However, I intentionally chose not to cache Head-to-Head searches to prevent the app from consuming unnecessary 
RAM with thousands of possible player combinations.
3. 🎨 **Generic Presentation Layer:**
   The CLI uses a generic display handler combined with Java 21 pattern matching (`instanceof List<?> listResult`)
   to dynamically format single domain objects or lists into aligned ASCII tables without duplicating print logic.

## Tech Stack
* ☕ **Language:** Java 21
* 🌐 **Networking:** Native `java.net.http.HttpClient` (No external libraries)
* 📦 **JSON Parsing:** Google Gson (External JAR)
* 🔀 **Version Control:** Git CLI (Feature Branch Workflow)
* 📡 **API:** Tennis API via RapidAPI

---

## 📋 Prerequisites

Before running this application, make sure you have the following installed on your machine:

1. **Java Development Kit (JDK 21 or higher)**
    - Verify installation by running `javac -version` in your terminal.
    - If not installed, download JDK 21 from [Adoptium (Eclipse Temurin)](https://adoptium.net/temurin/releases/?version=21) or [Oracle JDK 21](https://www.oracle.com/java/technologies/downloads/#java21).
2. **Git (Optional)**
    - Used to clone the repository. If you don't have Git, you can download the project as a `.zip` file directly from GitHub.

---

##  🚀 How to Run
1. 🔑 Get a free API Key at [https://rapidapi.com](https://rapidapi.com)
2. 👥 Clone the repo
   ```bash
   git clone https://github.com/franciscoboavida9/tennis-stats-cli-java.git
   cd tennis-stats-cli-java
   ```
3. 📦 Download the Gson Library
   ```bash
   mkdir lib
   curl -o lib/gson-2.10.1.jar https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar
   ```   
4. 🔐 Set your API Key in your environment variables
    * **Mac / Linux:**
      ```bash
      export TENNIS_KEY="ENTER_YOUR_API_KEY"
      ```
    * **Windows (Command Prompt):**
      ```cmd
      set TENNIS_KEY="ENTER_YOUR_API_KEY"
      ```
    * **Windows (PowerShell):**
      ```powershell
      $env:TENNIS_KEY="ENTER_YOUR_API_KEY"
      ```
5. ⚙️ Compile the Java source code
* **Mac / Linux / Windows CMD:**
  ```bash
  javac -cp "lib/*" -d bin src/francisco/tenniscli/*.java src/francisco/tenniscli/*/*.java
  ```
* **Windows (PowerShell):**
  ```powershell
  javac -cp "lib/*" -d bin (Get-ChildItem -Recurse -Filter *.java).FullName
  ```
6. ▶️ Run the CLI application
* **Mac / Linux:**
  ```bash
  java -cp "bin:lib/*" francisco.tenniscli.Main
  ```
* **Windows (PowerShell or CMD):**
  ```cmd
  java -cp "bin;lib/*" francisco.tenniscli.Main
  ```