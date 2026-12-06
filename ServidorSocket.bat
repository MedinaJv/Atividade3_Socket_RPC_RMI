@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist out\atividade3${sub}${cls}.class call compilar.bat
java -cp out atividade3.socket.ServidorSocket %*
