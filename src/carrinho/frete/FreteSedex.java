package carrinho.frete;

public class FreteSedex implements FreteStrategy {

    @Override
    public String nome() {
        return "SEDEX (expresso)";
    }

    @Override
    public double calcular(double pesoKg, double subtotal) {
        return Dinheiro.arredondar(25.0 + 8.0 * pesoKg);
    }

    @Override
    public int prazoDias() {
        return 2;
    }
}
