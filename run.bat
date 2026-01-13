@echo off
echo Starting Repair Phone Application...
echo.
echo Make sure WAMP server is running and MySQL is started!
echo.

set JAVA_HOME=%~dp0java-1.8.0-openjdk-1.8.0.392-1.b08.redhat.windows.x86_64
set PATH=%JAVA_HOME%\bin;%PATH%

echo Using Java from: %JAVA_HOME%
echo.
echo Press any key to continue...
pause > nul

call mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--logging.level.root=DEBUG"

cd C:\Users\PC\my-new-project\repairPhone
quick-start.bat 