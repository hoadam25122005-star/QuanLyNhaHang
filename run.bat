@echo off
chcp 65001 >nul
if exist target\classes rd /s /q target\classes
mkdir target\classes
if exist sources.txt del /f /q sources.txt
for /r src\main\java %%f in (*.java) do @echo %%f>>sources.txt
javac -encoding UTF-8 -cp "C:\Users\HOA\.m2\repository\com\google\code\gson\gson\2.11.0\gson-2.11.0.jar" -sourcepath src\main\java -d target\classes @sources.txt
if %errorlevel% neq 0 exit /b %errorlevel%
java -cp "target\classes;C:\Users\HOA\.m2\repository\com\google\code\gson\gson\2.11.0\gson-2.11.0.jar" RestaurantInventory.Presentation.Main
