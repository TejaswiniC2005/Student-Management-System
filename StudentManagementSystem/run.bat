@echo off
cd /d "%~dp0"

echo Compiling backend Java files...
javac -cp "lib\spark-core-2.9.4.jar;lib\gson-2.10.1.jar" -d . -sourcepath backend backend\Main.java

IF %ERRORLEVEL% NEQ 0 (
    echo Compilation failed. Fix errors and try again.
    pause
    exit /b %ERRORLEVEL%
)

echo Running the server...
java -cp ".;lib\spark-core-2.9.4.jar;lib\gson-2.10.1.jar" backend.Main

echo Server stopped. Press any key to exit.
pause
