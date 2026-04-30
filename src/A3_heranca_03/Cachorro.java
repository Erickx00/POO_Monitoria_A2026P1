package A3_heranca_03;

/**
 * MÓDULO 03 — Herança
 * Arquivo: Cachorro.java — SUBCLASSE de Animal
 *
 * Cachorro HERDA de Animal com "extends".
 * Isso significa que Cachorro já tem: nome, idade, especie, comer(), dormir()
 * Aqui só precisamos adicionar o que é ESPECÍFICO do cachorro.
 */


public class Cachorro extends Animal {

    private String raca;

    // O construtor chama "super(...)" para inicializar os atributos herdados
    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade, "Cachorro"); // chama o construtor de Animal
        this.raca = raca;              // inicializa o atributo próprio
    }

    // Comportamento ESPECÍFICO do Cachorro
    public void latir() {
        System.out.println(nome + " diz: Au au! 🐕");
    }

    public void buscarBola() {
        System.out.println(nome + " correu e trouxe a bola de volta!");
    }

    // Sobrescreve fazerSom() — veremos mais sobre isso no módulo 04
    @Override
    public void fazerSom() {
        System.out.println(nome + " diz: Au au!");
    }

    @Override
    public void apresentar() {
        super.apresentar(); // aproveita o método do pai
        System.out.println("Raça: " + raca);
    }
}
