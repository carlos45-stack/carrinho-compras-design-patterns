package carrinho.frete;

/** Frete grátis a partir de um valor mínimo; abaixo disso cobra como PAC. */
public class FreteGratisAcimaDe implements FreteStrategy {

    private final double valorMinimo;
    private final FretePac fallback = new FretePac();

    public FreteGratisAcimaDe(double valorMinimo) {
        this.valorMinimo = valorMinimo;
    }

    public double getValorMinimo() {
        return valorMinimo;
    }

    @Override
    public String nome() {
        return "grátis promocional";
    }

    @Override
    public double calcular(double pesoKg, double subtotal) {
        if (subtotal >= valorMinimo) {
            return 0.0;
        }
        return fallback.calcular(pesoKg, subtotal);
    }

    @Override
    public int prazoDias() {
        return fallback.prazoDias();
    }
}
