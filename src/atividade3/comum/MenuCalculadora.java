package atividade3.comum;

import java.util.Scanner;

/** Menu interativo reutilizado pelos clientes. */
public final class MenuCalculadora {
    private MenuCalculadora() { }

    @FunctionalInterface
    public interface OperacaoRemota {
        double executar(int opcao, double a, double b) throws Exception;
    }

    public static void executar(String titulo, OperacaoRemota operacao) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("\n====================================");
            System.out.println(" " + titulo);
            System.out.println("====================================");
            while (true) {
                System.out.println("\n1 - Somar");
                System.out.println("2 - Subtrair");
                System.out.println("3 - Multiplicar");
                System.out.println("4 - Dividir");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma operação: ");

                String linha = scanner.nextLine().trim();
                int opcao;
                try {
                    opcao = Integer.parseInt(linha);
                } catch (NumberFormatException e) {
                    System.out.println("Opção inválida. Digite um número do menu.");
                    continue;
                }

                if (opcao == 0) {
                    System.out.println("Cliente encerrado.");
                    break;
                }
                if (opcao < 1 || opcao > 4) {
                    System.out.println("Opção inválida.");
                    continue;
                }

                try {
                    double a = lerNumero(scanner, "Digite o primeiro valor: ");
                    double b = lerNumero(scanner, "Digite o segundo valor: ");
                    double resultado = operacao.executar(opcao, a, b);
                    System.out.printf("Resultado: %s%n", resultado);
                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido. Use números, com ponto ou vírgula decimal.");
                } catch (Exception e) {
                    String mensagem = e.getMessage();
                    System.out.println("Erro na operação: " + (mensagem == null ? e.getClass().getSimpleName() : mensagem));
                }
            }
        }
    }

    private static double lerNumero(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }

    public static String nomeOperacao(int opcao) {
        return switch (opcao) {
            case 1 -> "somar";
            case 2 -> "subtrair";
            case 3 -> "multiplicar";
            case 4 -> "dividir";
            default -> throw new IllegalArgumentException("Opção inválida.");
        };
    }
}
