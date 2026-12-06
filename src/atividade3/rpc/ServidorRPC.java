package atividade3.rpc;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

/** Servidor de um RPC simples: recebe nome do método e argumentos serializados. */
public class ServidorRPC {
    public static final int PORTA_PADRAO = 5001;
    private static final Object SERVICO = new ServicoCalculadora();
    private static final Map<String, Method> METODOS = registrarMetodos();

    private static Map<String, Method> registrarMetodos() {
        Map<String, Method> metodos = new HashMap<>();
        for (Method metodo : CalculadoraRPC.class.getMethods()) {
            metodos.put(metodo.getName(), metodo);
        }
        return metodos;
    }

    public static void main(String[] args) throws IOException {
        int porta = args.length > 0 ? Integer.parseInt(args[0]) : PORTA_PADRAO;
        try (ServerSocket servidor = new ServerSocket(porta)) {
            System.out.println("[RPC] Servidor iniciado na porta " + porta);
            System.out.println("Serviços registrados: " + METODOS.keySet());
            System.out.println("Aguardando chamadas remotas... (Ctrl+C para encerrar)");
            while (true) {
                Socket cliente = servidor.accept();
                Thread thread = new Thread(() -> atender(cliente));
                thread.setDaemon(true);
                thread.start();
            }
        }
    }

    private static void atender(Socket socket) {
        try (socket;
             ObjectOutputStream saida = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream())) {
            while (true) {
                Object objeto = entrada.readObject();
                if (!(objeto instanceof RpcRequest requisicao)) {
                    saida.writeObject(RpcResponse.falha("Requisição RPC inválida."));
                    saida.flush();
                    continue;
                }
                RpcResponse resposta = invocar(requisicao);
                saida.writeObject(resposta);
                saida.flush();
                saida.reset();
            }
        } catch (EOFException e) {
            // O cliente encerrou normalmente a conexão após a chamada.
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Conexão RPC encerrada: " + e.getMessage());
        }
    }

    private static RpcResponse invocar(RpcRequest requisicao) {
        Method metodo = METODOS.get(requisicao.getMetodo());
        if (metodo == null) {
            return RpcResponse.falha("Método remoto não registrado: " + requisicao.getMetodo());
        }
        try {
            Object resultado = metodo.invoke(SERVICO, requisicao.getArgumentos());
            return RpcResponse.sucesso(resultado);
        } catch (IllegalAccessException e) {
            return RpcResponse.falha("Não foi possível acessar o método remoto.");
        } catch (InvocationTargetException e) {
            Throwable causa = e.getCause();
            return RpcResponse.falha(causa == null ? "Falha na execução remota." : causa.getMessage());
        } catch (IllegalArgumentException e) {
            return RpcResponse.falha("Parâmetros inválidos para o método solicitado.");
        }
    }
}
