@echo off
chcp 65001 >nul
title Árboles Binarios de Búsqueda

set BASE=%~dp0
set SRC=%BASE%src
set OUT=%BASE%out

echo Compilando proyecto...
if not exist "%OUT%" mkdir "%OUT%"

javac -encoding UTF-8 -sourcepath "%SRC%" -d "%OUT%" ^
    "%SRC%\exercise1\NumberNode.java" ^
    "%SRC%\exercise1\NumberBST.java" ^
    "%SRC%\exercise2\WordNode.java" ^
    "%SRC%\exercise2\WordBST.java" ^
    "%SRC%\Main.java"

if %ERRORLEVEL% neq 0 (
    echo.
    echo [!] Error de compilacion. Verifique que Java este instalado.
    echo     Descargue Java en: https://adoptium.net
    pause
    exit /b 1
)

echo Compilacion exitosa. Iniciando programa...
echo.
cd /d "%BASE%"
java -cp "%OUT%" Main

pause
