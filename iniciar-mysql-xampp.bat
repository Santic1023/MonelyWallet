@echo off
echo ========================================
echo Iniciando MySQL desde XAMPP
echo ========================================
echo.

REM Buscar XAMPP en ubicaciones comunes
set XAMPP_PATH=

if exist "C:\xampp\mysql\bin\mysqld.exe" (
    set XAMPP_PATH=C:\xampp
) else if exist "C:\Program Files\xampp\mysql\bin\mysqld.exe" (
    set XAMPP_PATH=C:\Program Files\xampp
) else if exist "C:\Program Files (x86)\xampp\mysql\bin\mysqld.exe" (
    set XAMPP_PATH=C:\Program Files (x86)\xampp
) else (
    echo No se encontro XAMPP en las ubicaciones comunes.
    echo Por favor, inicia MySQL manualmente desde el Panel de Control de XAMPP.
    echo.
    pause
    exit /b 1
)

echo XAMPP encontrado en: %XAMPP_PATH%
echo.
echo Iniciando MySQL...
echo.

REM Intentar iniciar MySQL como servicio
net start MySQL 2>nul
if %errorlevel% equ 0 (
    echo MySQL iniciado exitosamente como servicio.
) else (
    echo Intentando iniciar MySQL manualmente...
    start "" "%XAMPP_PATH%\mysql_start.bat"
    timeout /t 3 /nobreak >nul
)

echo.
echo Verificando si MySQL esta corriendo...
timeout /t 2 /nobreak >nul

REM Probar conexion
echo.
echo ========================================
echo Probando conexion...
echo ========================================
echo.

java -cp "lib\mysql-connector-j-9.5.0.jar;out" Main

pause

