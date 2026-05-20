# Simple Poker Game

A 2-player poker card game built with Java and JavaFX SDK.

## How to Run

This project is configured for a local JavaFX SDK setup.

If you already added JavaFX to your system path, run:

```powershell
.\run.bat
```

The script will look for JavaFX in:

- `PATH_TO_FX`, if set to the JavaFX `lib` folder
- `JAVAFX_HOME`, if set to the JavaFX SDK folder
- your system `PATH`
- a local `javafx-sdk-*` folder beside this project
- a JavaFX SDK folder installed directly under `C:\`, such as `C:\javafx-sdk-26.0.1`

## Optional Environment Variables

If the script cannot find JavaFX automatically, set one of these:

```powershell
$env:PATH_TO_FX = "C:\javafx-sdk-21\lib"
```

or:

```powershell
$env:JAVAFX_HOME = "C:\javafx-sdk-21"
```

Then run:

```powershell
.\run.bat
```

## Manual Compile and Run

```powershell
javac --module-path "$env:PATH_TO_FX" --add-modules javafx.controls *.java
java --module-path "$env:PATH_TO_FX" --add-modules javafx.controls PokerGame
```

## Game Rules

- Click **Deal** to shuffle and deal 2 cards to each player.
- Highest card wins.
- Card values: A=14, K=13, Q=12, J=11.
- Click **Restart** to reset the deck and start again.

## Files

- `Card.java` - Card class with suit and value.
- `Deck.java` - 52-card deck with shuffle and deal behavior.
- `GameLogic.java` - Game logic and winner determination.
- `PokerGame.java` - JavaFX graphical interface.
- `PokerGameConsole.java` - Console version of the game.
- `run.bat` - JavaFX SDK compile-and-run script.
