@echo off
setlocal

if not exist "bin" mkdir bin

javac -d bin ^
 src\co\edu\poli\gestionagricola\modelo\Producto.java ^
 src\co\edu\poli\gestionagricola\servicios\OperacionCRUD.java ^
 src\co\edu\poli\gestionagricola\servicios\OperacionArchivo.java ^
 src\co\edu\poli\gestionagricola\servicios\ImplementacionCRUD.java ^
 src\co\edu\poli\gestionagricola\vista\Principal.java

if errorlevel 1 (
    echo.
    echo La compilacion fallo.
    exit /b 1
)

echo.
echo Compilacion completada correctamente.
