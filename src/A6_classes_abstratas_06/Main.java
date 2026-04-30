package A6_classes_abstratas_06;

/**
 * MÓDULO 06 — Classes Abstratas
 * Arquivo: Main.java
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== MÓDULO 06: Classes Abstratas ===\n");

        // Veiculo v = new Veiculo(...); // ← ERRO de compilação! Não pode instanciar abstrata

        Carro carro = new Carro("Toyota", "Corolla", 2023, 4, "Gasolina");
        Moto moto = new Moto("Honda", "CB 650R", 2022, false);

        System.out.println("--- Teste com Carro ---");
        carro.ligar();
        carro.acelerar(60);
        carro.acelerar(80);
        carro.acelerar(100); // deve atingir o máximo
        carro.exibirStatus();
        carro.parar();
        carro.abrirPortaMalas();

        System.out.println("\n--- Teste com Moto ---");
        moto.ligar();
        moto.acelerar(80);
        moto.empinar();
        moto.exibirStatus();
        moto.parar();

        // ─── POLIMORFISMO COM CLASSE ABSTRATA ─────────────────────────────────
        System.out.println("\n--- Frota de veículos (polimorfismo) ---");
        Veiculo[] frota = { carro, moto };

        for (Veiculo v : frota) {
            v.ligar();
            v.acelerar(50);
            v.exibirStatus();
            System.out.println();
        }
    }
}
