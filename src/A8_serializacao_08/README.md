# A8 - Serialização em Java

## O que é Serialização?

Serialização é o processo de converter um **objeto Java em uma sequência de bytes**, permitindo:
- Salvar objetos em arquivos (persistência)
- Transmitir objetos pela rede
- Copiar objetos entre JVMs

A **desserialização** é o processo inverso: reconstruir o objeto a partir dos bytes.

---

## Interfaces e Classes Principais

| Recurso | Descrição |
|---|---|
| `Serializable` | Interface marcadora — não tem métodos, apenas "autoriza" a serialização |
| `ObjectOutputStream` | Escreve objetos serializados em um stream de saída |
| `ObjectInputStream` | Lê e reconstrói objetos a partir de um stream de entrada |
| `transient` | Palavra-chave que exclui um campo da serialização |
| `serialVersionUID` | Identificador de versão da classe; evita `InvalidClassException` |

---

## Classes deste módulo

- **`Produto.java`** — Classe serializável simples com `serialVersionUID`
- **`Pedido.java`** — Objeto composto (contém lista de `Produto`)
- **`SerializacaoUtil.java`** — Utilitário genérico para salvar/carregar objetos
- **`Main.java`** — Demonstração completa: salvar, carregar e comparar objetos

---

## Conceitos Importantes

### `serialVersionUID`
```java
private static final long serialVersionUID = 1L;
```
Sempre declare este campo. Se você alterar a classe sem atualizar o UID,
a desserialização de arquivos antigos lançará `InvalidClassException`.

### Campo `transient`
```java
private transient String senha; // não será serializado
```
Use para campos sensíveis (senhas, tokens) ou campos que não fazem sentido
fora da JVM atual (conexões de banco, threads, etc.).

### Serialização de objetos compostos
Todos os objetos referenciados também precisam implementar `Serializable`.
Se `Pedido` contém `List<Produto>`, então `Produto` também deve ser serializável.

---

## Como executar

Compile e rode `Main.java`. O programa irá:
1. Criar um `Pedido` com produtos
2. Salvar em `pedido.ser`
3. Carregar de volta do arquivo
4. Comparar os valores para validar a integridade

---

## Boas Práticas

- Sempre declare `serialVersionUID` explicitamente
- Use `transient` em campos sensíveis ou não-serializáveis
- Prefira serialização customizada (`writeObject`/`readObject`) para classes complexas
- Considere alternativas modernas: JSON (Jackson/Gson), XML, Protocol Buffers
