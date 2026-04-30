package A3_heranca_03;

/**
 * MÓDULO 03 — Herança
 * Arquivo: Gato.java — SUBCLASSE de Animal
 */
public class Gato extends Animal {

    private boolean ehDomestico;

    public Gato(String nome, int idade, boolean ehDomestico) {
        super(nome, idade, "Gato");
        this.ehDomestico = ehDomestico;
    }

    public void miar() {
        System.out.println(nome + " diz: Miau! 🐈");
    }

    public void ronronar() {
        System.out.println(nome + " está ronronando... Purrr~ 😻");
    }

    @Override
    public void fazerSom() {
        System.out.println(nome + " diz: Miau!");
    }

    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("Doméstico: " + (ehDomestico ? "Sim" : "Não"));
    }
}
