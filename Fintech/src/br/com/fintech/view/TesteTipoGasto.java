package br.com.fintech.view;

import br.com.fintech.model.TipoGasto;

public class TesteTipoGasto {
    public static void main(String[]args ){

        TipoGasto tipogasto = new TipoGasto("Lazer", (1000), "Cartão de crédito");
        System.out.println(tipogasto.getNome());
        System.out.println(tipogasto.getValor());
        System.out.println(tipogasto.formapagamento());
    }
}
