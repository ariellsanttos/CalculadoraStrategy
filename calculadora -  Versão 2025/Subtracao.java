package com.calculadora;

public class Subtracao implements Operacao {
    @Override
    public double executar(double numero1, double numero2) {
        return numero1 - numero2;
    }
}
