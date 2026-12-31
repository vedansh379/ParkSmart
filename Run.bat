@echo off
setlocal
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
    echo JDK not found. Install JDK 11 or newer and add it to PATH.
    pause
    exit /b 1
)
if not exist bin mkdir bin
javac --release 11 -d bin src\Main.java src\ParkingLot.java
if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)
java -cp bin Main
pause
