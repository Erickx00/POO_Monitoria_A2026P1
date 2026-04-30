package A5_interfaces_05;

/**
 * MÓDULO 05 — Interfaces
 * Arquivo: CartaoCredito.java
 */
public class CartaoCredito implements Pagavel {

    private double valor;
    private int parcelas;
    private String numeroCartao;
    private static final double JUROS_PARCELA = 0.019; // 1,9% ao mês

    public CartaoCredito(double valor, int parcelas, String numeroCartao) {
        this.valor = valor;
        this.parcelas = parcelas;
        this.numeroCartao = numeroCartao;
    }

    @Override
    public double calcularTotal() {
        if (parcelas == 1) return valor; // sem juros à vista
        double juros = valor * JUROS_PARCELA * parcelas;
        return valor + juros;
    }

    @Override
    public void processar() {
        System.out.println("💳 Pagamento com cartão de crédito!");
        System.out.println("   Cartão: **** **** **** " + numeroCartao.substring(numeroCartao.length() - 4));
        System.out.printf ("   Valor: R$ %.2f em %dx de R$ %.2f%n",
            calcularTotal(), parcelas, calcularTotal() / parcelas);
        System.out.println("   Aprovação em segundos!");
    }

    @Override
    public String getDescricao() {
        return "Cartão de Crédito (" + parcelas + "x)";
    }
}
