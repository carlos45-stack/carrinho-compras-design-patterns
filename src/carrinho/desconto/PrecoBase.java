package carrinho.desconto;

import java.util.List;
import java.util.Locale;

/** ConcreteComponent: o subtotal dos itens, sem descontos. */
public class PrecoBase implements Preco {

    private final double subtotal;

    public PrecoBase(double subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public double valor() {
        return subtotal;
    }

    @Override
    public List<String> descricao() {
        return List.of(String.format(Locale.US, "Subtotal: R$ %.2f", subtotal));
    }
}
