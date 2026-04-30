# 📘 Módulo 01 — Classes e Objetos

## O que é uma Classe?

Uma **classe** é um modelo (ou "molde") que define como um objeto deve ser.
Ela descreve:
- **Atributos** → características do objeto (ex: nome, idade, cor)
- **Métodos** → comportamentos do objeto (ex: falar, andar, calcular)

```
Classe = Molde
Objeto = Produto feito com o molde
```

## O que é um Objeto?

Um **objeto** é uma instância de uma classe — ou seja, algo concreto criado a partir do molde.

```java
// "Pessoa" é a classe (molde)
// "p1" é o objeto (produto)
Pessoa p1 = new Pessoa("Ana", 20);
```

## Anatomia de uma Classe Java

```java
public class NomeDaClasse {

    // ATRIBUTOS (características)
    tipo nomeDoAtributo;

    // CONSTRUTOR (como criar o objeto)
    public NomeDaClasse(tipo parametro) {
        this.nomeDoAtributo = parametro;
    }

    // MÉTODOS (comportamentos)
    public void nomeDoMetodo() {
        // código aqui
    }
}
```

## Arquivos deste módulo

| Arquivo | Descrição |
|---------|-----------|
| `Pessoa.java` | Classe com atributos, construtor e métodos |
| `Main.java` | Cria objetos e demonstra o uso |

## Como executar

```bash
javac Main.java
java Main
```

## 🏋️ Desafios

1. Crie uma classe `Produto` com os atributos `nome`, `preco` e `quantidade`.
2. Adicione um método `exibirDetalhes()` que imprime todas as informações.
3. No `main`, crie 3 produtos diferentes e chame o método para cada um.

---
⬅️ [Voltar ao início](../../README.md) | ➡️ [Próximo: Encapsulamento](../A2_encapsulamento_02)
