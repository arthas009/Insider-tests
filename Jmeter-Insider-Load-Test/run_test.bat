@echo off
:: =============================================================================
:: N11.com Search Module - Load Test Runner
:: =============================================================================
:: This script compiles and runs the load tests for n11.com search functionality
::
:: Requirements: Java JDK 11 or higher
:: Usage: Double-click this file or run from command line
:: =============================================================================

color 0A
title N11.com Load Test Runner

echo.
echo ========================================================================
echo    N11.com Search Module - Load Test Runner
echo ========================================================================
echo.

:: Check if Java is installed
echo [Step 1/3] Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    color 0C
    echo.
    echo [ERROR] Java is not installed or not in PATH!
    echo.
    echo Please install Java JDK 11 or higher from:
    echo https://adoptium.net/
    echo.
    pause
    exit /b 1
)
echo [OK] Java is installed
echo.

:: Compile Java files
echo [Step 2/3] Compiling Java source files...
if not exist bin mkdir bin
if not exist bin\loadtest mkdir bin\loadtest

javac -encoding UTF-8 -d bin src\Main.java src\loadtest\*.java 2>nul
if %errorlevel% neq 0 (
    color 0C
    echo.
    echo [ERROR] Compilation failed!
    echo.
    echo Trying verbose compilation to see errors:
    javac -encoding UTF-8 -d bin src\Main.java src\loadtest\*.java
    echo.
    pause
    exit /b 1
)
echo [OK] Compilation successful
echo.

:: Run the test
echo [Step 3/3] Running load test...
echo.
echo ========================================================================
echo.

java -cp bin Main

echo.
echo ========================================================================
echo    Test Execution Completed
echo ========================================================================
echo.
echo Results are displayed above.
echo.
echo To run JMeter tests instead, see: README.md (Section: Method 4)
echo To troubleshoot 403 errors, see: TROUBLESHOOTING_403.md
echo.
echo ========================================================================
echo.

pause

