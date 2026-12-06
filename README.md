# Atividade 3 - Socket, RPC e RMI

## Aplicação escolhida

Calculadora distribuída cliente-servidor com quatro operações: soma, subtração, multiplicação e divisão. As mesmas operações e regras de negócio são utilizadas nas três versões.

## Requisitos

- JDK 17 ou superior (o projeto foi preparado para Java 21).
- Terminal/Prompt de Comando.
- Não há bibliotecas externas: Socket e serialização são da biblioteca padrão Java; RMI também é nativo do Java.

## Compilar

**Windows:** execute `compilar.bat`.

**Linux/macOS/WSL:** execute `./compilar.sh`.

Ou manualmente:

```bash
javac -encoding UTF-8 -d out $(find src -name '*.java')
```

No Windows, o script `compilar.bat` monta a lista de fontes antes de chamar o `javac`.

## Versão 1 - Sockets TCP

Abra dois terminais na pasta do projeto.

Terminal 1 (servidor):

```bash
java -cp out atividade3.socket.ServidorSocket
```

Terminal 2 (cliente):

```bash
java -cp out atividade3.socket.ClienteSocket
```

Porta padrão: `5000`. Para mudar a porta, informe-a como primeiro argumento do servidor e como segundo argumento do cliente, depois do host. Exemplo: `java -cp out atividade3.socket.ServidorSocket 5100` e `java -cp out atividade3.socket.ClienteSocket localhost 5100`.

O cliente envia mensagens de texto no formato `OPERACAO;VALOR1;VALOR2`. O servidor responde com `OK;RESULTADO` ou `ERRO;MENSAGEM`.

## Versão 2 - RPC simples em Java

Esta versão implementa um mecanismo RPC didático sobre TCP, sem dependência externa. O cliente usa um proxy dinâmico Java; uma chamada como `calculadora.somar(10, 5)` é convertida em um objeto `RpcRequest`, enviado ao servidor por serialização. O servidor consulta o registro de métodos, invoca o método correspondente por reflexão e devolve um `RpcResponse` com o resultado ou erro.

Terminal 1 (servidor):

```bash
java -cp out atividade3.rpc.ServidorRPC
```

Terminal 2 (cliente):

```bash
java -cp out atividade3.rpc.ClienteRPC
```

Porta padrão: `5001`. É possível informar uma porta diferente ao servidor e `host porta` ao cliente.

## Versão 3 - Java RMI

Terminal 1 (servidor):

```bash
java -cp out atividade3.rmi.ServidorRMI
```

Terminal 2 (cliente):

```bash
java -cp out atividade3.rmi.ClienteRMI
```

Porta padrão do RMI Registry: `1099`; porta do objeto remoto: `1100`; nome publicado: `Calculadora`. O servidor cria o Registry programaticamente e registra uma instância de `CalculadoraRemotaImpl`.

Para executar cliente e servidor em máquinas diferentes, informe o IP/nome do servidor no cliente. No servidor, configure o endereço anunciado pelo RMI para que o stub seja alcançável, por exemplo:

```bash
java -Djava.rmi.server.hostname=192.168.0.10 -cp out atividade3.rmi.ServidorRMI
```

Ajuste o IP e libere no firewall as portas TCP `1099` (Registry) e `1100` (objeto remoto).

## Execução no Windows pelos arquivos .bat

Depois de compilar, também é possível iniciar cada classe com os atalhos:

- `ServidorSocket.bat` e `ClienteSocket.bat`
- `ServidorRPC.bat` e `ClienteRPC.bat`
- `ServidorRMI.bat` e `ClienteRMI.bat`

Os atalhos aceitam argumentos adicionais, como host e porta, na mesma ordem descrita acima.

## Estrutura

```text
src/atividade3/
  comum/       Operacoes.java e MenuCalculadora.java
  socket/      ServidorSocket.java e ClienteSocket.java
  rpc/         Contrato, mensagens, serviço, servidor e cliente RPC
  rmi/         Interface remota, implementação, servidor e cliente RMI
```

## Observação sobre a implementação RPC

O enunciado permite RPC simples em C/Java. Para evitar dependências externas e manter a execução reproduzível com o JDK, foi implementado um RPC didático próprio. Ele demonstra explicitamente registro de métodos, chamada remota com parâmetros, execução no servidor e retorno serializado. Ele não pretende substituir frameworks de produção como gRPC.
