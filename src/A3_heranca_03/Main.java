package A3_heranca_03;

/**
 * MÓDULO 03 — Herança
 * Arquivo: Main.java
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== MÓDULO 03: Herança ===\n");

        Cachorro rex = new Cachorro("Rex", 3, "Labrador");
        Gato mimi = new Gato("Mimi", 5, true);

        // ─── MÉTODOS HERDADOS ─────────────────────────────────────────────────
        // Mesmo sem definir esses métodos em Cachorro e Gato,
        // eles os herdaram de Animal e já funcionam!
        System.out.println("--- Métodos herdados de Animal ---");
        rex.comer();
        rex.dormir();
        mimi.comer();

        // ─── MÉTODOS PRÓPRIOS DE CADA SUBCLASSE ──────────────────────────────
        System.out.println("\n--- Comportamentos específicos ---");
        rex.latir();
        rex.buscarBola();
        mimi.miar();
        mimi.ronronar();

        // ─── APRESENTAÇÃO (método sobrescrito) ───────────────────────────────
        System.out.println("\n--- Apresentações ---");
        rex.apresentar();
        System.out.println();
        mimi.apresentar();

        // ─── VERIFICANDO HIERARQUIA ───────────────────────────────────────────
        // Todo Cachorro É UM Animal (relação "is-a")
        System.out.println("\n--- Verificação de tipo ---");
        // Guardamos como Animal (upcasting) — assim podemos usar instanceof livremente
        Animal a1 = rex;
        Animal a2 = mimi;
        System.out.println("rex  é um Animal?   " + (a1 instanceof Animal));
        System.out.println("rex  é um Cachorro? " + (a1 instanceof Cachorro));
        System.out.println("rex  é um Gato?     " + (a1 instanceof Gato));
        System.out.println("mimi é um Cachorro? " + (a2 instanceof Cachorro));
        System.out.println("mimi é um Gato?     " + (a2 instanceof Gato));
    }
}
