package atividade3.rmi;

import atividade3.comum.Operacoes;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/** Objeto remoto que implementa as operações da calculadora. */
public class CalculadoraRemotaImpl extends UnicastRemoteObject implements CalculadoraRemota {
    public CalculadoraRemotaImpl() throws RemoteException {
        super(1100);
    }

    @Override public double somar(double a, double b) { return Operacoes.somar(a, b); }
    @Override public double subtrair(double a, double b) { return Operacoes.subtrair(a, b); }
    @Override public double multiplicar(double a, double b) { return Operacoes.multiplicar(a, b); }
    @Override public double dividir(double a, double b) { return Operacoes.dividir(a, b); }
}
