package com.calculadora;

public class Divisao implements Operacao {
    @Override
    public double executar(double numero1, double numero2) {
        if (numero2 == 0) {
            throw new ArithmeticException("Erro: Divisão por zero!");
        }
        return numero1 / numero2;
    }
}
