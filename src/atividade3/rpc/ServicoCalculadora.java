package atividade3.rpc;

import atividade3.comum.Operacoes;

/** Implementação dos métodos que o servidor RPC disponibiliza aos clientes. */
public class ServicoCalculadora implements CalculadoraRPC {
    @Override public double somar(double a, double b) { return Operacoes.somar(a, b); }
    @Override public double subtrair(double a, double b) { return Operacoes.subtrair(a, b); }
    @Override public double multiplicar(double a, double b) { return Operacoes.multiplicar(a, b); }
    @Override public double dividir(double a, double b) { return Operacoes.dividir(a, b); }
}
