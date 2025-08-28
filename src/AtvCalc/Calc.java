package AtvCalc;

import java.util.ArrayList;
import java.util.List;

public class Calc { 
    private List<String> historico;

    public Calc() {
        historico = new ArrayList<>();
    }

    public double somar(double a, double b) {
        double resultado = a + b;
        salvarOperacao(a + " + " + b + " = " + resultado);
        return resultado;
    }

    public double subtrair(double a, double b) {
        double resultado = a - b;
        salvarOperacao(a + " - " + b + " = " + resultado);
        return resultado;
    }

    public double multiplicar(double a, double b) {
        double resultado = a * b;
        salvarOperacao(a + " * " + b + " = " + resultado);
        return resultado;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            salvarOperacao(a + " / " + b + " = ERRO (divisão por zero)");
            throw new ArithmeticException("Divisão por zero não é permitida!");
        }
        double resultado = a / b;
        salvarOperacao(a + " / " + b + " = " + resultado);
        return resultado;
    }

    public int restoDivisao(int a, int b) {
        int resultado = a % b;
        salvarOperacao(a + " % " + b + " = " + resultado);
        return resultado;
    }

    public long fatorial(int n) {
        long resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        salvarOperacao(n + "! = " + resultado);
        return resultado;
    }

    public String decimalParaBinario(int n) {
        String resultado = Integer.toBinaryString(n);
        salvarOperacao(n + " em binário = " + resultado);
        return resultado;
    }

    public String decimalParaHexadecimal(int n) {
        String resultado = Integer.toHexString(n).toUpperCase();
        salvarOperacao(n + " em hexadecimal = " + resultado);
        return resultado;
    }

    public double percentualMais(double n, double x) {
        double resultado = n + (n * x / 100);
        salvarOperacao(n + " + " + x + "% = " + resultado);
        return resultado;
    }

    public double percentualMenos(double n, double x) {
        double resultado = n - (n * x / 100);
        salvarOperacao(n + " - " + x + "% = " + resultado);
        return resultado;
    }

    public double percentualDe(double n, double x) {
        double resultado = (x / 100) * n;
        salvarOperacao(x + "% de " + n + " = " + resultado);
        return resultado;
    }

    private void salvarOperacao(String operacao) {
        historico.add(operacao);
    }

    public List<String> getHistorico() {
        return historico;
    }
}
