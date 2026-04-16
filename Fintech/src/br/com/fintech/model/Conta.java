package br.com.fintech.model;

public class Conta {
    private String numero;
    private double saldo;
    private Cliente titular;

    public Conta(String numero, double saldo, Cliente titular) {
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public double getSaldo() { return saldo; }
    protected void setSaldo(double saldo) { this.saldo = saldo; }

    public Cliente getTitular() { return titular; }
    public void setTitular(Cliente titular) { this.titular = titular; }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Executando: depositar() -> Depósito de R$" + valor + ". Saldo atual: R$" + saldo);
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Executando: sacar() -> Saque de R$" + valor + ". Saldo atual: R$" + saldo);
        } else {
            System.out.println("Executando: sacar() -> Saldo insuficiente ou valor inválido.");
        }
    }

    public void consultarSaldo() {
        System.out.println("Executando: consultarSaldo() -> Conta " + numero + ", Saldo: R$" + saldo);
    }
}
