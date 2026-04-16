package br.com.fintech.model;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<ProdutoServico> itens;

    public Catalogo() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(ProdutoServico item) {
        itens.add(item);
        System.out.println("Executando: adicionarItem() -> Adicionado: " + item.getNome());
    }

    public void listarTodos() {
        System.out.println("Executando: listarTodos() -> Listando catálogo:");
        for (ProdutoServico item : itens) {
            item.exibir();
        }
    }

    public ProdutoServico buscarPorNome(String nome) {
        for (ProdutoServico item : itens) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                return item;
            }
        }
        return null;
    }

    public void mostrarDetalhes(int id) {
        for (ProdutoServico item : itens) {
            if (item.getId() == id) {
                item.exibir();
            }
        }
    }
}
