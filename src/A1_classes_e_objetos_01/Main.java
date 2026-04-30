package A1_classes_e_objetos_01;

/**
 * MÓDULO 01 — Classes e Objetos
 * Arquivo: Main.java
 *
 * Este é o ponto de entrada do programa.
 * Aqui criamos objetos a partir da classe Pessoa e testamos seus métodos.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== MÓDULO 01: Classes e Objetos ===\n");

        // ─── CRIANDO OBJETOS ─────────────────────────────────────────────────
        // A palavra-chave "new" cria um novo objeto na memória.
        // Cada objeto é independente — alterar um não afeta o outro.

        Pessoa aluno1 = new Pessoa("Ana", 20, "Ciência da Computação");
        Pessoa aluno2 = new Pessoa("Carlos", 17, "Sistemas de Informação");
        Pessoa aluno3 = new Pessoa("Beatriz", 22, "Engenharia de Software");

        // ─── CHAMANDO MÉTODOS ────────────────────────────────────────────────
        System.out.println("--- Apresentações ---");
        aluno1.apresentar();
        System.out.println();
        aluno2.apresentar();
        System.out.println();
        aluno3.apresentar();

        // ─── USANDO MÉTODO COM RETORNO ───────────────────────────────────────
        System.out.println("\n--- Verificando maioridade ---");

        // O método retorna true ou false — usamos em um if
        if (aluno1.eMaiorDeIdade()) {
            System.out.println(aluno1.nome + " é maior de idade.");
        }

        if (!aluno2.eMaiorDeIdade()) {
            System.out.println(aluno2.nome + " ainda é menor de idade.");
        }

        // ─── MODIFICANDO ESTADO DO OBJETO ────────────────────────────────────
        System.out.println("\n--- Aniversário do Carlos ---");
        aluno2.fazerAniversario(); // modifica a idade de aluno2

        // Agora Carlos tem 18 anos — vamos verificar de novo
        System.out.println("Carlos agora é maior de idade? " + aluno2.eMaiorDeIdade());

        // ─── ACESSANDO ATRIBUTOS DIRETAMENTE ─────────────────────────────────
        // Como os atributos são públicos (sem "private"), podemos acessá-los
        // diretamente. No módulo 02, aprenderemos por que isso pode ser um
        // problema e como o encapsulamento resolve isso.
        System.out.println("\n--- Acesso direto a atributos ---");
        System.out.println("Nome da aluna3: " + aluno3.nome);
        System.out.println("Idade da aluna3: " + aluno3.idade);
    }
}
