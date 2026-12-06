package atividade3.rmi;

import atividade3.comum.MenuCalculadora;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/** Cliente que localiza o objeto no Registry e invoca métodos remotos. */
public class ClienteRMI {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int porta = args.length > 1 ? Integer.parseInt(args[1]) : ServidorRMI.PORTA_PADRAO;
        try {
            Registry registro = LocateRegistry.getRegistry(host, porta);
            CalculadoraRemota calculadora = (CalculadoraRemota) registro.lookup(ServidorRMI.NOME_SERVICO);
            System.out.println("Objeto remoto localizado em " + host + ":" + porta);
            MenuCalculadora.executar("CALCULADORA DISTRIBUÍDA - JAVA RMI", (opcao, a, b) -> {
                return switch (opcao) {
                    case 1 -> calculadora.somar(a, b);
                    case 2 -> calculadora.subtrair(a, b);
                    case 3 -> calculadora.multiplicar(a, b);
                    case 4 -> calculadora.dividir(a, b);
                    default -> throw new IllegalArgumentException("Opção inválida.");
                };
            });
        } catch (Exception e) {
            System.err.println("Não foi possível acessar o serviço RMI: " + e.getMessage());
            System.err.println("Verifique se o ServidorRMI está em execução e se host/porta estão corretos.");
        }
    }
}
