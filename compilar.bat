@echo off
echo ========================================
echo Compilando aplicacion de Finanzas
echo ========================================
echo.

REM Verificar que existe el driver de MySQL
if not exist "lib\mysql-connector-j-9.5.0.jar" (
    echo ERROR: No se encontro el driver de MySQL
    echo Por favor, descarga mysql-connector-java-8.0.33.jar
    echo y guardalo en la carpeta 'lib'
    echo.
    echo Descargar desde: https://dev.mysql.com/downloads/connector/j/
    pause
    exit /b 1
)

REM Crear carpeta out si no existe
if not exist "out" mkdir out

REM Compilar
echo Compilando archivos Java...
javac -cp "lib\mysql-connector-j-9.5.0.jar;src" -d out src\Main.java src\modelo\*.java src\dao\*.java src\util\*.java src\vista\*.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR al compilar. Verifica los errores arriba.
    pause
    exit /b 1
)

echo.
echo ========================================
echo Compilacion exitosa!
echo ========================================
echo.
pause

