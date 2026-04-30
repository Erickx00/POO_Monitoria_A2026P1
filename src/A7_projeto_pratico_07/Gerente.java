package A7_projeto_pratico_07;

/**
 * PROJETO PRÁTICO — Sistema de RH
 * Arquivo: Gerente.java — SUBCLASSE
 */
public class Gerente extends Funcionario {

    private int tamanhoEquipe;
    private double percentualBonus; // % sobre salário base

    public Gerente(String nome, String cpf, String departamento,
                   double salarioBase, int tamanhoEquipe, double percentualBonus) {
        super(nome, cpf, "Gerente", departamento, salarioBase);
        this.tamanhoEquipe = tamanhoEquipe;
        this.percentualBonus = percentualBonus;
    }

    @Override
    public double calcularSalario() {
        double bonus = salarioBase * (percentualBonus / 100.0);
        double adicionalEquipe = tamanhoEquipe * 150.0; // R$150 por pessoa gerenciada
        return salarioBase + bonus + adicionalEquipe;
    }

    @Override
    public String getTipo() { return "GERENTE"; }
}
