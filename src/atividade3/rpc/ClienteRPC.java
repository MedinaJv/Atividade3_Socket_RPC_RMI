package atividade3.rpc;

import atividade3.comum.MenuCalculadora;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.Socket;

/** Cliente RPC; um proxy transforma chamadas Java em requisições remotas. */
public class ClienteRPC {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int porta = args.length > 1 ? Integer.parseInt(args[1]) : ServidorRPC.PORTA_PADRAO;
        CalculadoraRPC calculadora = criarProxy(host, porta);

        System.out.println("Proxy RPC configurado para " + host + ":" + porta);
        MenuCalculadora.executar("CALCULADORA DISTRIBUÍDA - RPC", (opcao, a, b) -> {
            return switch (opcao) {
                case 1 -> calculadora.somar(a, b);
                case 2 -> calculadora.subtrair(a, b);
                case 3 -> calculadora.multiplicar(a, b);
                case 4 -> calculadora.dividir(a, b);
                default -> throw new IllegalArgumentException("Opção inválida.");
            };
        });
    }

    private static CalculadoraRPC criarProxy(String host, int porta) {
        InvocationHandler manipulador = (Object proxy, Method metodo, Object[] argumentos) -> {
            if (metodo.getDeclaringClass() == Object.class) {
                return switch (metodo.getName()) {
                    case "toString" -> "ProxyCalculadoraRPC(" + host + ":" + porta + ")";
                    case "hashCode" -> System.identityHashCode(proxy);
                    case "equals" -> proxy == argumentos[0];
                    default -> null;
                };
            }
            return invocarRemotamente(host, porta, metodo.getName(), argumentos);
        };
        return (CalculadoraRPC) Proxy.newProxyInstance(
                CalculadoraRPC.class.getClassLoader(),
                new Class<?>[]{CalculadoraRPC.class},
                manipulador);
    }

    private static double invocarRemotamente(String host, int porta, String metodo, Object[] argumentos) throws Exception {
        try (Socket socket = new Socket(host, porta);
             ObjectOutputStream saida = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream())) {
            saida.writeObject(new RpcRequest(metodo, argumentos));
            saida.flush();
            Object objeto = entrada.readObject();
            if (!(objeto instanceof RpcResponse resposta)) {
                throw new IOException("Resposta RPC inválida.");
            }
            if (resposta.ocorreuErro()) {
                throw new IOException(resposta.getErro());
            }
            return ((Number) resposta.getResultado()).doubleValue();
        }
    }
}
