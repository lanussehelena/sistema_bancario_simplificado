package com.example.sistema_bancario_simplificado;

public class Main {

    public static void main(String[] args) {

        System.out.println("--- 1. CRIAÇÃO E COMPOSIÇÃO ---");

        ContaCorrente cc = new ContaCorrente(1, 1001, 500.00);
        ContaPoupanca cp = new ContaPoupanca(1, 2002, 1000.00);

        Cliente titular = new Cliente("Joaquim da Silva", "123.456.789-00");
        titular.adicionarConta(cc);
        titular.adicionarConta(cp);
        titular.listarContas();

        System.out.println("\n--- 2. POLIMORFISMO E ENCAPSULAMENTO ---");

        System.out.println("\n-> Saque na Conta Corrente (CC 1001)");
        cc.sacar(100.00);

        System.out.println("\n-> Saque na Conta Poupança (CP 2002)");
        cp.sacar(50.00);

        System.out.println("\n-> Transferência CC (Saldo R$399.50) -> CP (Saldo R$950.00)");
        cc.transferir(100.00, cp);

        titular.listarContas();

        System.out.println("\n--- 3. INTERFACE (TRIBUTAVEL) ---");
        CalculadorDeImpostos calc = new CalculadorDeImpostos();

        System.out.println("\n-> Calculando imposto da Conta Corrente (CC 1001)");
        calc.calcularEExibir(cc);
    }
}
