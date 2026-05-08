package A9_streams_09;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Exemplos avançados de operações com Stream.
 * Cobre: groupingBy, reduce, flatMap, IntStream, statistics, joining.
 */
public class ExemplosAvancados {

    public static void executar(List<Funcionario> funcionarios) {
        System.out.println("\n========== EXEMPLOS AVANÇADOS DE STREAM ==========\n");

        exemploGroupingBy(funcionarios);
        exemploReduce(funcionarios);
        exemploFlatMap();
        exemploIntStream();
        exemploStatistics(funcionarios);
        exemploJoining(funcionarios);
    }

    // --- groupingBy: agrupar elementos por uma chave ---
    private static void exemploGroupingBy(List<Funcionario> funcionarios) {
        System.out.println("[ groupingBy ] Funcionários agrupados por departamento:");

        Map<Funcionario.Departamento, List<Funcionario>> porDepartamento = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getDepartamento));

        porDepartamento.forEach((dept, lista) -> {
            System.out.printf("  %s (%d pessoas):%n", dept, lista.size());
            lista.forEach(f -> System.out.printf("    - %s (R$%.2f)%n", f.getNome(), f.getSalario()));
        });

        // Variação: agrupar e contar
        System.out.println("\n  Contagem por departamento:");
        Map<Funcionario.Departamento, Long> contagem = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getDepartamento, Collectors.counting()));
        contagem.forEach((dept, count) -> System.out.printf("    %s: %d%n", dept, count));
        System.out.println();
    }

    // --- reduce: combinar todos os elementos em um único resultado ---
    private static void exemploReduce(List<Funcionario> funcionarios) {
        System.out.println("[ reduce ] Soma total da folha de pagamento:");

        double totalFolha = funcionarios.stream()
                .mapToDouble(Funcionario::getSalario)
                .reduce(0.0, Double::sum); // identity=0, operação=soma

        System.out.printf("  Total: R$%.2f%n%n", totalFolha);
    }

    // --- flatMap: "achatar" listas aninhadas ---
    private static void exemploFlatMap() {
        System.out.println("[ flatMap ] Todas as habilidades únicas da equipe:");

        List<List<String>> habilidadesPorFuncionario = Arrays.asList(
                Arrays.asList("Java", "Spring", "SQL"),
                Arrays.asList("Python", "Java", "Docker"),
                Arrays.asList("React", "TypeScript", "Docker"),
                Arrays.asList("Java", "Kubernetes", "SQL")
        );

        // flatMap transforma List<List<String>> em Stream<String>
        List<String> todasHabilidades = habilidadesPorFuncionario.stream()
                .flatMap(Collection::stream)  // "achata" as listas internas
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("  " + todasHabilidades);
        System.out.println();
    }

    // --- IntStream: stream especializado para primitivos int ---
    private static void exemploIntStream() {
        System.out.println("[ IntStream ] Faixas e operações numéricas:");

        // Gerar range de números
        int somaQuadrados = IntStream.rangeClosed(1, 5)
                .map(n -> n * n)
                .sum();
        System.out.printf("  Soma dos quadrados de 1 a 5: %d%n", somaQuadrados);

        // Verificar se número é primo
        int numero = 17;
        boolean ehPrimo = numero > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(numero))
                .noneMatch(i -> numero % i == 0);
        System.out.printf("  %d é primo? %s%n%n", numero, ehPrimo ? "Sim" : "Não");
    }

    // --- statistics: estatísticas de um stream numérico ---
    private static void exemploStatistics(List<Funcionario> funcionarios) {
        System.out.println("[ statistics ] Estatísticas salariais:");

        DoubleSummaryStatistics stats = funcionarios.stream()
                .mapToDouble(Funcionario::getSalario)
                .summaryStatistics();

        System.out.printf("  Quantidade: %d%n", stats.getCount());
        System.out.printf("  Mínimo:     R$%.2f%n", stats.getMin());
        System.out.printf("  Máximo:     R$%.2f%n", stats.getMax());
        System.out.printf("  Média:      R$%.2f%n", stats.getAverage());
        System.out.printf("  Total:      R$%.2f%n%n", stats.getSum());
    }

    // --- joining: concatenar strings com delimitador ---
    private static void exemploJoining(List<Funcionario> funcionarios) {
        System.out.println("[ joining ] Lista de nomes dos funcionários de ENGENHARIA:");

        String nomes = funcionarios.stream()
                .filter(f -> f.getDepartamento() == Funcionario.Departamento.ENGENHARIA)
                .map(Funcionario::getNome)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println("  " + nomes);
        System.out.println();
    }
}
