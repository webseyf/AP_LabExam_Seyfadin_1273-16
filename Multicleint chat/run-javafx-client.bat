@echo off
cd /d "%~dp0client"
javac --module-path "C:\Program Files\javafx-sdk-25.0.1\lib" --add-modules javafx.controls ClientFX.java
java --module-path "C:\Program Files\javafx-sdk-25.0.1\lib" --add-modules javafx.controls ClientFX
