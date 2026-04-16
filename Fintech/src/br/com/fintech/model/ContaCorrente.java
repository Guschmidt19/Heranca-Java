package br.com.fintech.model;

public class ContaCorrente extends Conta {
    private double limiteChequeEspecial;

    public ContaCorrente(String numero, double saldo, Cliente titular, double limiteChequeEspecial) {
        super(numero, saldo, titular);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double getLimiteChequeEspecial() { return limiteChequeEspecial; }
    public void setLimiteChequeEspecial(double limiteChequeEspecial) { this.limiteChequeEspecial = limiteChequeEspecial; }

    public void usarChequeEspecial(double valor) {
        System.out.println("Executando: usarChequeEspecial() -> Tentativa de usar R$" + valor + " do limite de R$" + limiteChequeEspecial);
    }
}
