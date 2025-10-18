package com.example.sistema_bancario_simplificado;

public abstract class Conta {

    private int agencia;
    private int numero;
    private double saldo;

     public Conta(int agencia, int numero, double saldoInicial) {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumero() {
        return numero;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("  [DEPOSITO] R$ %.2f na Conta %d. Saldo atual: R$ %.2f\n", valor, this.numero, this.saldo);
        }
    }

    public void sacar(double valor) {
        if (this.saldo >= valor && valor > 0) {
            this.saldo -= valor;
            System.out.printf("  [SAQUE] R$ %.2f da Conta %d. Saldo atual: R$ %.2f\n", valor, this.numero, this.saldo);
        } else {
            System.out.printf("  [SAQUE] ERRO: Saldo insuficiente na Conta %d. Saldo: R$ %.2f\n", this.numero, this.saldo);
        }
    }


    public boolean transferir(double valor, Conta destino) {
        if (this.saldo >= valor && valor > 0) {
            this.sacar(valor); // Usa o método sacar (polimórfico)
            destino.depositar(valor);
            System.out.printf("  [TRANSFERENCIA] Sucesso! R$ %.2f da Conta %d para Conta %d.\n", valor, this.numero, destino.getNumero());
            return true;
        } else {
            System.out.println("  [TRANSFERENCIA] ERRO: Saldo insuficiente para transferir.");
            return false;
        }
    }
}
