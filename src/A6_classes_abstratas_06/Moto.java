package A6_classes_abstratas_06;

/**
 * MÓDULO 06 — Classes Abstratas
 * Arquivo: Moto.java
 */
public class Moto extends Veiculo {

    private boolean temSidecar;

    public Moto(String marca, String modelo, int ano, boolean temSidecar) {
        super(marca, modelo, ano);
        this.temSidecar = temSidecar;
    }

    @Override
    public void acelerar(double incremento) {
        // Motos aceleram mais rápido — bônus de 10%
        double bonus = incremento * 1.1;
        double novaVelocidade = velocidadeAtual + bonus;
        if (novaVelocidade > getVelocidadeMaxima()) {
            velocidadeAtual = getVelocidadeMaxima();
            System.out.println("Velocidade máxima atingida! (" + getVelocidadeMaxima() + " km/h)");
        } else {
            velocidadeAtual = novaVelocidade;
            System.out.printf("%s acelerou para %.0f km/h 🏍️%n", modelo, velocidadeAtual);
        }
    }

    @Override
    public String getTipo() {
        return "Moto";
    }

    @Override
    public double getVelocidadeMaxima() {
        return temSidecar ? 140.0 : 280.0; // sidecar limita velocidade
    }

    public void empinar() {
        if (velocidadeAtual > 0 && !temSidecar) {
            System.out.println(modelo + " empinou! 🤙");
        } else {
            System.out.println("Impossível empinar agora.");
        }
    }
}
