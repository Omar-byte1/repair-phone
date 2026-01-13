@echo off
echo Building and Deploying to Tomcat...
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

REM Build the WAR file
echo Building WAR file...
call mvnw.cmd clean package -DskipTests

if %errorlevel% neq 0 (
    echo ERROR: Build failed!
    pause
    exit /b 1
)

echo.
echo Build successful! WAR file created in target folder.
echo.
echo Please follow these steps to deploy to Tomcat:
echo 1. Copy the file: target\repair-phone-1.0-SNAPSHOT.war
echo 2. Paste it into your Tomcat webapps folder
echo 3. Start Tomcat server
echo.
echo After deployment, access the application at:
echo http://localhost:8080/repair-phone
echo.
pause 