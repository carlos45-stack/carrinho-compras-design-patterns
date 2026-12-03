package carrinho.desconto;

import carrinho.frete.Dinheiro;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CupomPercentual extends CupomDecorator {

    private final double percentual;
    private final String codigo;

    public CupomPercentual(Preco preco, double percentual, String codigo) {
        super(preco);
        this.percentual = percentual;
        this.codigo = codigo;
    }

    @Override
    public double valor() {
        double anterior = preco.valor();
        return Dinheiro.arredondar(anterior * (1 - percentual / 100));
    }

    @Override
    public List<String> descricao() {
        double desconto = preco.valor() - valor();
        List<String> linhas = new ArrayList<>(preco.descricao());
        linhas.add(String.format(Locale.US, "Cupom %s (-%.0f%%): -R$ %.2f", codigo, percentual, desconto));
        return linhas;
    }
}
