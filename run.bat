@echo off
echo =======================================================
echo Starting Nexus Expense Tracker...
echo =======================================================
echo.
echo The application will start shortly. Once it's running,
echo keep this window open and go to http://localhost:8080 in your browser.
echo.
call mvnw.cmd spring-boot:run
pause
