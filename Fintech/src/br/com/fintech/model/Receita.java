package br.com.fintech.model;

public class Receita extends Lancamento {

    public Receita() {
        super();
    }

    public Receita(String descricao, double valor) {
        super(descricao, valor);
    }

    @Override
    public int getSinal() {
        return 1;
    }
}
