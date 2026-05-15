@echo off
REM GlowShop - Quick Start Script for Windows
REM This script compiles and runs the GlowShop application

setlocal enabledelayedexpansion
cd /d "%~dp0"

echo.
echo ╔════════════════════════════════════════╗
echo ║          GLOWSHOP - QUICK START        ║
echo ╚════════════════════════════════════════╝
echo.

REM Check if Java is installed
where java >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ❌ ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or later
    pause
    exit /b 1
)

REM Display Java version
echo ✓ Java found:
java -version 2>&1 | findstr /R "version"
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" (
    echo 📁 Creating bin directory...
    mkdir bin
)

REM Compile the project
echo 🔨 Compiling GlowShop...
javac -d bin -sourcepath src ^
    src\util\UIConstants.java ^
    src\model\Product.java ^
    src\model\Cart.java ^
    src\model\User.java ^
    src\dao\ProductDAO.java ^
    src\dao\UserDAO.java ^
    src\view\*.java ^
    src\Main.java

REM Check if compilation was successful
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Compilation failed!
    echo Please check the error messages above.
    pause
    exit /b 1
)

echo ✓ Compilation successful!
echo.

REM Count compiled classes
for /f %%A in ('dir /s /b bin\*.class 2^>nul ^| find /c /v ""') do set CLASS_COUNT=%%A
echo ✓ Compiled %CLASS_COUNT% classes
echo.

REM Run the application
echo 🚀 Launching GlowShop...
echo.
echo ═══════════════════════════════════════════════════
echo      DEMO CREDENTIALS
echo ═══════════════════════════════════════════════════
echo   Customer Login:
echo     Username: user
echo     Password: 1234
echo.
echo   Admin Login:
echo     Username: admin
echo     Password: admin123
echo ═══════════════════════════════════════════════════
echo.

java -cp bin Main

pause
