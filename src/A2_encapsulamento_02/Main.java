package A2_encapsulamento_02;

/**
 * MÓDULO 02 — Encapsulamento
 * Arquivo: Main.java
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== MÓDULO 02: Encapsulamento ===\n");

        ContaBancaria conta = new ContaBancaria("0001-2345-6", "Ana Lima");

        // ─── ACESSO CORRETO: via getters ──────────────────────────────────────
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Número:  " + conta.getNumeroConta());
        System.out.println("Ativa?   " + conta.isAtiva());

        // conta.saldo = 5000; ← ERRO DE COMPILAÇÃO: saldo é private!
        // conta.ativa = false; ← ERRO DE COMPILAÇÃO: ativa é private!

        // ─── OPERAÇÕES CONTROLADAS ────────────────────────────────────────────
        System.out.println("\n--- Operações ---");
        conta.depositar(1000.00);
        conta.depositar(500.00);
        conta.sacar(200.00);

        // Tentativas inválidas — a classe se protege sozinha
        System.out.println("\n--- Tentativas inválidas ---");
        conta.sacar(5000.00);   // saldo insuficiente
        conta.depositar(-100);  // valor negativo

        // ─── EXTRATO ──────────────────────────────────────────────────────────
        System.out.println("\n--- Extrato ---");
        conta.exibirExtrato();

        // ─── ENCERRAMENTO ────────────────────────────────────────────────────
        System.out.println("\n--- Encerrando conta ---");
        conta.encerrarConta();
        conta.depositar(100); // deve mostrar erro de conta inativa
    }
}
