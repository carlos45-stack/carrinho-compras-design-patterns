package carrinho.desconto;

import carrinho.frete.Dinheiro;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CupomValorFixo extends CupomDecorator {

    private final double desconto;
    private final String codigo;

    public CupomValorFixo(Preco preco, double desconto, String codigo) {
        super(preco);
        this.desconto = desconto;
        this.codigo = codigo;
    }

    @Override
    public double valor() {
        // nunca deixa o total ficar negativo
        return Dinheiro.arredondar(Math.max(0.0, preco.valor() - desconto));
    }

    @Override
    public List<String> descricao() {
        double aplicado = preco.valor() - valor();
        List<String> linhas = new ArrayList<>(preco.descricao());
        linhas.add(String.format(Locale.US, "Cupom %s (-R$ %.2f): -R$ %.2f", codigo, desconto, aplicado));
        return linhas;
    }
}
