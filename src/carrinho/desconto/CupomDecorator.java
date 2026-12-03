package carrinho.desconto;

import java.util.List;

/** Decorator base: guarda o Preco embrulhado e delega a ele. */
public abstract class CupomDecorator implements Preco {

    protected final Preco preco;

    protected CupomDecorator(Preco preco) {
        this.preco = preco;
    }

    @Override
    public double valor() {
        return preco.valor();
    }

    @Override
    public List<String> descricao() {
        return preco.descricao();
    }
}
