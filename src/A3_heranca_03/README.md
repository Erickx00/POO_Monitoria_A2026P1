# 📘 Módulo 03 — Herança

## O que é Herança?

**Herança** permite que uma classe "herde" atributos e métodos de outra classe.

- A classe que herda é chamada de **subclasse** (ou classe filha)
- A classe que é herdada é chamada de **superclasse** (ou classe pai)

```
Animal (superclasse)
 ├── Cachorro (subclasse)
 └── Gato (subclasse)
```

## Por que usar Herança?

Sem herança, você repetiria o mesmo código em várias classes:

```
Cachorro { nome, idade, comer(), dormir(), latir() }
Gato     { nome, idade, comer(), dormir(), miar()  }
Peixe    { nome, idade, comer(), dormir(), nadar() }
```

Com herança, o código comum fica na superclasse:

```
Animal   { nome, idade, comer(), dormir() }  ← código compartilhado
 ├── Cachorro { latir() }                    ← só o específico
 └── Gato     { miar()  }
```

## Sintaxe em Java

```java
// Superclasse
public class Animal {
    String nome;
    public void comer() { ... }
}

// Subclasse usa "extends"
public class Cachorro extends Animal {
    // herda nome e comer() automaticamente
    public void latir() { ... }
}
```

## A palavra-chave `super`

```java
public class Cachorro extends Animal {

    public Cachorro(String nome) {
        super(nome); // chama o construtor da superclasse Animal
    }

    public void apresentar() {
        super.apresentar(); // chama o método apresentar() do Animal
        System.out.println("E eu sei latir!");
    }
}
```

## Arquivos deste módulo

| Arquivo | Descrição |
|---------|-----------|
| `Animal.java` | Superclasse com atributos e métodos comuns |
| `Cachorro.java` | Subclasse com comportamento específico |
| `Gato.java` | Subclasse com comportamento específico |
| `Main.java` | Demonstra o uso da hierarquia |

## Como executar

```bash
javac Main.java
java Main
```

## 🏋️ Desafios

1. Crie uma subclasse `Peixe` que herda de `Animal` e tem o método `nadar()`.
2. Crie uma superclasse `Funcionario` com `nome` e `salario`, e duas subclasses: `Gerente` (com `bonus`) e `Estagiario` (com `cargaHoraria`).
3. Experimente chamar `super.fazerSom()` dentro de uma subclasse — o que acontece?

---
⬅️ [Encapsulamento](../A2_encapsulamento_02/) | ➡️ [Próximo: Polimorfismo](../A4_polimorfismo_04/)
