package view;

import AtvCalc.Calc;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calc calc = new Calc();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Menu Calculadora ---");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Resto da Divisão");
            System.out.println("6 - Fatorial");
            System.out.println("7 - Decimal para Binário");
            System.out.println("8 - Decimal para Hexadecimal");
            System.out.println("9 - N + X%");
            System.out.println("10 - N - X%");
            System.out.println("11 - X% de N");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            double a, b;
            int n, m;

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.somar(a, b));
                        break;
                    case 2:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.subtrair(a, b));
                        break;
                    case 3:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.multiplicar(a, b));
                        break;
                    case 4:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.dividir(a, b));
                        break;
                    case 5:
                        System.out.print("Digite o primeiro número (inteiro): ");
                        n = sc.nextInt();
                        System.out.print("Digite o segundo número (inteiro): ");
                        m = sc.nextInt();
                        System.out.println("Resultado: " + calc.restoDivisao(n, m));
                        break;
                    case 6:
                        System.out.print("Digite um número inteiro: ");
                        n = sc.nextInt();
                        System.out.println("Resultado: " + calc.fatorial(n));
                        break;
                    case 7:
                        System.out.print("Digite um número inteiro: ");
                        n = sc.nextInt();
                        System.out.println("Resultado: " + calc.decimalParaBinario(n));
                        break;
                    case 8:
                        System.out.print("Digite um número inteiro: ");
                        n = sc.nextInt();
                        System.out.println("Resultado: " + calc.decimalParaHexadecimal(n));
                        break;
                    case 9:
                        System.out.print("Digite o número N: ");
                        a = sc.nextDouble();
                        System.out.print("Digite X%: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.percentualMais(a, b));
                        break;
                    case 10:
                        System.out.print("Digite o número N: ");
                        a = sc.nextDouble();
                        System.out.print("Digite X%: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.percentualMenos(a, b));
                        break;
                    case 11:
                        System.out.print("Digite o número N: ");
                        a = sc.nextDouble();
                        System.out.print("Digite X%: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.percentualDe(a, b));
                        break;
                    case 0:
                        System.out.println("\nHistórico de operações:");
                        for (String op : calc.getHistorico()) {
                            System.out.println(op);
                        }
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }
}
