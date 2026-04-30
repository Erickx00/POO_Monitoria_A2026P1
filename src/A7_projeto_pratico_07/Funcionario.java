package A7_projeto_pratico_07;

/**
 * PROJETO PRÁTICO — Sistema de RH
 * Arquivo: Funcionario.java — CLASSE ABSTRATA + INTERFACE
 *
 * Funcionario é a base de toda a hierarquia.
 * - É ABSTRATA: não existe "funcionário genérico" — sempre é um tipo específico
 * - Implementa PAGAVEL: todo funcionário pode receber salário
 * - Usa ENCAPSULAMENTO: atributos privados com getters
 */
public abstract class Funcionario implements Pagavel {

    // ─── ENCAPSULAMENTO: atributos privados ───────────────────────────────────
    private String nome;
    private String cpf;
    private String cargo;
    private String departamento;
    protected double salarioBase;

    public Funcionario(String nome, String cpf, String cargo, String departamento, double salarioBase) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.departamento = departamento;
        this.salarioBase = salarioBase;
    }

    // ─── GETTERS ──────────────────────────────────────────────────────────────
    public String getNome() { return nome; }
    public String getCpf() { return "***." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-**"; }
    public String getCargo() { return cargo; }
    public String getDepartamento() { return departamento; }
    public double getSalarioBase() { return salarioBase; }

    // ─── MÉTODOS ABSTRATOS ────────────────────────────────────────────────────
    // Cada tipo de funcionário calcula salário diferente
    public abstract double calcularSalario();
    public abstract String getTipo();

    // ─── IMPLEMENTAÇÃO DA INTERFACE Pagavel ───────────────────────────────────
    @Override
    public double calcularTotal() {
        return calcularSalario(); // o "total" de pagamento é o salário calculado
    }

    @Override
    public void processar() {
        System.out.printf("💰 Processando pagamento: %-20s → R$ %,.2f%n",
            nome, calcularSalario());
    }

    // ─── MÉTODO CONCRETO COMPARTILHADO ───────────────────────────────────────
    public void exibirInfo() {
        System.out.println("┌──────────────────────────────────────────┐");
        System.out.printf( "│ %-10s %-31s│%n", getTipo() + ":", nome);
        System.out.printf( "│ CPF:          %-27s│%n", getCpf());
        System.out.printf( "│ Cargo:        %-27s│%n", cargo);
        System.out.printf( "│ Departamento: %-27s│%n", departamento);
        System.out.printf( "│ Salário Base: R$ %,-24.2f│%n", salarioBase);
        System.out.printf( "│ Salário Final: R$ %,-23.2f│%n", calcularSalario());
        System.out.println("└──────────────────────────────────────────┘");
    }
}
