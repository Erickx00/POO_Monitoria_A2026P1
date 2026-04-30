# 📘 Módulo 04 — Polimorfismo

## O que é Polimorfismo?

**Polimorfismo** significa "muitas formas". Em POO, é a capacidade de um objeto se comportar de formas diferentes dependendo do seu tipo real.

## Tipos de Polimorfismo em Java

### 1. Sobrescrita (`@Override`) — Polimorfismo de Subclasse

Uma subclasse redefine um método da superclasse com comportamento diferente:

```java
Animal a1 = new Cachorro("Rex");
Animal a2 = new Gato("Mimi");

a1.fazerSom(); // "Au au!" — executa a versão do Cachorro
a2.fazerSom(); // "Miau!"  — executa a versão do Gato
```

Mesmo sendo do tipo `Animal`, cada objeto executa a **sua própria versão** do método.

### 2. Sobrecarga (`Overload`) — Mesmo nome, parâmetros diferentes

```java
public void calcular(int a) { ... }
public void calcular(int a, int b) { ... }
public void calcular(double a) { ... }
```

Isso não é herança — é ter vários métodos com o mesmo nome na mesma classe.

## Upcasting e Downcasting

```java
// Upcasting: guardar um Cachorro numa variável Animal (automático)
Animal a = new Cachorro("Rex");

// Downcasting: recuperar como Cachorro (requer cast explícito)
Cachorro c = (Cachorro) a;
c.latir(); // agora posso chamar métodos específicos de Cachorro
```

## Arquivos deste módulo

| Arquivo | Descrição |
|---------|-----------|
| `Forma.java` | Superclasse abstrata com método `calcularArea()` |
| `Circulo.java` | Subclasse que sobrescreve `calcularArea()` |
| `Retangulo.java` | Subclasse que sobrescreve `calcularArea()` |
| `Calculadora.java` | Demonstra sobrecarga de métodos |
| `Main.java` | Demonstra polimorfismo em ação |

## Como executar

```bash
javac Main.java
java Main
```

## 🏋️ Desafios

1. Crie uma subclasse `Triangulo` que herda de `Forma` e calcula a área corretamente.
2. Adicione um método sobrecarregado `calcular(double, double, double)` na `Calculadora`.
3. Crie um array de `Forma[]` com diferentes figuras e itere chamando `calcularArea()` em cada uma.

---
⬅️ [Herança](../A3_heranca_03/) | ➡️ [Próximo: Interfaces](../A5_interfaces_05/)
