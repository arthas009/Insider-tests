@echo off
echo ========================================
echo Testing JMeter CLI vs GUI
echo ========================================
echo.
echo This will show that BOTH get 403 errors
echo because the issue is the HTTP client,
echo not whether you use GUI or CLI.
echo.
echo ========================================
echo.

REM Check if JMeter is installed
where jmeter >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] JMeter is not in PATH
    echo.
    echo To test JMeter CLI, you need to:
    echo 1. Download JMeter from https://jmeter.apache.org/
    echo 2. Extract it to C:\apache-jmeter-5.6.3
    echo 3. Add C:\apache-jmeter-5.6.3\bin to PATH
    echo.
    echo But honestly, it won't help with 403 errors.
    echo The Java program works better!
    echo.
    pause
    exit /b 1
)

echo [INFO] Running JMeter in CLI mode...
echo.

REM Run JMeter in CLI mode
jmeter -n -t N11SearchLoadTest.jmx -l results\cli-results.jtl -e -o results\cli-report

echo.
echo ========================================
echo Results:
echo ========================================
echo Check results\cli-results.jtl
echo You'll see 403 errors just like in GUI!
echo.
echo Why? Because CLI and GUI use the same
echo Apache HttpClient library that Cloudflare
echo detects and blocks.
echo.
echo ========================================
echo Recommendation:
echo ========================================
echo Use the Java program instead:
echo   run_test.bat
echo   Choose option 1
echo   Get 200 success codes!
echo ========================================
echo.

pause

