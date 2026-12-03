package carrinho.modelo;

import java.util.List;

public record ResumoPedido(
        double subtotal,
        double descontoTotal,
        double frete,
        double total,
        int prazoDias,
        List<String> detalhes) {
}
