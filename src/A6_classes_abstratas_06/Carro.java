package A6_classes_abstratas_06;

/**
 * MÓDULO 06 — Classes Abstratas
 * Arquivo: Carro.java
 *
 * Carro é uma classe CONCRETA que herda de Veiculo.
 * Deve implementar TODOS os métodos abstratos de Veiculo.
 */
public class Carro extends Veiculo {

    private int numeroDePoratas;
    private String combustivel;

    public Carro(String marca, String modelo, int ano, int portas, String combustivel) {
        super(marca, modelo, ano); // chama construtor da classe abstrata
        this.numeroDePoratas = portas;
        this.combustivel = combustivel;
    }

    // ─── IMPLEMENTAÇÕES OBRIGATÓRIAS ──────────────────────────────────────────

    @Override
    public void acelerar(double incremento) {
        double novaVelocidade = velocidadeAtual + incremento;
        if (novaVelocidade > getVelocidadeMaxima()) {
            System.out.println("Velocidade máxima atingida! (" + getVelocidadeMaxima() + " km/h)");
            velocidadeAtual = getVelocidadeMaxima();
        } else {
            velocidadeAtual = novaVelocidade;
            System.out.printf("%s acelerou para %.0f km/h%n", modelo, velocidadeAtual);
        }
    }

    @Override
    public String getTipo() {
        return "Carro";
    }

    @Override
    public double getVelocidadeMaxima() {
        return 220.0; // km/h
    }

    // Método próprio do Carro
    public void abrirPortaMalas() {
        System.out.println("🚗 Porta-malas aberto.");
    }
}
