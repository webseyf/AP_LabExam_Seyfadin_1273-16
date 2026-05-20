# AP Lab Exam - Seyfadin 1273/16

This repository contains Java lab exam projects developed for Advanced Programming coursework. It includes desktop JavaFX applications, a socket-based chat system, and a simple card game implementation.

## Projects Included

### 1. Multi-Client Chat Application

A Java client-server chat application that supports multiple connected users.

**Main features:**

- Multi-client communication using sockets
- Console client and JavaFX GUI client
- File sharing between clients
- MySQL database support for saving chat messages
- Server and client run scripts for quick startup

**Location:**

```text
Multicleint chat/
```

**Run the server:**

```powershell
cd "Multicleint chat"
.\run-server.bat
```

**Run the JavaFX client:**

```powershell
cd "Multicleint chat"
.\run-javafx-client.bat
```

**Optional database setup:**

Use the SQL script below if you want to store messages in MySQL:

```text
Multicleint chat/setup_database.sql
```

### 2. Notepad Application

A simple JavaFX text editor with common file and edit operations.

**Main features:**

- Open and save text files
- Cut, copy, paste, and select all
- Word and character counter
- Unsaved-changes confirmation before closing

**Location:**

```text
NotePad/
```

**Run:**

```powershell
cd NotePad
.\run.bat
```

The run script expects JavaFX SDK at:

```text
C:\Program Files\javafx-sdk-25.0.1\lib
```

If JavaFX is installed somewhere else, update the `JAVAFX_LIB` path in `NotePad/run.bat`.

### 3. Simple Poker Game

A two-player Java poker card game with both graphical and console versions.

**Main features:**

- Standard 52-card deck
- Card dealing and shuffling
- Winner detection based on highest card
- JavaFX graphical interface
- Console version included

**Location:**

```text
pokergame/
```

**Run:**

```powershell
cd pokergame
.\run.bat
```

## Requirements

- Java JDK
- JavaFX SDK
- Maven, optional for Maven-based builds
- MySQL or XAMPP, optional for the chat application's database feature

## Repository Structure

```text
AP_LabExcersise_Seyfadin/
|-- Multicleint chat/
|   |-- client/
|   |-- server/
|   |-- remoteman/
|   |-- lib/
|   |-- run-server.bat
|   |-- run-javafx-client.bat
|   `-- setup_database.sql
|-- NotePad/
|   |-- src/main/java/
|   |-- pom.xml
|   `-- run.bat
|-- pokergame/
|   |-- Card.java
|   |-- Deck.java
|   |-- GameLogic.java
|   |-- PokerGame.java
|   |-- PokerGameConsole.java
|   |-- pom.xml
|   `-- run.bat
`-- README.md
```

## Author

**Seyfadin**  
ID: **1273/16**

## Notes

- Some folders include compiled `.class` files because the projects were built locally.
- JavaFX paths may need to be changed depending on where JavaFX is installed on your computer.
- The chat application database feature is optional; the socket chat can still be run without MySQL persistence.
