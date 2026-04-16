package br.com.fintech.view;

import br.com.fintech.model.CalculadoraFinanceira;
import br.com.fintech.model.Despesa;
import br.com.fintech.model.ProdutoServico;
import br.com.fintech.model.Receita;

import java.util.Scanner;

public class TesteCalculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CalculadoraFinanceira cal = new CalculadoraFinanceira();
        int op;

        do {
            System.out.println("Selecione a opção desejada");
            System.out.println("1) Adicionar Receita");
            System.out.println("2) Adicionar Despesa");
            System.out.println("3) Mostrar totais");
            System.out.println("0) Sair");
            System.out.println("Escolha: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op){
                case 1:
                    System.out.print("Descrição da receita: ");
                    String descR = sc.nextLine();
                    System.out.print("Valor: ");
                    double valorR = sc.nextDouble();
                    sc.nextLine();

                    Receita r = new Receita(descR, valorR);
                    cal.adicionar(r);
                    System.out.println("Receita adicionada!");
                    break;
                case 2:
                    System.out.print("Descricção da despesa: ");
                    String descD = sc.nextLine();
                    System.out.print("Valor: ");
                    double valorD = sc.nextDouble();
                    sc.nextLine();

                    Despesa d = new Despesa(descD, valorD);
                    cal.adicionar(d);
                    System.out.println("Despesa adicionada");
                    break;
                case 3:
                    System.out.println("O total das receitas é: R$" + cal.totalReceitas());
                    System.out.println("O total das despesas é: RS" + cal.totalDespesas());
                    System.out.println("O saldo total é: R$" + cal.saldo());
                    break;
            }

        } while(op != 0);
    }

    public static class Teste {
        public static void main(String[]args ){

            ProdutoServico.TipoGasto tipogasto = new ProdutoServico.TipoGasto("Lazer", (1000), "Cartão de crédito");
            System.out.println(tipogasto.getNome());
            System.out.println(tipogasto.getValor());
            System.out.println(tipogasto.formapagamento());
        }
    }
}