package carrinho.frete;

public class RetiradaNaLoja implements FreteStrategy {

    @Override
    public String nome() {
        return "Retirada na loja";
    }

    @Override
    public double calcular(double pesoKg, double subtotal) {
        return 0.0;
    }

    @Override
    public int prazoDias() {
        return 1;
    }
}
