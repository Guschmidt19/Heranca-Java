package br.com.fintech.model;

public class TipoGasto extends Gasto {
    private String nome;
    private double valor;
    private String payForm;

    public TipoGasto(String nome, double valor, String payForm) {
        this.nome = nome;
        this.valor = valor;
        this.payForm = payForm;
    }

    public String formapagamento() {
        return "Tipo de pagamento:" + payForm;
    }

    @Override
    public String getValor() {
        return "Valor:" + valor;
    }

    @Override
    public String getNome() {
        return "Nome do tipo de gasto:" + nome;
    }
}