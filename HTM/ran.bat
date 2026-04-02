@echo off
javac -cp ".;lib/h2-2.4.240.jar" -d bin src/Main.java src/T.java
if %errorlevel% neq 0 exit /b %errorlevel%

java -cp "lib/h2-2.4.240.jar" src/Main.java
