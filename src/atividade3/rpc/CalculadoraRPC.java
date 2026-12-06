package atividade3.rpc;

/** Contrato de funções disponibilizadas remotamente pela versão RPC. */
public interface CalculadoraRPC {
    double somar(double a, double b) throws Exception;
    double subtrair(double a, double b) throws Exception;
    double multiplicar(double a, double b) throws Exception;
    double dividir(double a, double b) throws Exception;
}
