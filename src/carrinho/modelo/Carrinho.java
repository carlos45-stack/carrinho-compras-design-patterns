package carrinho.modelo;

import carrinho.desconto.Preco;
import carrinho.desconto.PrecoBase;
import carrinho.frete.Dinheiro;
import carrinho.frete.FretePac;
import carrinho.frete.FreteStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.UnaryOperator;

/** Context do Strategy: delega o cálculo de frete à estratégia atual. */
public class Carrinho {

    private final List<ItemCarrinho> itens = new ArrayList<>();
    private FreteStrategy frete;
    // cada cupom é uma "fábrica de decorator": recebe um Preco e devolve outro
    private final List<UnaryOperator<Preco>> cupons = new ArrayList<>();

    public Carrinho() {
        this(new FretePac());
    }

    public Carrinho(FreteStrategy frete) {
        this.frete = frete;
    }

    // --- itens ---------------------------------------------------------
    public void adicionar(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        for (ItemCarrinho item : itens) {
            if (item.getProduto().sku().equals(produto.sku())) {
                item.somarQuantidade(quantidade);
                return;
            }
        }
        itens.add(new ItemCarrinho(produto, quantidade));
    }

    public void adicionar(Produto produto) {
        adicionar(produto, 1);
    }

    public void remover(String sku) {
        itens.removeIf(i -> i.getProduto().sku().equals(sku));
    }

    public double subtotal() {
        return Dinheiro.arredondar(itens.stream().mapToDouble(ItemCarrinho::subtotal).sum());
    }

    public double pesoTotal() {
        double peso = itens.stream().mapToDouble(ItemCarrinho::pesoTotal).sum();
        return Math.round(peso * 1000.0) / 1000.0;
    }

    // --- strategy de frete --------------------------------------------
    /** Troca a estratégia de frete em tempo de execução. */
    public void definirFrete(FreteStrategy frete) {
        this.frete = frete;
    }

    // --- decorator de cupons ------------------------------------------
    public void aplicarCupom(UnaryOperator<Preco> fabricaCupom) {
        cupons.add(fabricaCupom);
    }

    // --- fechamento ----------------------------------------------------
    public ResumoPedido calcularTotal() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("O carrinho está vazio.");
        }

        Preco preco = new PrecoBase(subtotal());
        for (UnaryOperator<Preco> fabrica : cupons) {
            preco = fabrica.apply(preco); // embrulha o preço com mais um cupom
        }

        double valorComDesconto = preco.valor();
        double valorFrete = frete.calcular(pesoTotal(), subtotal());
        List<String> detalhes = new ArrayList<>(preco.descricao());
        detalhes.add(String.format(Locale.US, "Frete %s: R$ %.2f", frete.nome(), valorFrete));

        return new ResumoPedido(
                subtotal(),
                Dinheiro.arredondar(subtotal() - valorComDesconto),
                valorFrete,
                Dinheiro.arredondar(valorComDesconto + valorFrete),
                frete.prazoDias(),
                detalhes);
    }
}
