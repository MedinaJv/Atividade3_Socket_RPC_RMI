# Registro dos testes de integração

Ambiente: OpenJDK 21, execução local em processos separados (`localhost`). Os servidores foram iniciados em um terminal e os clientes em outro processo.

## Compilação

Comando executado: `./compilar.sh`.

Resultado: compilação concluída sem erros. O mesmo projeto inclui `compilar.bat` para Windows.

## Operações funcionais

Os mesmos casos foram executados nas três versões (Socket, RPC e RMI):

| Operação | Entrada | Resultado esperado | Resultado observado |
|---|---:|---:|---:|
| Soma | 10 e 5 | 15 | 15.0 |
| Subtração | 10 e 5 | 5 | 5.0 |
| Multiplicação | 10 e 5 | 50 | 50.0 |
| Divisão | 10 e 5 | 2 | 2.0 |
| Divisão por zero | 10 e 0 | Mensagem de erro | "Não é possível dividir por zero." |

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
