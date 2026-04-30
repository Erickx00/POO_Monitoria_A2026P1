# 📘 Módulo 05 — Interfaces

## O que é uma Interface?

Uma **interface** é um **contrato**: ela define O QUE uma classe deve fazer, mas não COMO fazer.

```java
public interface Pagavel {
    double calcularTotal(); // toda classe que implementar DEVE ter este método
    void processar();
}
```

## Interface vs Classe Abstrata

| | Interface | Classe Abstrata |
|---|---|---|
| Palavra-chave | `interface` / `implements` | `abstract class` / `extends` |
| Herança múltipla | ✅ Uma classe pode implementar várias | ❌ Só pode estender uma |
| Métodos concretos | A partir do Java 8, com `default` | ✅ Pode ter |
| Atributos | Só constantes (`static final`) | ✅ Pode ter qualquer atributo |
| Uso ideal | Definir capacidades/contratos | Compartilhar implementação base |

## Sintaxe

```java
// Declaração
public interface Pagavel {
    double calcularTotal();
    void processar();
}

// Implementação
public class Boleto implements Pagavel {
    @Override
    public double calcularTotal() { return valor * 1.02; }

    @Override
    public void processar() { System.out.println("Gerando boleto..."); }
}
```

## Arquivos deste módulo

| Arquivo | Descrição |
|---------|-----------|
| `Pagavel.java` | Interface que define o contrato de pagamento |
| `Boleto.java` | Implementação via boleto |
| `CartaoCredito.java` | Implementação via cartão |
| `Main.java` | Demonstra o uso do contrato |

## Como executar

```bash
javac Main.java
java Main
```

## 🏋️ Desafios

1. Crie uma interface `Imprimivel` com o método `imprimir()`.
2. Faça `Boleto` implementar tanto `Pagavel` quanto `Imprimivel`.
3. Crie uma interface `Autenticavel` com `autenticar(String senha)` e implemente numa classe `ContaOnline`.

---
⬅️ [Polimorfismo](../A4_polimorfismo_04/) | ➡️ [Próximo: Classes Abstratas](../A6_classes_abstratas_06)
