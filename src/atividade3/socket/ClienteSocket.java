package atividade3.socket;

import atividade3.comum.MenuCalculadora;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.PrintWriter;
import java.net.Socket;

/** Cliente interativo da versão Socket. */
public class ClienteSocket {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int porta = args.length > 1 ? Integer.parseInt(args[1]) : ServidorSocket.PORTA_PADRAO;

        try (Socket socket = new Socket(host, porta);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter saida = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8)) {
            System.out.println("Conectado ao servidor Socket em " + host + ":" + porta);
            MenuCalculadora.executar("CALCULADORA DISTRIBUÍDA - SOCKET TCP", (opcao, a, b) -> {
                String requisicao = MenuCalculadora.nomeOperacao(opcao).toUpperCase() + ";" + a + ";" + b;
                saida.println(requisicao);
                String resposta = entrada.readLine();
                if (resposta == null) {
                    throw new IOException("O servidor encerrou a conexão.");
                }
                String[] partes = resposta.split(";", 2);
                if (partes[0].equals("OK") && partes.length == 2) {
                    return Double.parseDouble(partes[1]);
                }
                throw new IOException(partes.length > 1 ? partes[1] : "Resposta inválida do servidor.");
            });
            saida.println("SAIR");
        } catch (IOException e) {
            System.err.println("Não foi possível comunicar com o servidor: " + e.getMessage());
            System.err.println("Verifique se o ServidorSocket está em execução e se host/porta estão corretos.");
        }
    }
}
