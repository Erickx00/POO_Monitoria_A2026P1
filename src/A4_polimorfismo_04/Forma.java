package A4_polimorfismo_04;

/**
 * MÓDULO 04 — Polimorfismo
 * Arquivo: Forma.java — SUPERCLASSE
 *
 * Forma é a classe base para todas as figuras geométricas.
 * O método calcularArea() será SOBRESCRITO por cada subclasse
 * com a fórmula correta para aquela figura.
 */
public class Forma {

    protected String nome;
    protected String cor;

    public Forma(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
    }

    // Este método será sobrescrito — cada forma calcula área diferente
    public double calcularArea() {
        return 0; // valor padrão (sem significado real)
    }

    public double calcularPerimetro() {
        return 0;
    }

    public void exibirInfo() {
        System.out.printf("Forma: %-12s | Cor: %-8s | Área: %8.2f | Perímetro: %8.2f%n",
            nome, cor, calcularArea(), calcularPerimetro());
    }
}
