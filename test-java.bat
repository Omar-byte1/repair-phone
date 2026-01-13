@echo off
echo Testing Java Installation...
echo.

set JAVA_HOME=%~dp0java-1.8.0-openjdk-1.8.0.392-1.b08.redhat.windows.x86_64
set PATH=%JAVA_HOME%\bin;%PATH%

echo Java version:
java -version

echo.
echo Press any key to exit...
pause > nul 