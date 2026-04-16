package br.com.fintech.model;

public class Servico extends ProdutoServico {
    private double duracaoHoras;

    public Servico(int id, String nome, double preco, double duracaoHoras) {
        super(id, nome, preco);
        this.duracaoHoras = duracaoHoras;
    }

    public double getDuracaoHoras() { return duracaoHoras; }
    public void setDuracaoHoras(double duracaoHoras) { this.duracaoHoras = duracaoHoras; }

    public void contratar() {
        System.out.println("Executando: contratar() -> Serviço: " + getNome() + ", Duração: " + duracaoHoras + " horas");
    }
}
