package carrinho.frete;

public class FretePac implements FreteStrategy {

    @Override
    public String nome() {
        return "PAC (econômico)";
    }

    @Override
    public double calcular(double pesoKg, double subtotal) {
        return Dinheiro.arredondar(15.0 + 4.0 * pesoKg);
    }

    @Override
    public int prazoDias() {
        return 8;
    }
}
