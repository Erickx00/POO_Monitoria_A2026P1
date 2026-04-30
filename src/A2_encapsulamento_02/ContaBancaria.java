package A2_encapsulamento_02;

/**
 * MÓDULO 02 — Encapsulamento
 * Arquivo: ContaBancaria.java
 *
 * Esta classe demonstra o encapsulamento:
 * - Atributos são PRIVATE (protegidos)
 * - O acesso é feito através de métodos públicos controlados (getters/setters)
 * - Regras de negócio ficam dentro da classe, não espalhadas pelo código
 */
public class ContaBancaria {

    // ─── ATRIBUTOS PRIVADOS ───────────────────────────────────────────────────
    // "private" significa que só esta classe pode acessar diretamente.
    // Nenhum código externo pode fazer: conta.saldo = 100;

    private String numeroConta;
    private String titular;
    private double saldo;
    private boolean ativa;

    // ─── CONSTRUTOR ───────────────────────────────────────────────────────────

    public ContaBancaria(String numeroConta, String titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;   // toda conta começa com saldo zero
        this.ativa = true;  // toda conta começa ativa
    }

    // ─── GETTERS (leitura) ────────────────────────────────────────────────────
    // Getters permitem que código externo LEIA os valores privados.
    // Por convenção, o nome é "get" + NomeDoAtributo.

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isAtiva() {
        // Para booleanos, usamos "is" em vez de "get"
        return ativa;
    }

    // ─── SETTERS (escrita com validação) ──────────────────────────────────────
    // Setters permitem MODIFICAR valores, mas com controle.
    // Aqui podemos colocar regras para proteger os dados.

    public void setTitular(String titular) {
        // Validação: nome não pode ser nulo ou vazio
        if (titular != null && !titular.trim().isEmpty()) {
            this.titular = titular;
        } else {
            System.out.println("Erro: nome do titular não pode ser vazio.");
        }
    }

    // Repare que não existe setSaldo() público!
    // O saldo só pode ser alterado via depósito ou saque — isso é encapsulamento.

    // ─── MÉTODOS DE NEGÓCIO ───────────────────────────────────────────────────
    // A lógica de negócio fica DENTRO da classe, não no Main.
    // Isso facilita manutenção: se a regra mudar, só alteramos aqui.

    /**
     * Deposita um valor na conta.
     * Regra: valor deve ser positivo e conta deve estar ativa.
     */
    public void depositar(double valor) {
        if (!ativa) {
            System.out.println("Erro: conta inativa.");
            return;
        }
        if (valor <= 0) {
            System.out.println("Erro: valor de depósito deve ser positivo.");
            return;
        }
        saldo += valor;
        System.out.printf("Depósito de R$ %.2f realizado. Novo saldo: R$ %.2f%n", valor, saldo);
    }

    /**
     * Realiza um saque da conta.
     * Regra: valor não pode ultrapassar o saldo disponível.
     */
    public void sacar(double valor) {
        if (!ativa) {
            System.out.println("Erro: conta inativa.");
            return;
        }
        if (valor <= 0) {
            System.out.println("Erro: valor de saque deve ser positivo.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Erro: saldo insuficiente.");
            return;
        }
        saldo -= valor;
        System.out.printf("Saque de R$ %.2f realizado. Novo saldo: R$ %.2f%n", valor, saldo);
    }

    /**
     * Exibe um extrato resumido da conta.
     */
    public void exibirExtrato() {
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│         EXTRATO DA CONTA        │");
        System.out.println("├─────────────────────────────────┤");
        System.out.printf( "│ Conta:   %-23s │%n", numeroConta);
        System.out.printf( "│ Titular: %-23s │%n", titular);
        System.out.printf( "│ Saldo:   R$ %-20.2f │%n", saldo);
        System.out.printf( "│ Status:  %-23s │%n", ativa ? "Ativa" : "Inativa");
        System.out.println("└─────────────────────────────────┘");
    }

    public void encerrarConta() {
        this.ativa = false;
        System.out.println("Conta " + numeroConta + " encerrada.");
    }
}
