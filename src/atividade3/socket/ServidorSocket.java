package atividade3.socket;

import atividade3.comum.MenuCalculadora;
import atividade3.comum.Operacoes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/** Servidor da calculadora usando comunicação TCP por mensagens de texto. */
public class ServidorSocket {
    public static final int PORTA_PADRAO = 5000;

    public static void main(String[] args) throws IOException {
        int porta = args.length > 0 ? Integer.parseInt(args[0]) : PORTA_PADRAO;
        try (ServerSocket servidor = new ServerSocket(porta)) {
            System.out.println("[Socket] Servidor iniciado na porta " + porta);
            System.out.println("Aguardando clientes... (Ctrl+C para encerrar)");
            while (true) {
                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado: " + cliente.getInetAddress());
                Thread thread = new Thread(() -> atender(cliente));
                thread.setDaemon(true);
                thread.start();
            }
        }
    }

    private static void atender(Socket socket) {
        try (socket;
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter saida = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8)) {
            String mensagem;
            while ((mensagem = entrada.readLine()) != null) {
                if (mensagem.equalsIgnoreCase("SAIR")) {
                    break;
                }
                saida.println(processar(mensagem));
            }
        } catch (IOException e) {
            System.out.println("Conexão encerrada: " + e.getMessage());
        }
    }

    private static String processar(String mensagem) {
        try {
            String[] partes = mensagem.split(";", -1);
            if (partes.length != 3) {
                throw new IllegalArgumentException("Formato esperado: OPERACAO;VALOR1;VALOR2");
            }
            String operacao = partes[0].trim().toUpperCase();
            double a = Double.parseDouble(partes[1].trim());
            double b = Double.parseDouble(partes[2].trim());
            double resultado = switch (operacao) {
                case "SOMAR" -> Operacoes.somar(a, b);
                case "SUBTRAIR" -> Operacoes.subtrair(a, b);
                case "MULTIPLICAR" -> Operacoes.multiplicar(a, b);
                case "DIVIDIR" -> Operacoes.dividir(a, b);
                default -> throw new IllegalArgumentException("Operação desconhecida: " + operacao);
            };
            return "OK;" + resultado;
        } catch (RuntimeException e) {
            String erro = e.getMessage() == null ? "Erro ao processar solicitação." : e.getMessage();
            return "ERRO;" + erro.replace(';', ',');
        }
    }
}
