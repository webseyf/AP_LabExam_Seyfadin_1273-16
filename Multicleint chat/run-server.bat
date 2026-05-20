@echo off
cd /d "%~dp0server"
javac -cp ".;..\lib\mysql-connector-j-9.7.0.jar" Server.java
java -cp ".;..\lib\mysql-connector-j-9.7.0.jar" Server
