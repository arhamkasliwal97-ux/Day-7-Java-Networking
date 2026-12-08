@echo off
cd /d "%~dp0"
javac ChatServer.java ChatClient.java
if errorlevel 1 pause & exit /b 1
java ChatServer
pause
