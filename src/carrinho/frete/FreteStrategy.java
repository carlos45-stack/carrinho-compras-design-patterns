package carrinho.frete;

/**
 * Padrão STRATEGY (comportamental): cada forma de calcular frete é uma estratégia.
 *
 * O Carrinho depende apenas desta interface. Criar uma nova modalidade de frete
 * é criar uma nova classe, sem alterar o Carrinho (princípio Aberto/Fechado).
 */
public interface FreteStrategy {

    /** Nome exibido no detalhamento do pedido. */
    String nome();

    /** Valor do frete em reais. */
    double calcular(double pesoKg, double subtotal);

    /** Prazo estimado de entrega, em dias úteis. */
    int prazoDias();
}
