package A5_interfaces_05;

/**
 * MÓDULO 05 — Interfaces
 * Arquivo: Boleto.java
 *
 * Boleto IMPLEMENTA a interface Pagavel.
 * Obrigatoriamente deve ter todos os métodos da interface.
 */
public class Boleto implements Pagavel {

    private double valor;
    private String codigoDeBarras;
    private static final double TAXA = 0.02; // 2% de taxa

    public Boleto(double valor) {
        this.valor = valor;
        this.codigoDeBarras = "1234.5678 9012.3456 7890.1234 5 12340000" + (int)(valor * 100);
    }

    @Override
    public double calcularTotal() {
        return valor + (valor * TAXA); // valor + 2% de taxa
    }

    @Override
    public void processar() {
        System.out.println("🧾 Boleto gerado!");
        System.out.println("   Código: " + codigoDeBarras);
        System.out.printf ("   Valor: R$ %.2f (+ R$ %.2f de taxa)%n", valor, valor * TAXA);
        System.out.println("   Vencimento: 3 dias úteis");
    }

    @Override
    public String getDescricao() {
        return "Boleto Bancário";
    }
}
