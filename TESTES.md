# Registro dos testes de integração

Ambiente: OpenJDK 21, execução local em processos separados (`localhost`). Os servidores foram iniciados em um terminal e os clientes em outro processo.

## Compilação

Comando executado: `./compilar.sh`.

Resultado: compilação concluída sem erros. O mesmo projeto inclui `compilar.bat` para Windows.

## Operações funcionais

Os mesmos casos foram executados nas três versões (Socket, RPC e RMI):
RESULTADOS DOS TESTES FUNCIONAIS

As três implementações foram executadas com sucesso.

SOCKET TCP:
- Soma: 10 + 5 = 15
- Subtração: 10 - 5 = 5
- Multiplicação: 10 * 5 = 50
- Divisão: 10 / 5 = 2
- Divisão por zero: erro tratado.

RPC:
- Soma: 10 + 5 = 15
- Subtração: 10 - 5 = 5
- Multiplicação: 10 * 5 = 50
- Divisão: 10 / 5 = 2
- Divisão por zero: erro tratado.

JAVA RMI:
- Soma: 10 + 5 = 15
- Subtração: 10 - 5 = 5
- Multiplicação: 10 * 5 = 50
- Divisão: 10 / 5 = 2
- Divisão por zero: erro tratado.

CONCLUSAO:
As três implementações apresentaram os resultados
esperados durante os testes funcionais.

Resultado: todos os casos funcionaram nas três implementações.

## Teste com porta alternativa (Socket TCP)

O servidor Socket foi iniciado na porta `5055` e o cliente foi conectado usando `localhost 5055`. Entrada: `7 + 8`. Resultado observado: `15.0`. Isso confirma que a porta pode ser configurada e que cliente e servidor se comunicam com a porta informada.

## Portas padrão

- Socket TCP: `5000`.
- RPC simples: `5001`.
- Java RMI Registry: `1099`.
- Objeto remoto RMI: `1100`.

## Limite do teste

Os testes foram executados em processos separados no mesmo computador, usando `localhost`. A versão Socket também foi testada em porta alternativa. Não foi realizado teste entre computadores físicos distintos, pois isso depende da disponibilidade de outra máquina e da configuração da rede/firewall.
