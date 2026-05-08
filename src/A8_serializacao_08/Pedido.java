package A8_serializacao_08;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um pedido com múltiplos produtos.
 *
 * Objeto composto: todos os campos também precisam ser Serializable.
 * - List<Produto>: ArrayList implementa Serializable ✔
 * - Produto: implementa Serializable ✔
 * - LocalDateTime: implementa Serializable ✔
 */
public class Pedido implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numero;
    private String cliente;
    private LocalDateTime dataCriacao;
    private List<Produto> produtos;

    public Pedido(int numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.dataCriacao = LocalDateTime.now();
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public double getTotal() {
        return produtos.stream()
                .mapToDouble(Produto::getSubtotal)
                .sum();
    }

    public int getNumero() { return numero; }
    public String getCliente() { return cliente; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public List<Produto> getProdutos() { return produtos; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("=== Pedido #%d ===\n", numero));
        sb.append(String.format("Cliente: %s\n", cliente));
        sb.append(String.format("Data: %s\n", dataCriacao));
        sb.append("Produtos:\n");
        for (Produto p : produtos) {
            sb.append("  - ").append(p).append("\n");
        }
        sb.append(String.format("TOTAL: R$%.2f\n", getTotal()));
        return sb.toString();
    }
}
