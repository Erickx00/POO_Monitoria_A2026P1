package A4_polimorfismo_04;

/**
 * MÓDULO 04 — Polimorfismo
 * Arquivo: Circulo.java
 */
public class Circulo extends Forma {

    private double raio;

    public Circulo(double raio, String cor) {
        super("Círculo", cor);
        this.raio = raio;
    }

    // @Override indica que estamos SUBSTITUINDO o método da superclasse
    // O compilador verifica que o método realmente existe na superclasse
    @Override
    public double calcularArea() {
        return Math.PI * raio * raio; // π × r²
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio; // 2πr
    }
}
