
@echo off
chcp 65001 >nul
setlocal

cd /d "%~dp0"

if not exist "out" mkdir "out"

echo.
echo ==========================================
echo      ATIVIDADE 3 - COMPILACAO JAVA
echo ==========================================
echo.
echo Compilando arquivos Java...
echo.

javac -encoding UTF-8 -d "out" -sourcepath "src" ^
 "src\atividade3\comum\MenuCalculadora.java" ^
 "src\atividade3\comum\Operacoes.java" ^
 "src\atividade3\rmi\CalculadoraRemota.java" ^
 "src\atividade3\rmi\CalculadoraRemotaImpl.java" ^
 "src\atividade3\rmi\ClienteRMI.java" ^
 "src\atividade3\rmi\ServidorRMI.java" ^
 "src\atividade3\rpc\CalculadoraRPC.java" ^
 "src\atividade3\rpc\ClienteRPC.java" ^
 "src\atividade3\rpc\RpcRequest.java" ^
 "src\atividade3\rpc\RpcResponse.java" ^
 "src\atividade3\rpc\ServicoCalculadora.java" ^
 "src\atividade3\rpc\ServidorRPC.java" ^
 "src\atividade3\socket\ClienteSocket.java" ^
 "src\atividade3\socket\ServidorSocket.java"

if errorlevel 1 (
    echo.
    echo ERRO: falha na compilacao.
    exit /b 1
)

echo.
echo ==========================================
echo      COMPILACAO CONCLUIDA COM SUCESSO!
echo ==========================================
echo Arquivos gerados na pasta out\

endlocal
