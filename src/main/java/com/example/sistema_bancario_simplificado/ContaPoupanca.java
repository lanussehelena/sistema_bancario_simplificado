package com.example.sistema_bancario_simplificado;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        super.sacar(valor);
    }
}
