package br.com.fintech.model;

public class ProdutoServico {
    private int id;
    private String nome;
    private double preco;

    public ProdutoServico(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public void exibir() {
        System.out.println("Executando: exibir() -> [" + id + "] " + nome + " - R$" + preco);
    }

    public static class Gasto {

        protected Gasto() {
        }

        public String getNome() {
            return "nome genérico";
        }

        public String getValor() {
            return "";
        }
    }

    public static class TipoGasto extends Gasto {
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
}
