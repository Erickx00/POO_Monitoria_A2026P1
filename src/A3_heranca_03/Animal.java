package A3_heranca_03;

/**
 * MÓDULO 03 — Herança
 * Arquivo: Animal.java — SUPERCLASSE
 *
 * Animal é a classe "pai". Ela contém tudo que é COMUM
 * a todos os tipos de animais: nome, idade, comer e dormir.
 *
 * As subclasses vão herdar esses atributos e métodos automaticamente.
 */
public class Animal {

    // Atributos protegidos: subclasses podem acessar diretamente
    // (diferente de private, que bloqueia o acesso até das subclasses)
    protected String nome;
    protected int idade;
    protected String especie;

    public Animal(String nome, int idade, String especie) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
    }

    // Método comum a todos os animais
    public void comer() {
        System.out.println(nome + " está comendo.");
    }

    public void dormir() {
        System.out.println(nome + " está dormindo... 💤");
    }

    // Este método será SOBRESCRITO pelas subclasses (veja módulo 04)
    public void fazerSom() {
        System.out.println(nome + " faz um som genérico.");
    }

    public void apresentar() {
        System.out.println("Nome: " + nome + " | Espécie: " + especie + " | Idade: " + idade + " anos");
    }
}
