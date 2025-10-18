package com.example.sistema_bancario_simplificado;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nome;
    private String cpf;

    private List<Conta> contas;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.contas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarConta(Conta conta) {
        this.contas.add(conta);
    }

    public void listarContas() {
        System.out.println("\nContas do Cliente " + this.nome + ":");
        for (Conta c : contas) {
            String tipo = (c instanceof ContaCorrente) ? "Corrente" : "Poupança";
            System.out.printf(" - Conta %d (%s). Saldo: R$ %.2f\n", c.getNumero(), tipo, c.getSaldo());
        }
    }

}
