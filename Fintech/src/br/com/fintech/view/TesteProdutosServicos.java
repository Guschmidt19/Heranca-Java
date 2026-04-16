package br.com.fintech.view;

import br.com.fintech.model.*;

public class TesteProdutosServicos {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Rodrigo", "123.456.789-00", "rodrigo@email.com", "1199999-9999");
        cliente.exibirDados();
        cliente.atualizarCadastro();

        ContaCorrente cc = new ContaCorrente("001-CC", 1000.0, cliente, 500.0);
        cc.consultarSaldo();
        cc.depositar(200.0);
        cc.sacar(50.0);
        cc.usarChequeEspecial(100.0);

        ContaPoupanca cp = new ContaPoupanca("002-CP", 500.0, cliente, 3.0);
        cp.consultarSaldo();
        cp.aplicarRendimentoMensal();

        Produto prod = new Produto(1, "Cartão Black", 499.90, 12);
        prod.exibir();
        prod.aplicarGarantia();

        Servico serv = new Servico(2, "Consultoria Financeira", 199.90, 1.5);
        serv.exibir();
        serv.contratar();

        Catalogo catalogo = new Catalogo();
        catalogo.adicionarItem(prod);
        catalogo.adicionarItem(serv);
        catalogo.listarTodos();
    }
}
