package br.com.fintech.model;

public class Cliente extends Pessoa {
    private String telefone;

    public Cliente(String nome, String cpf, String email, String telefone) {
        super(nome, cpf, email);
        this.telefone = telefone;
    }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public void atualizarCadastro() {
        System.out.println("Executando: atualizarCadastro() -> Cliente: " + getNome());
    }
}
