# ☕ Java POO — Material de Monitoria

> Repositório educacional com foco em **Programação Orientada a Objetos em Java**, organizado de forma progressiva para iniciantes.

---

## 📌 Introdução

Este repositório foi criado como material de apoio para as aulas de monitoria de Programação Orientada a Objetos (POO) em Java. Cada módulo apresenta um conceito de forma isolada, com exemplos comentados e desafios para praticar.

O conteúdo é progressivo — **comece pelo módulo 01 e avance na ordem**. Cada conceito novo se apoia nos anteriores.

---

## 🎯 Objetivo

- Ensinar os pilares da POO de forma clara e prática
- Oferecer exemplos reais e comentados em Java
- Preparar o estudante para desenvolver sistemas orientados a objetos com qualidade

---

## 📚 Conteúdos Abordados

| # | Módulo | Conceitos-chave |
|---|--------|----------------|
| 01 | [Classes e Objetos](src/A1_classes_e_objetos_01) | `class`, `new`, atributos, métodos, construtores |
| 02 | [Encapsulamento](src/A2_encapsulamento_02) | `private/public/protected`, getters, setters |
| 03 | [Herança](src/A3_heranca_03) | `extends`, reuso de código, `super` |
| 04 | [Polimorfismo](src/A4_polimorfismo_04) | `@Override`, sobrecarga, upcasting |
| 05 | [Interfaces](src/A5_interfaces_05) | `interface`, `implements`, contratos |
| 06 | [Classes Abstratas](src/A6_classes_abstratas_06) | `abstract`, métodos abstratos vs concretos |
| 07 | [Projeto Prático](src/A7_projeto_pratico_07) | Sistema completo integrando todos os conceitos |

---

## 🛠️ Como Executar os Exemplos

### Pré-requisitos
- Java JDK 21 ou superior instalado
- Um editor de código (VS Code, IntelliJ, Eclipse)

### Compilando e rodando

```bash
# Entre na pasta do módulo desejado
cd classes_e_objetos_01

# Compile o arquivo
javac Main.java

# Execute
java Main
```

> 💡 Todos os exemplos possuem uma classe `Main` com o método `main()` para facilitar a execução.

---

## 📂 Estrutura de Pastas

```
java-poo/
│
├── README.md                    ← Você está aqui
│
├── classes_e_objetos_01/
│   ├── README.md                ← Explicação do conceito
│   ├── Pessoa.java              ← Classe de exemplo
│   └── Main.java                ← Programa principal
│
├── 02-encapsulamento/
│   ├── README.md
│   ├── ContaBancaria.java
│   └── Main.java
│
├── 03-heranca/
│   ├── README.md
│   ├── Animal.java
│   ├── Cachorro.java
│   ├── Gato.java
│   └── Main.java
│
├── 04-polimorfismo/
│   ├── README.md
│   ├── Forma.java
│   ├── Circulo.java
│   ├── Retangulo.java
│   ├── Calculadora.java
│   └── Main.java
│
├── 05-interfaces/
│   ├── README.md
│   ├── Pagavel.java
│   ├── Boleto.java
│   ├── CartaoCredito.java
│   └── Main.java
│
├── 06-classes-abstratas/
│   ├── README.md
│   ├── Veiculo.java
│   ├── Carro.java
│   ├── Moto.java
│   └── Main.java
│
└── 07-projeto-pratico/
    ├── README.md
    ├── Funcionario.java
    ├── Desenvolvedor.java
    ├── Gerente.java
    ├── Estagiario.java
    ├── Pagavel.java
    ├── Relatorio.java
    └── Main.java
```

---

## 👨‍🏫 Sobre este Material

Este repositório é mantido como **material oficial de monitoria**. Os exemplos foram cuidadosamente escolhidos para refletir situações reais do desenvolvimento de software.

Se tiver dúvidas, abra uma *Issue* ou entre em contato com o monitor responsável.

---

## 📎 Exemplos de Uso Rápido

```java
// Criando um objeto (módulo 01)
Pessoa p = new Pessoa("Ana", 20);
p.apresentar();

// Usando herança (módulo 03)
Animal a = new Cachorro("Rex");
a.fazerSom(); // "Au au!"

// Polimorfismo (módulo 04)
Forma f = new Circulo(5.0);
System.out.println(f.calcularArea()); // 78.53...
```

---

*Material produzido para fins educacionais. Sinta-se livre para estudar, adaptar e compartilhar com seus colegas.* 🚀
