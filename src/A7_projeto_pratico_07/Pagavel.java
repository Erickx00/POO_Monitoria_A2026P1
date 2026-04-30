package A7_projeto_pratico_07;

/**
 * PROJETO PRÁTICO — Sistema de RH
 * Arquivo: Pagavel.java — INTERFACE
 *
 * Define o contrato que qualquer funcionário deve cumprir para receber pagamento.
 * Revisão do módulo 05!
 */
public interface Pagavel {
    double calcularTotal();
    void processar();
}
