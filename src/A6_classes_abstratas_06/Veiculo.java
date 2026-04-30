package A6_classes_abstratas_06;

/**
 * MÓDULO 06 — Classes Abstratas
 * Arquivo: Veiculo.java — CLASSE ABSTRATA
 *
 * "abstract class" significa:
 * 1. Esta classe NÃO pode ser instanciada diretamente
 * 2. Ela serve como BASE para outras classes
 * 3. Métodos "abstract" DEVEM ser implementados nas subclasses
 */
public abstract class Veiculo {

    // Atributos: subclasses herdam e usam diretamente (protected)
    protected String marca;
    protected String modelo;
    protected int ano;
    protected double velocidadeAtual;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = 0;
    }

    // ─── MÉTODOS CONCRETOS ────────────────────────────────────────────────────
    // Estes métodos JÁ TÊM implementação e são herdados pelas subclasses.

    public void ligar() {
        System.out.println(modelo + " ligado. ✅");
    }

    public void desligar() {
        if (velocidadeAtual > 0) {
            System.out.println("Atenção: o veículo ainda está em movimento!");
        } else {
            System.out.println(modelo + " desligado.");
        }
    }

    public void parar() {
        System.out.printf("%s freiou (era %.0f km/h → agora 0 km/h)%n", modelo, velocidadeAtual);
        velocidadeAtual = 0;
    }

    public void exibirStatus() {
        System.out.printf("[%s] %s %s (%d) — Velocidade: %.0f km/h%n",
            getTipo(), marca, modelo, ano, velocidadeAtual);
    }

    // ─── MÉTODOS ABSTRATOS ────────────────────────────────────────────────────
    // Estes métodos NÃO têm implementação aqui.
    // Cada subclasse DEVE definir como funciona.

    public abstract void acelerar(double incremento);  // cada veículo acelera diferente
    public abstract String getTipo();                   // "Carro", "Moto", etc.
    public abstract double getVelocidadeMaxima();       // cada um tem seu limite
}
