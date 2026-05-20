@echo off
setlocal

set "JAVAFX_LIB=C:\Program Files\javafx-sdk-25.0.1\lib"

if not exist "%JAVAFX_LIB%" (
    echo JavaFX SDK was not found at "%JAVAFX_LIB%".
    echo Update JAVAFX_LIB in this file to your JavaFX SDK lib folder.
    exit /b 1
)

if not exist target\classes mkdir target\classes

javac --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -d target\classes src\main\java\NotepadApp.java
if errorlevel 1 exit /b 1

java --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp target\classes NotepadApp
