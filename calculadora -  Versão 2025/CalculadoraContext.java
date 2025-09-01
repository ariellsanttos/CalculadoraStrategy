package com.calculadora;

public class CalculadoraContext {
    private Operacao operacao;

    public void setOperacao(Operacao operacao) {
        this.operacao = operacao;
    }

    public double executarOperacao(double numero1, double numero2) {
        if (operacao == null) {
            throw new IllegalStateException("nenhuma operação foi definida.");
        }
        return  operacao.executar(numero1, numero2);
    }
}
