package A9_streams_09;

/**
 * Modelo de dados usado nos exemplos de Stream.
 * Representa um funcionário com departamento, cargo e salário.
 */
public class Funcionario {

    public enum Departamento {
        ENGENHARIA, PRODUTO, MARKETING, RH, FINANCEIRO
    }

    private String nome;
    private Departamento departamento;
    private String cargo;
    private double salario;
    private int anosExperiencia;

    public Funcionario(String nome, Departamento departamento, String cargo,
                       double salario, int anosExperiencia) {
        this.nome = nome;
        this.departamento = departamento;
        this.cargo = cargo;
        this.salario = salario;
        this.anosExperiencia = anosExperiencia;
    }

    // Getters
    public String getNome() { return nome; }
    public Departamento getDepartamento() { return departamento; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }
    public int getAnosExperiencia() { return anosExperiencia; }

    @Override
    public String toString() {
        return String.format("%-20s | %-12s | %-20s | R$%8.2f | %d anos",
                nome, departamento, cargo, salario, anosExperiencia);
    }
}
