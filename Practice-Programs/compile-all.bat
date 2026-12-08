@echo off
cd /d "%~dp0"
javac *.java
if errorlevel 1 (echo Compilation failed.) else (echo All practice programs compiled successfully.)
pause
