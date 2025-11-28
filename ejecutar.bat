@echo off
echo ========================================
echo Ejecutando aplicacion de Finanzas
echo ========================================
echo.

REM Verificar que existe el driver de MySQL
if not exist "lib\mysql-connector-j-9.5.0.jar" (
    echo ERROR: No se encontro el driver de MySQL
    echo Por favor, descarga mysql-connector-java-8.0.33.jar
    echo y guardalo en la carpeta 'lib'
    pause
    exit /b 1
)

REM Verificar que los archivos compilados existen
if not exist "out\Main.class" (
    echo ERROR: No se encontraron archivos compilados
    echo Por favor, ejecuta primero compilar.bat
    pause
    exit /b 1
)

REM Ejecutar
echo Iniciando aplicacion...
echo.
java -cp "lib\mysql-connector-j-9.5.0.jar;out" Main

if %errorlevel% neq 0 (
    echo.
    echo ERROR al ejecutar. Verifica los errores arriba.
    pause
    exit /b 1
)

pause

