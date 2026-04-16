package br.com.fintech.model;

import java.util.ArrayList;
import java.util.List;

public class CalculadoraFinanceira {

    private List<Lancamento> lancamentos;

    public CalculadoraFinanceira() {
        lancamentos = new ArrayList<>();
    }

    public void adicionar(Lancamento lancamento) {
        lancamentos.add(lancamento);
    }

    public double totalReceitas() {
        double total = 0;
        for (Lancamento l : lancamentos) {
            if (l.getSinal() == 1) {
                total += l.getValor();
            }
        }
        return total;
    }

    public double totalDespesas() {
        double total = 0;
        for (Lancamento l : lancamentos) {
            if (l.getSinal() == -1) {
                total += l.getValor();
            }
        }
        return total;
    }

    public double saldo() {
        double total = 0;
        for (Lancamento l : lancamentos) {
            total += l.getValorEfetivo();
        }
        return total;
    }
}
