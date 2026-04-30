# 📘 Módulo 02 — Encapsulamento

## O que é Encapsulamento?

**Encapsulamento** é o princípio de **esconder os detalhes internos** de uma classe e controlar o acesso aos seus dados.

> Pense em um carro: você usa o volante e o pedal, mas não precisa saber como o motor funciona por dentro. O motor está "encapsulado".

## Por que encapsular?

Sem encapsulamento, qualquer parte do código poderia fazer isto:

```java
ContaBancaria conta = new ContaBancaria();
conta.saldo = -999999; // 😱 Isso é um problema!
```

Com encapsulamento, o saldo é protegido e só pode ser alterado através de métodos controlados.

## Modificadores de Acesso

| Modificador | Visível para... |
|-------------|----------------|
| `public` | Qualquer classe |
| `private` | Apenas a própria classe |
| `protected` | A própria classe e subclasses |
| *(sem modificador)* | Classes do mesmo pacote |

## Getters e Setters

São métodos que permitem **ler** (`get`) e **modificar** (`set`) atributos privados com segurança:

```java
// Getter — lê o valor
public double getSaldo() {
    return saldo;
}

// Setter — modifica com validação
public void setSaldo(double valor) {
    if (valor >= 0) {       // validação antes de aceitar
        this.saldo = valor;
    }
}
```

## Arquivos deste módulo

| Arquivo | Descrição |
|---------|-----------|
| `ContaBancaria.java` | Classe com atributos privados e getters/setters |
| `Main.java` | Demonstra acesso correto (e bloqueado) aos dados |

## Como executar

```bash
javac Main.java
java Main
```

## 🏋️ Desafios

1. Adicione um atributo `titular` (String) privado à `ContaBancaria` com getter e setter.
2. Crie um setter para o `saldo` que rejeite valores negativos com uma mensagem de erro.
3. Crie uma classe `Aluno` encapsulada com `nome`, `matricula` e `mediaFinal`. O setter da média deve aceitar apenas valores entre 0 e 10.

---
⬅️ [Classes e Objetos](../A1_classes_e_objetos_01/) | ➡️ [Próximo: Herança](../A3_heranca_03/)
