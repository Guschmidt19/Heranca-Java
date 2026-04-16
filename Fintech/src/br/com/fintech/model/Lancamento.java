package br.com.fintech.model;

public abstract class Lancamento {
    private String descricao;
    private double valor;

    public Lancamento(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public Lancamento() {
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public abstract int getSinal();

    public double getValorEfetivo() {
        return valor * getSinal();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                " {descricao='" + descricao + "', valor=" + valor + "}";
    }

}
