# Chat Application - Quick Start

Multi-client Java chat with MySQL persistence and file sharing.

## Prerequisites
- Java installed
- JavaFX SDK (for GUI client) - this project is set up for `C:\Program Files\javafx-sdk-25.0.1`
- Optional: XAMPP MySQL running on port 3306 if you want messages saved to the database

## Start the Application

### 1. Start Server
```bash
run-server.bat
```

### 2. Start Clients (Choose Console or GUI)

#### Console Client (Original)
```bash
cd client
javac Client.java
java Client
```

#### GUI Client (JavaFX)
```bash
run-javafx-client.bat
```

### 3. View Messages in Database
Open: http://localhost/phpmyadmin → Database: `chatapp` → Table: `messages` → Browse

## Commands (Console Client)
| Command | Action |
|---------|--------|
| `sendfile <path>` | Send file to all clients |

## GUI Client Features
- Username login dialog
- Scrollable message list
- Text input field with send button
- File send button with file chooser

## File Structure
```
Chatted/
├── server/Server.java      # Server with threads + MySQL
├── client/
│   ├── Client.java         # Console client (original)
│   └── ClientFX.java       # JavaFX GUI client
├── lib/                    # MySQL JDBC driver
└── setup_database.sql      # Manual DB setup (optional)
```
