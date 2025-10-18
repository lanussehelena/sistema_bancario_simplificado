package com.example.sistema_bancario_simplificado;

public class ContaCorrente extends Conta implements Tributavel {

    private static final double TAXA_SAQUE = 0.50;
    private static final double ALIQUOTA_IMPOSTO = 0.01; // 1%

    public ContaCorrente(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double valorASacar = valor + TAXA_SAQUE;
        if (this.getSaldo() >= valorASacar) {
            super.sacar(valorASacar);
            System.out.printf("  [TAXA CC] Cobrada taxa de R$ %.2f\n", TAXA_SAQUE);
        } else {
            System.out.printf("  [SAQUE CC] ERRO: Saldo insuficiente para saque (R$ %.2f) + taxa (R$ %.2f).\n", valor, TAXA_SAQUE);
        }
    }

    @Override
    public double getValorImposto() {
        return this.getSaldo() * ALIQUOTA_IMPOSTO; // 1% do saldo
    }
}
