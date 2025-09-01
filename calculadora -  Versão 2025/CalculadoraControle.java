package com.calculadora;

import java.util.Scanner;

public class CalculadoraControle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalculadoraContext calculadora = new CalculadoraContext();

        while (true) {
            System.out.println("\nCalculadora Simples (Strategy Pattern)");
            System.out.print("Digite o primeiro número: ");
            double numero1 = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            double numero2 = scanner.nextDouble();
            scanner.nextLine(); // Consumir a quebra de linha

            System.out.print("Digite a operação (+, -, *, /) ou 'sair' para encerrar: ");
            String escolha = scanner.nextLine();

            if (escolha.equalsIgnoreCase("sair")) {
                System.out.println("Encerrando a calculadora.");
                break;
            }

            switch (escolha) {
                case "+":
                    calculadora.setOperacao(new Adicao());
                    break;
                case "-":
                    calculadora.setOperacao(new Subtracao());
                    break;
                case "*":
                    calculadora.setOperacao(new Multiplicacao());
                    break;
                case "/":
                    calculadora.setOperacao(new Divisao());
                    break;
                default:
                    System.out.println("Operação inválida!");
                    continue;
            }

            try {
                double resultado = calculadora.executarOperacao(numero1, numero2);
                System.out.println("Resultado: " + resultado);
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}
