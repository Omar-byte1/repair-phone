@echo off
echo Starting Repair Phone Application...
echo.

REM Set Java home
set JAVA_HOME=%~dp0java-1.8.0-openjdk-1.8.0.392-1.b08.redhat.windows.x86_64
set PATH=%JAVA_HOME%\bin;%PATH%

echo Using Java from: %JAVA_HOME%
echo.

REM Check if WAMP is running
echo Checking WAMP server...
curl -s http://localhost/phpmyadmin > nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: WAMP server is not running!
    echo Please start WAMP server and make sure MySQL is running.
    echo.
    pause
    exit /b 1
)

echo WAMP server is running.
echo.

REM Build and run the application
echo Building and starting the application...
call mvnw.cmd clean spring-boot:run

echo.
echo If you see any errors, please let me know.
pause 