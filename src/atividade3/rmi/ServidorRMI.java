package atividade3.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/** Inicializa o RMI Registry e registra o objeto remoto da calculadora. */
public class ServidorRMI {
    public static final int PORTA_PADRAO = 1099;
    public static final String NOME_SERVICO = "Calculadora";

    public static void main(String[] args) throws Exception {
        int porta = args.length > 0 ? Integer.parseInt(args[0]) : PORTA_PADRAO;
        Registry registro = LocateRegistry.createRegistry(porta);
        CalculadoraRemota calculadora = new CalculadoraRemotaImpl();
        registro.rebind(NOME_SERVICO, calculadora);

        System.out.println("[RMI] RMI Registry iniciado na porta " + porta);
        System.out.println("Objeto remoto registrado com o nome: " + NOME_SERVICO);
        System.out.println("Aguardando invocações... (Ctrl+C para encerrar)");
    }
}
