package carrinho.frete;

/** Utilitário de arredondamento para duas casas decimais. */
public final class Dinheiro {

    private Dinheiro() {
    }

    public static double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
