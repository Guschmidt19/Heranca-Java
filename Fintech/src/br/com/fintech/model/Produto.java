package br.com.fintech.model;

public class Produto extends ProdutoServico {
    private int garantiaMeses;

    public Produto(int id, String nome, double preco, int garantiaMeses) {
        super(id, nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() { return garantiaMeses; }
    public void setGarantiaMeses(int garantiaMeses) { this.garantiaMeses = garantiaMeses; }

    public void aplicarGarantia() {
        System.out.println("Executando: aplicarGarantia() -> Produto: " + getNome() + ", Garantia: " + garantiaMeses + " meses");
    }
}
