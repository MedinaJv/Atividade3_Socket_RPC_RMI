@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"
if not exist out mkdir out
 dir /s /b src\*.java > fontes.txt
javac -encoding UTF-8 -d out @fontes.txt
if errorlevel 1 (
    echo.
    echo ERRO: falha na compilacao.
    del fontes.txt
    exit /b 1
)
del fontes.txt
echo.
echo Compilacao concluida. Arquivos .class gerados em out\
