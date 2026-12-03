package carrinho.desconto;

import java.util.List;

/**
 * Padrão DECORATOR (estrutural): cupons de desconto empilháveis.
 *
 * Preco é o Component: algo que tem valor e uma descrição do que foi aplicado.
 */
public interface Preco {

    double valor();

    List<String> descricao();
}
