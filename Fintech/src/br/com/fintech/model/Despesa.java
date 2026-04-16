package br.com.fintech.model;

public class Despesa extends Lancamento {

    public Despesa() {
        super();
    }

    public Despesa(String descricao, double valor) {
        super(descricao, valor);
    }

    @Override
    public int getSinal() {
        return -1;
    }
}