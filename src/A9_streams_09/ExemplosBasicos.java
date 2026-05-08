package A9_streams_09;

import A9_streams_09.Funcionario;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Exemplos básicos de operações com Stream.
 * Cobre: filter, map, collect, sorted, distinct, count, findFirst, anyMatch.
 */
public class ExemplosBasicos {

    public static void executar(List<Funcionario> funcionarios) {
        System.out.println("\n========== EXEMPLOS BÁSICOS DE STREAM ==========\n");

        exemploFilter(funcionarios);
        exemploMap(funcionarios);
        exemploSorted(funcionarios);
        exemploDistinct(funcionarios);
        exemploCount(funcionarios);
        exemploFindFirst(funcionarios);
        exemploAnyAllNoneMatch(funcionarios);
    }

    // --- filter: manter apenas elementos que satisfazem uma condição ---
    private static void exemploFilter(List<Funcionario> funcionarios) {
        System.out.println("[ filter ] Funcionários com salário > R$8.000:");

        List<Funcionario> resultado = funcionarios.stream()
                .filter(f -> f.getSalario() > 8000)
                .collect(Collectors.toList());

        resultado.forEach(f -> System.out.println("  " + f));
        System.out.printf("  → %d encontrados%n%n", resultado.size());
    }

    // --- map: transformar cada elemento em outra coisa ---
    private static void exemploMap(List<Funcionario> funcionarios) {
        System.out.println("[ map ] Nomes dos funcionários de ENGENHARIA (em maiúsculas):");

        List<String> nomes = funcionarios.stream()
                .filter(f -> f.getDepartamento() == Funcionario.Departamento.ENGENHARIA)
                .map(f -> f.getNome().toUpperCase())
                .collect(Collectors.toList());

        nomes.forEach(n -> System.out.println("  - " + n));
        System.out.println();
    }

    // --- sorted: ordenar por critério ---
    private static void exemploSorted(List<Funcionario> funcionarios) {
        System.out.println("[ sorted ] Top 3 maiores salários:");

        funcionarios.stream()
                .sorted(Comparator.comparingDouble(Funcionario::getSalario).reversed())
                .limit(3)
                .forEach(f -> System.out.println("  " + f));
        System.out.println();
    }

    // --- distinct: remover duplicatas ---
    private static void exemploDistinct(List<Funcionario> funcionarios) {
        System.out.println("[ distinct ] Departamentos únicos na empresa:");

        List<String> departamentos = funcionarios.stream()
                .map(f -> f.getDepartamento().toString())
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("  " + departamentos);
        System.out.println();
    }

    // --- count: contar elementos que satisfazem um critério ---
    private static void exemploCount(List<Funcionario> funcionarios) {
        long seniorCount = funcionarios.stream()
                .filter(f -> f.getAnosExperiencia() >= 5)
                .count();

        System.out.printf("[ count ] Funcionários com >= 5 anos de experiência: %d%n%n", seniorCount);
    }

    // --- findFirst: pegar o primeiro elemento que satisfaz uma condição ---
    private static void exemploFindFirst(List<Funcionario> funcionarios) {
        System.out.println("[ findFirst ] Primeiro funcionário do departamento de PRODUTO:");

        Optional<Funcionario> encontrado = funcionarios.stream()
                .filter(f -> f.getDepartamento() == Funcionario.Departamento.PRODUTO)
                .findFirst();

        // Optional: evita NullPointerException
        encontrado.ifPresentOrElse(
                f -> System.out.println("  " + f),
                () -> System.out.println("  Nenhum funcionário encontrado.")
        );
        System.out.println();
    }

    // --- anyMatch / allMatch / noneMatch ---
    private static void exemploAnyAllNoneMatch(List<Funcionario> funcionarios) {
        System.out.println("[ match ] Verificações booleanas:");

        boolean algumGanha10k = funcionarios.stream()
                .anyMatch(f -> f.getSalario() >= 10000);

        boolean todosTemExperiencia = funcionarios.stream()
                .allMatch(f -> f.getAnosExperiencia() > 0);

        boolean ninguemGanhaMenos1k = funcionarios.stream()
                .noneMatch(f -> f.getSalario() < 1000);

        System.out.printf("  Algum funcionário ganha >= R$10.000? %s%n", algumGanha10k ? "Sim" : "Não");
        System.out.printf("  Todos têm experiência > 0 anos? %s%n", todosTemExperiencia ? "Sim" : "Não");
        System.out.printf("  Ninguém ganha menos de R$1.000? %s%n", ninguemGanhaMenos1k ? "Sim" : "Não");
        System.out.println();
    }
}
