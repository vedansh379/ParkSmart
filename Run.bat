@echo off
cd /d "%~dp0"
if not exist bin mkdir bin
javac --release 11 -d bin src\Main.java src\ParkingLot.java
if errorlevel 1 goto end
java -cp bin Main
:end
pause
