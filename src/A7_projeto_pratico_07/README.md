# 📘 Módulo 07 — Projeto Prático: Sistema de RH

## Sobre o Projeto

Este módulo integra **todos os conceitos** dos módulos anteriores em um sistema real de Recursos Humanos.

O sistema simula o gerenciamento de funcionários de uma empresa de tecnologia, incluindo cálculo de salários, relatórios e diferentes tipos de vínculo empregatício.

## Conceitos Utilizados

| Conceito | Onde aparece |
|----------|-------------|
| Classes e Objetos | Todas as classes do sistema |
| Encapsulamento | Atributos `private` com getters/setters em toda a hierarquia |
| Herança | `Desenvolvedor`, `Gerente`, `Estagiario` herdam de `Funcionario` |
| Polimorfismo | `calcularSalario()` sobrescrito em cada subclasse |
| Interface | `Pagavel` usada para processar pagamentos de formas diferentes |
| Classe Abstrata | `Funcionario` é abstrata — não existe "funcionário genérico" |

## Diagrama de Classes (UML simplificado)

```
         <<interface>>
           Pagavel
         ┌──────────┐
         │calcularTotal()│
         │processar()    │
         └──────┬───┘
                │ implements
                │
         <<abstract>>
          Funcionario
    ┌─────────────────────┐
    │- nome: String        │
    │- cpf: String         │
    │- salarioBase: double │
    ├─────────────────────┤
    │+ calcularSalario()* │ ← abstrato
    │+ exibirInfo()       │ ← concreto
    └──────────┬──────────┘
               │ extends
    ┌──────────┼──────────┐
    │          │          │
Desenvolvedor  Gerente  Estagiario
```

## Arquivos do Projeto

| Arquivo | Descrição |
|---------|-----------|
| `Pagavel.java` | Interface de pagamento |
| `Funcionario.java` | Classe abstrata base |
| `Desenvolvedor.java` | Funcionário com bônus por tecnologia |
| `Gerente.java` | Funcionário com bônus por equipe |
| `Estagiario.java` | Bolsista com carga horária |
| `Relatorio.java` | Gera relatórios da equipe |
| `Main.java` | Ponto de entrada — monta a equipe e gera relatórios |

## Como executar

```bash
javac Main.java
java Main
```

---
⬅️ [Classes Abstratas](../A6_classes_abstratas_06) | 🏠 [Voltar ao início](../../README.md)
