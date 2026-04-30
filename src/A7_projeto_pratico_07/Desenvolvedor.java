package A7_projeto_pratico_07;

/**
 * PROJETO PRÁTICO — Sistema de RH
 * Arquivo: Desenvolvedor.java — SUBCLASSE
 *
 * Desenvolvedor herda de Funcionario e adiciona:
 * - Bônus por tecnologias dominadas
 * - Nível de senioridade
 */
public class Desenvolvedor extends Funcionario {

    public enum Senioridade { JUNIOR, PLENO, SENIOR }

    private Senioridade senioridade;
    private String[] tecnologias;

    public Desenvolvedor(String nome, String cpf, String departamento,
                         double salarioBase, Senioridade senioridade, String[] tecnologias) {
        super(nome, cpf, "Desenvolvedor", departamento, salarioBase);
        this.senioridade = senioridade;
        this.tecnologias = tecnologias;
    }

    // ─── POLIMORFISMO: sobrescreve calcularSalario() ──────────────────────────
    @Override
    public double calcularSalario() {
        double multiplicador = switch (senioridade) {
            case JUNIOR -> 1.0;
            case PLENO  -> 1.3;
            case SENIOR -> 1.7;
        };
        // Bônus: R$200 por tecnologia além da primeira
        double bonusTech = Math.max(0, tecnologias.length - 1) * 200.0;
        return (salarioBase * multiplicador) + bonusTech;
    }

    @Override
    public String getTipo() {
        return "DEV " + senioridade;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.print("  Tecnologias: ");
        for (int i = 0; i < tecnologias.length; i++) {
            System.out.print(tecnologias[i] + (i < tecnologias.length - 1 ? ", " : ""));
        }
        System.out.println();
    }
}
