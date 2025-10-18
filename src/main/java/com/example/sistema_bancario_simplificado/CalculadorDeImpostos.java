package com.example.sistema_bancario_simplificado;

public class CalculadorDeImpostos {

    public void calcularEExibir(Tributavel t) {
        double imposto = t.getValorImposto();
        System.out.printf("  [IMPOSTO] Objeto do tipo %s. Imposto a ser pago: R$ %.2f\n",
                t.getClass().getSimpleName(), imposto);
    }
}
