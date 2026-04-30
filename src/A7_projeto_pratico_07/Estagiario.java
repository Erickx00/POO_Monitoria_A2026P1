package A7_projeto_pratico_07;

/**
 * PROJETO PRÁTICO — Sistema de RH
 * Arquivo: Estagiario.java — SUBCLASSE
 */
public class Estagiario extends Funcionario {

    private int cargaHorariaSemanal; // horas por semana
    private static final double VALE_TRANSPORTE = 250.0;

    public Estagiario(String nome, String cpf, String departamento,
                      double bolsaMensal, int cargaHorariaSemanal) {
        super(nome, cpf, "Estagiário", departamento, bolsaMensal);
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    @Override
    public double calcularSalario() {
        // Estagiário: bolsa proporcional às horas + vale transporte
        double proporcao = cargaHorariaSemanal / 40.0; // 40h = tempo integral
        return (salarioBase * proporcao) + VALE_TRANSPORTE;
    }

    @Override
    public String getTipo() { return "ESTÁGIO"; }
}
