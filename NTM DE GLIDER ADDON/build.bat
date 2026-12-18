@echo off
chcp 65001 >nul
cd /d "%~dp0"

call gradlew.bat clean
call cls
call gradlew.bat build

if %errorlevel% neq 0 (
    echo.
    echo ============================
    echo КАПУТ, компиляция не удалась
    echo ============================
    pause
)
exit