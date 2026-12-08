@echo off
cd /d "%~dp0"
if not exist ChatClient.class javac ChatServer.java ChatClient.java
if errorlevel 1 pause & exit /b 1
java ChatClient %*
pause
