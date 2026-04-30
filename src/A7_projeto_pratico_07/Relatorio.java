package A7_projeto_pratico_07;

/**
 * PROJETO PRÁTICO — Sistema de RH
 * Arquivo: Relatorio.java
 *
 * Classe utilitária que recebe uma lista de Funcionarios (via polimorfismo)
 * e gera relatórios consolidados.
 */
public class Relatorio {

    private Funcionario[] equipe;
    private String nomeEmpresa;

    public Relatorio(String nomeEmpresa, Funcionario[] equipe) {
        this.nomeEmpresa = nomeEmpresa;
        this.equipe = equipe;
    }

    public void gerarFolhaDePagamento() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.printf( "║       FOLHA DE PAGAMENTO — %-17s║%n", nomeEmpresa);
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.printf( "║ %-10s %-20s %12s ║%n", "TIPO", "NOME", "SALÁRIO");
        System.out.println("╠══════════════════════════════════════════════╣");

        double totalFolha = 0;

        for (Funcionario f : equipe) {
            // Polimorfismo: calcularSalario() executa a versão correta de cada tipo
            double salario = f.calcularSalario();
            totalFolha += salario;

            System.out.printf("║ %-10s %-20s %,11.2f ║%n",
                f.getTipo(),
                f.getNome().length() > 20 ? f.getNome().substring(0, 17) + "..." : f.getNome(),
                salario);
        }

        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.printf( "║ TOTAL FOLHA: %31s ║%n", String.format("R$ %,.2f", totalFolha));
        System.out.printf( "║ Nº Funcionários: %-27d ║%n", equipe.length);
        System.out.printf( "║ Média salarial:  R$ %,24.2f ║%n", totalFolha / equipe.length);
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    public void processarPagamentos() {
        System.out.println("\n--- Processando pagamentos ---");
        for (Funcionario f : equipe) {
            f.processar(); // interface Pagavel em ação
        }
    }
}
