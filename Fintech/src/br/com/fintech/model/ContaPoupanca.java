package br.com.fintech.model;

public class ContaPoupanca extends Conta {
    private double rendimentoAnual;

    public ContaPoupanca(String numero, double saldo, Cliente titular, double rendimentoAnual) {
        super(numero, saldo, titular);
        this.rendimentoAnual = rendimentoAnual;
    }

    public double getRendimentoAnual() { return rendimentoAnual; }
    public void setRendimentoAnual(double rendimentoAnual) { this.rendimentoAnual = rendimentoAnual; }

    public void aplicarRendimentoMensal() {
        double mensal = (getSaldo() * (rendimentoAnual / 100.0)) / 12.0;
        setSaldo(getSaldo() + mensal);
        System.out.println("Executando: aplicarRendimentoMensal() -> Rendimento de R$" + mensal + ". Novo saldo: R$" + getSaldo());
    }
}
