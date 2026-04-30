package A4_polimorfismo_04;

/**
 * MÓDULO 04 — Polimorfismo
 * Arquivo: Retangulo.java
 */
public class Retangulo extends Forma {

    private double largura;
    private double altura;

    public Retangulo(double largura, double altura, String cor) {
        super("Retângulo", cor);
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return largura * altura; // base × altura
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (largura + altura);
    }
}
