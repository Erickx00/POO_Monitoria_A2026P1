# A9 - Streams em Java

## O que são Streams?

Introduzida no **Java 8**, a API Stream permite processar coleções de dados de forma
**declarativa** (diz *o que* fazer, não *como* fazer), similar a consultas SQL.

Um Stream **não armazena dados** — ele processa elementos de uma fonte (coleção, array,
arquivo) passando-os por uma pipeline de operações.

---

## Anatomia de uma Pipeline

```
fonte → operação intermediária → ... → operação terminal
```

```java
lista.stream()               // 1. Fonte
     .filter(x -> x > 10)   // 2. Intermediária (lazy)
     .map(x -> x * 2)        // 3. Intermediária (lazy)
     .collect(toList());     // 4. Terminal (dispara a execução)
```

### Operações Intermediárias (retornam Stream — são lazy)
| Método | O que faz |
|---|---|
| `filter(pred)` | Mantém apenas elementos que satisfazem o predicado |
| `map(func)` | Transforma cada elemento |
| `flatMap(func)` | "Achata" streams aninhados |
| `sorted()` / `sorted(comp)` | Ordena |
| `distinct()` | Remove duplicatas |
| `limit(n)` | Limita a n elementos |
| `peek(action)` | Executa ação sem alterar o stream (útil para debug) |

### Operações Terminais (encerram a pipeline)
| Método | O que faz |
|---|---|
| `collect(collector)` | Acumula em coleção, string, mapa, etc. |
| `forEach(action)` | Itera sobre cada elemento |
| `count()` | Conta os elementos |
| `reduce(identity, op)` | Reduz a um único valor |
| `findFirst()` / `findAny()` | Retorna Optional com o primeiro/qualquer elemento |
| `anyMatch` / `allMatch` / `noneMatch` | Testes booleanos |
| `min()` / `max()` | Menor/maior por comparator |
| `toList()` *(Java 16+)* | Atalho para `collect(Collectors.toList())` |

---

## Classes deste módulo

- **`Funcionario.java`** — Modelo de dados usado nos exemplos
- **`ExemplosBasicos.java`** — filter, map, collect, sorted, distinct
- **`ExemplosAvancados.java`** — groupingBy, flatMap, reduce, statistics
- **`Main.java`** — Executa todos os exemplos com saída comentada

---

## Streams vs. For Loop

```java
// Imperativo (for loop)
List<String> resultado = new ArrayList<>();
for (Funcionario f : funcionarios) {
    if (f.getSalario() > 5000) {
        resultado.add(f.getNome().toUpperCase());
    }
}

// Declarativo (Stream)
List<String> resultado = funcionarios.stream()
    .filter(f -> f.getSalario() > 5000)
    .map(f -> f.getNome().toUpperCase())
    .collect(Collectors.toList());
```

---

## Boas Práticas

- Prefira Streams para transformações e filtragens de coleções
- Não reutilize um Stream depois que a operação terminal foi invocada
- Use `parallelStream()` com cuidado — overhead de sincronização pode ser maior que o ganho
- Para primitivos, prefira `IntStream`, `LongStream`, `DoubleStream` (evitam autoboxing)
