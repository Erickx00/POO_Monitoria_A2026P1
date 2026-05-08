package A8_serializacao_08;

/**
 * A8 - Serialização em Java
 *
 * Demonstra:
 * - Serializar um objeto composto em arquivo
 * - Desserializar e recuperar o estado original
 * - Comportamento do campo transient após desserialização
 * - Uso de try-with-resources para gestão de streams
 */
public class Main {

    private static final String ARQUIVO = "pedido.ser";

    public static void main(String[] args) {
        System.out.println("=== SERIALIZAÇÃO EM JAVA ===\n");

        // 1. Criar o pedido original
        Pedido pedidoOriginal = criarPedidoExemplo();
        System.out.println("--- Pedido ORIGINAL (em memória) ---");
        System.out.println(pedidoOriginal);

        // 2. Verificar campo transient ANTES da serialização
        Produto primeiroProduto = pedidoOriginal.getProdutos().get(0);
        System.out.printf("Campo transient (precoComCacheTaxas) ANTES: R$%.2f%n%n",
                primeiroProduto.getPrecoComCacheTaxas());

        // 3. Serializar (salvar em arquivo)
        try {
            SerializacaoUtil.salvar(pedidoOriginal, ARQUIVO);
        } catch (Exception e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
            return;
        }

        // 4. Desserializar (carregar do arquivo)
        Pedido pedidoCarregado;
        try {
            pedidoCarregado = SerializacaoUtil.carregar(ARQUIVO, Pedido.class);
        } catch (Exception e) {
            System.err.println("Erro ao carregar: " + e.getMessage());
            return;
        }

        System.out.println("\n--- Pedido CARREGADO (do arquivo) ---");
        System.out.println(pedidoCarregado);

        // 5. Verificar campo transient APÓS desserialização
        Produto produtoCarregado = pedidoCarregado.getProdutos().get(0);
        System.out.printf("Campo transient (precoComCacheTaxas) APÓS: R$%.2f%n",
                produtoCarregado.getPrecoComCacheTaxas());
        System.out.println("→ Campo transient voltou ao valor padrão (0.0) após desserialização!\n");

        // 6. Validar integridade dos dados
        validarIntegridade(pedidoOriginal, pedidoCarregado);
    }

    private static Pedido criarPedidoExemplo() {
        Pedido pedido = new Pedido(1001, "João Silva");
        pedido.adicionarProduto(new Produto("Teclado Mecânico", 350.00, 1));
        pedido.adicionarProduto(new Produto("Mouse Gamer", 180.50, 2));
        pedido.adicionarProduto(new Produto("Monitor 24\"", 1200.00, 1));
        return pedido;
    }

    private static void validarIntegridade(Pedido original, Pedido carregado) {
        System.out.println("--- Validação de Integridade ---");

        boolean numerosIguais = original.getNumero() == carregado.getNumero();
        boolean clientesIguais = original.getCliente().equals(carregado.getCliente());
        boolean totaisIguais = Double.compare(original.getTotal(), carregado.getTotal()) == 0;
        boolean quantidadeIgual = original.getProdutos().size() == carregado.getProdutos().size();

        System.out.printf("Número do pedido: %s%n", numerosIguais ? "✔ OK" : "✘ DIVERGENTE");
        System.out.printf("Nome do cliente:  %s%n", clientesIguais ? "✔ OK" : "✘ DIVERGENTE");
        System.out.printf("Total do pedido:  %s (R$%.2f)%n",
                totaisIguais ? "✔ OK" : "✘ DIVERGENTE", carregado.getTotal());
        System.out.printf("Qtd de produtos:  %s (%d itens)%n",
                quantidadeIgual ? "✔ OK" : "✘ DIVERGENTE", carregado.getProdutos().size());

        System.out.println(numerosIguais && clientesIguais && totaisIguais && quantidadeIgual
                ? "\n✔ Serialização e desserialização bem-sucedidas!"
                : "\n✘ Atenção: inconsistências detectadas.");
    }
}
