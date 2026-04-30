# 📘 Módulo 06 — Classes Abstratas

## O que é uma Classe Abstrata?

Uma **classe abstrata** é uma classe que **não pode ser instanciada diretamente** — ela só existe para ser herdada.

```java
Veiculo v = new Veiculo(); // ❌ ERRO: não pode instanciar classe abstrata
Carro c = new Carro();     // ✅ OK: Carro herda de Veiculo
```

## Por que usar Classes Abstratas?

Quando você quer:
1. **Forçar** que subclasses implementem certos métodos
2. **Compartilhar** código entre classes relacionadas (diferente da interface)

## Métodos Abstratos vs Concretos

```java
public abstract class Veiculo {

    // Método CONCRETO: tem implementação, subclasses herdam normalmente
    public void ligar() {
        System.out.println("Vrum! Ligado.");
    }

    // Método ABSTRATO: sem implementação, subclasses DEVEM implementar
    public abstract void acelerar();
    public abstract String getTipo();
}
```

## Interface vs Classe Abstrata — Quando usar cada um?

| Situação | Use... |
|----------|--------|
| Definir um contrato sem código compartilhado | Interface |
| Compartilhar código + forçar implementações | Classe Abstrata |
| Uma classe precisa "ser" múltiplas coisas | Interface (herança múltipla) |
| Há estado (atributos) a compartilhar | Classe Abstrata |

## Arquivos deste módulo

| Arquivo | Descrição |
|---------|-----------|
| `Veiculo.java` | Classe abstrata com métodos abstratos e concretos |
| `Carro.java` | Implementação concreta |
| `Moto.java` | Implementação concreta |
| `Main.java` | Demonstra o uso |

## Como executar

```bash
javac Main.java
java Main
```

## 🏋️ Desafios

1. Crie uma classe abstrata `Instrumento` com um método abstrato `tocar()` e concreto `afinar()`. Implemente `Violao` e `Piano`.
2. Adicione um atributo `velocidadeAtual` em `Veiculo` e um método concreto `parar()` que zera a velocidade.
3. O que acontece se você tentar instanciar `Veiculo` diretamente? Tente e observe o erro.

---
⬅️ [Interfaces](../A5_interfaces_05) | ➡️ [Próximo: Projeto Prático](../A7_projeto_pratico_07)
