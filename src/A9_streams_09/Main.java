package A9_streams_09;

import java.util.Arrays;
import java.util.List;

/**
 * A9 - Streams em Java
 *
 * Demonstra o uso da Stream API (Java 8+) para processar coleções
 * de forma declarativa e funcional.
 *
 * Execute esta classe para ver todos os exemplos com saída no console.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== STREAMS EM JAVA (Java 8+) ===");

        List<Funcionario> equipe = criarEquipe();

        System.out.println("\n--- Equipe completa ---");
        System.out.printf("%-20s | %-12s | %-20s | %-12s | %s%n",
                "Nome", "Depto", "Cargo", "Salário", "Experiência");
        System.out.println("-".repeat(80));
        equipe.forEach(System.out::println);

        // Executa os blocos de exemplos
        ExemplosBasicos.executar(equipe);
        ExemplosAvancados.executar(equipe);

        System.out.println("=== FIM DOS EXEMPLOS ===");
    }

    private static List<Funcionario> criarEquipe() {
        return Arrays.asList(
            new Funcionario("Ana Costa",       Funcionario.Departamento.ENGENHARIA, "Engenheira Sênior",    12000, 7),
            new Funcionario("Bruno Lima",      Funcionario.Departamento.ENGENHARIA, "Desenvolvedor Pleno",   8500, 4),
            new Funcionario("Carla Santos",    Funcionario.Departamento.PRODUTO,    "Product Manager",      11000, 6),
            new Funcionario("Diego Ferreira",  Funcionario.Departamento.ENGENHARIA, "Desenvolvedor Júnior",  5000, 1),
            new Funcionario("Elena Rodrigues", Funcionario.Departamento.MARKETING,  "Analista de Marketing", 6500, 3),
            new Funcionario("Felipe Oliveira", Funcionario.Departamento.FINANCEIRO, "Analista Financeiro",   7200, 4),
            new Funcionario("Gabriela Alves",  Funcionario.Departamento.RH,         "Gerente de RH",         9800, 8),
            new Funcionario("Henrique Souza",  Funcionario.Departamento.ENGENHARIA, "Tech Lead",            14000, 10),
            new Funcionario("Isabela Martins", Funcionario.Departamento.PRODUTO,    "UX Designer",           7800, 3),
            new Funcionario("João Pereira",    Funcionario.Departamento.MARKETING,  "Gerente de Marketing", 10500, 5)
        );
    }
}
