package A8_serializacao_08;

import java.io.Serializable;

/**
 * Representa um produto de um pedido.
 * Implementa Serializable para permitir persistência em arquivo.
 */
public class Produto implements Serializable {

    // Sempre declare o serialVersionUID para controlar versões da classe
    private static final long serialVersionUID = 1L;

    private String nome;
    private double preco;
    private int quantidade;

    // Campo transient: não será incluído na serialização
    // (ex: cache calculado, não precisa ser persistido)
    private transient double precoComCacheTaxas;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.precoComCacheTaxas = preco * 1.1; // 10% de taxa (só em memória)
    }

    public double getSubtotal() {
        return preco * quantidade;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoComCacheTaxas() { return precoComCacheTaxas; }

    @Override
    public String toString() {
        return String.format("Produto{nome='%s', preco=R$%.2f, qtd=%d, subtotal=R$%.2f}",
                nome, preco, quantidade, getSubtotal());
    }
}
