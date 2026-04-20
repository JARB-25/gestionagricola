@echo off
setlocal

call "%~dp0build.bat"
if errorlevel 1 exit /b 1

java -cp "bin" co.edu.poli.gestionagricola.vista.Principal
