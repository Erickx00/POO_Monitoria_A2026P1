package A4_polimorfismo_04;

/**
 * MÓDULO 04 — Polimorfismo
 * Arquivo: Calculadora.java
 *
 * Demonstra SOBRECARGA de métodos:
 * O mesmo nome "somar" funciona com diferentes tipos/quantidades de parâmetros.
 * Isso também é uma forma de polimorfismo (polimorfismo em tempo de compilação).
 */
public class Calculadora {

    // Três versões do método "somar" — Java sabe qual chamar pelos parâmetros

    public int somar(int a, int b) {
        System.out.println("Somando dois inteiros...");
        return a + b;
    }

    public int somar(int a, int b, int c) {
        System.out.println("Somando três inteiros...");
        return a + b + c;
    }

    public double somar(double a, double b) {
        System.out.println("Somando dois doubles...");
        return a + b;
    }

    public String somar(String a, String b) {
        System.out.println("Concatenando duas strings...");
        return a + b;
    }
}
