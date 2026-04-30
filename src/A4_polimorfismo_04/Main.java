package A4_polimorfismo_04;

/**
 * MÓDULO 04 — Polimorfismo
 * Arquivo: Main.java
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== MÓDULO 04: Polimorfismo ===\n");

        // ─── POLIMORFISMO DE SOBRESCRITA ──────────────────────────────────────
        // Guardamos objetos diferentes numa variável do tipo Forma (upcasting)
        // Java decide qual calcularArea() chamar em TEMPO DE EXECUÇÃO
        System.out.println("--- Polimorfismo: mesma chamada, resultados diferentes ---");

        Forma[] formas = {
            new Circulo(5.0, "Azul"),
            new Retangulo(4.0, 6.0, "Verde"),
            new Circulo(3.0, "Vermelho"),
            new Retangulo(10.0, 2.0, "Amarelo")
        };

        // O loop chama o MESMO método em cada objeto...
        // mas cada um executa a versão CORRETA para seu tipo!
        for (Forma f : formas) {
            f.exibirInfo(); // polimorfismo em ação
        }

        // ─── SOBRECARGA ───────────────────────────────────────────────────────
        System.out.println("\n--- Sobrecarga: mesmo nome, parâmetros diferentes ---");
        Calculadora calc = new Calculadora();

        System.out.println("Resultado: " + calc.somar(2, 3));
        System.out.println("Resultado: " + calc.somar(1, 2, 3));
        System.out.println("Resultado: " + calc.somar(1.5, 2.5));
        System.out.println("Resultado: " + calc.somar("Olá, ", "Mundo!"));
    }
}
