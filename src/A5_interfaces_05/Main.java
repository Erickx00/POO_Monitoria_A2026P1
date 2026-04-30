package A5_interfaces_05;

/**
 * MÓDULO 05 — Interfaces
 * Arquivo: Main.java
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== MÓDULO 05: Interfaces ===\n");

        // ─── O PODER DAS INTERFACES ───────────────────────────────────────────
        // Podemos guardar Boleto e CartaoCredito numa variável Pagavel
        // porque AMBOS implementam a interface Pagavel.
        // Isso é polimorfismo via interface!

        Pagavel[] pagamentos = {
            new Boleto(250.00),
            new CartaoCredito(500.00, 3, "1234567890123456"),
            new CartaoCredito(100.00, 1, "9876543210987654"),
            new Boleto(75.50)
        };

        double totalGeral = 0;

        System.out.println("--- Processando pagamentos ---\n");
        for (Pagavel p : pagamentos) {
            System.out.println("Método: " + p.getDescricao());
            p.processar(); // cada um processa à sua maneira
            System.out.printf("Total a pagar: R$ %.2f%n%n", p.calcularTotal());
            totalGeral += p.calcularTotal();
        }

        System.out.printf("═══ Total geral: R$ %.2f ═══%n", totalGeral);
    }
}
