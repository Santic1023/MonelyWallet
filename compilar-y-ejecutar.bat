@echo off
echo ========================================
echo Compilando y Ejecutando Aplicacion
echo ========================================
echo.

REM Verificar que existe el driver de MySQL
if not exist "lib\mysql-connector-j-9.5.0.jar" (
    echo ERROR: No se encontro el driver de MySQL
    echo.
    echo Por favor:
    echo 1. Descarga mysql-connector-java-8.0.33.jar desde:
    echo    https://dev.mysql.com/downloads/connector/j/
    echo 2. Crea una carpeta 'lib' en el proyecto
    echo 3. Guarda el archivo JAR en esa carpeta
    echo.
    pause
    exit /b 1
)

REM Crear carpeta out si no existe
if not exist "out" mkdir out

REM Compilar solo los archivos de la aplicacion de finanzas
echo [1/2] Compilando archivos Java...
javac -cp "lib\mysql-connector-j-9.5.0.jar;src" -d out src\Main.java src\modelo\*.java src\dao\*.java src\util\*.java src\vista\*.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR al compilar. Verifica los errores arriba.
    pause
    exit /b 1
)

echo [2/2] Compilacion exitosa!
echo.
echo ========================================
echo Iniciando aplicacion...
echo ========================================
echo.

REM Ejecutar
java -cp "lib\mysql-connector-j-9.5.0.jar;out" Main

pause

