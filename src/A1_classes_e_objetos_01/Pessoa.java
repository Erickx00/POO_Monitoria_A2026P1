package A1_classes_e_objetos_01;
/**
 * MÓDULO 01 — Classes e Objetos
 *
 * Esta classe representa uma Pessoa.
 * Ela serve como "molde" para criar objetos do tipo Pessoa.
 *
 * Uma classe pode ter:
 *   - Atributos: características do objeto
 *   - Construtores: definem como o objeto é criado
 *   - Métodos: definem o que o objeto pode fazer
 */
public class Pessoa {

    // ─── ATRIBUTOS ───────────────────────────────────────────────────────────
    // Atributos descrevem as características de cada objeto Pessoa.
    // Cada objeto terá seus próprios valores independentes.

    String nome;   // O nome desta pessoa
    int idade;     // A idade desta pessoa
    String curso;  // O curso que esta pessoa está fazendo

    // ─── CONSTRUTOR ──────────────────────────────────────────────────────────
    // O construtor é chamado automaticamente quando usamos "new Pessoa(...)".
    // Ele inicializa os atributos com os valores passados como parâmetro.

    public Pessoa(String nome, int idade, String curso) {
        this.nome = nome;     // "this.nome" = atributo da classe
        this.idade = idade;   // "nome" (sem this) = parâmetro recebido
        this.curso = curso;
    }

    // ─── MÉTODOS ─────────────────────────────────────────────────────────────
    // Métodos definem o que um objeto Pessoa pode fazer.

    /**
     * Imprime uma apresentação da pessoa no console.
     */
    public void apresentar() {
        System.out.println("Olá! Meu nome é " + nome);
        System.out.println("Tenho " + idade + " anos e curso " + curso + ".");
    }

    /**
     * Retorna true se a pessoa for maior de idade.
     * Repare que este método retorna um valor (boolean), diferente do
     * método apresentar() que retorna void (nada).
     */
    public boolean eMaiorDeIdade() {
        return idade >= 18;
    }

    /**
     * Simula mais um ano de vida para esta pessoa.
     */
    public void fazerAniversario() {
        idade = idade + 1;
        System.out.println("Parabéns, " + nome + "! Agora você tem " + idade + " anos.");
    }
}
