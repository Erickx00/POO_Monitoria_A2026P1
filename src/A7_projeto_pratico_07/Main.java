package A7_projeto_pratico_07;

/**
 * PROJETO PRÁTICO — Sistema de RH
 * Arquivo: Main.java
 *
 * Este é o ponto de entrada do sistema.
 * Aqui montamos a equipe e demonstramos TODOS os conceitos integrados:
 *
 *   ✅ Classes e Objetos   → criamos instâncias de cada tipo de funcionário
 *   ✅ Encapsulamento      → dados acessados via getters, nunca diretamente
 *   ✅ Herança             → Dev, Gerente e Estagiário herdam de Funcionario
 *   ✅ Polimorfismo        → calcularSalario() diferente para cada tipo
 *   ✅ Interface           → Pagavel implementada em toda a hierarquia
 *   ✅ Classe Abstrata     → Funcionario não pode ser instanciado diretamente
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║   SISTEMA DE RH — TechCorp   ║");
        System.out.println("╚══════════════════════════════╝\n");

        // ─── MONTANDO A EQUIPE ────────────────────────────────────────────────
        // Polimorfismo: todos são guardados como Funcionario[]
        Funcionario[] equipe = {
            new Gerente("Mariana Costa",   "11122233344", "Tecnologia",  12000.00, 8, 20),
            new Desenvolvedor("Lucas Ferreira", "22233344455", "Backend",
                8000.00, Desenvolvedor.Senioridade.SENIOR,
                new String[]{"Java", "Spring", "AWS", "Docker"}),
            new Desenvolvedor("Priya Sharma",   "33344455566", "Frontend",
                6500.00, Desenvolvedor.Senioridade.PLENO,
                new String[]{"React", "TypeScript", "CSS"}),
            new Desenvolvedor("Carlos Oliveira","44455566677", "Backend",
                4000.00, Desenvolvedor.Senioridade.JUNIOR,
                new String[]{"Java", "SQL"}),
            new Estagiario("Ana Beatriz",    "55566677788", "Frontend",   1500.00, 30),
            new Estagiario("Pedro Henrique", "66677788899", "Backend",    1500.00, 20),
        };

        // ─── FICHA INDIVIDUAL ─────────────────────────────────────────────────
        System.out.println("=== FICHAS DOS FUNCIONÁRIOS ===\n");
        for (Funcionario f : equipe) {
            f.exibirInfo();
            System.out.println();
        }

        // ─── RELATÓRIO CONSOLIDADO ────────────────────────────────────────────
        Relatorio relatorio = new Relatorio("TechCorp", equipe);
        relatorio.gerarFolhaDePagamento();

        // ─── PROCESSAR PAGAMENTOS (via interface Pagavel) ─────────────────────
        relatorio.processarPagamentos();

        System.out.println("\n✅ Processamento concluído com sucesso!");
    }
}
