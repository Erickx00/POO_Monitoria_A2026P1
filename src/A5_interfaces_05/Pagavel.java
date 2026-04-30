package A5_interfaces_05;

/**
 * MÓDULO 05 — Interfaces
 * Arquivo: Pagavel.java — INTERFACE (contrato)
 *
 * Uma interface define O QUE deve ser feito.
 * Qualquer classe que use "implements Pagavel" É OBRIGADA
 * a fornecer implementação para todos os métodos aqui declarados.
 *
 * Isso garante que podemos tratar Boleto, Cartão e Pix da mesma forma!
 */
public interface Pagavel {

    // Métodos de interface são implicitamente public e abstract
    double calcularTotal();    // quanto vai custar ao todo?
    void processar();          // como este pagamento é processado?
    String getDescricao();     // como descrever este método de pagamento?
}
