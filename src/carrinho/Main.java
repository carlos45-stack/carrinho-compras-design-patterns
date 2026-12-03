package carrinho;

import carrinho.desconto.CupomPercentual;
import carrinho.desconto.CupomValorFixo;
import carrinho.frete.FreteGratisAcimaDe;
import carrinho.frete.FreteSedex;
import carrinho.frete.RetiradaNaLoja;
import carrinho.modelo.Carrinho;
import carrinho.modelo.Produto;
import carrinho.modelo.ResumoPedido;

import java.util.Locale;

/** Demonstração em console do módulo de carrinho de compras. */
public class Main {

    private static void imprimir(String titulo, Carrinho carrinho) {
        ResumoPedido resumo = carrinho.calcularTotal();
        System.out.println("\n=== " + titulo + " ===");
        for (String linha : resumo.detalhes()) {
            System.out.println("   " + linha);
        }
        System.out.println(String.format(Locale.US,
                "   TOTAL: R$ %.2f  (entrega em %d dia(s) úteis)", resumo.total(), resumo.prazoDias()));
    }

    public static void main(String[] args) {
        Produto teclado = new Produto("TEC-01", "Teclado mecânico", 250.00, 1.0);
        Produto mouse = new Produto("MOU-02", "Mouse sem fio", 90.00, 0.3);

        Carrinho carrinho = new Carrinho();
        carrinho.adicionar(teclado);
        carrinho.adicionar(mouse, 2);

        // 1) Frete padrão (PAC), sem cupom
        imprimir("PAC, sem cupom", carrinho);

        // 2) Troca a estratégia em tempo de execução, sem mexer no Carrinho
        carrinho.definirFrete(new FreteSedex());
        imprimir("Troca para SEDEX", carrinho);

        // 3) Frete grátis promocional (subtotal 430 >= 400)
        carrinho.definirFrete(new FreteGratisAcimaDe(400));
        imprimir("Frete grátis acima de R$ 400", carrinho);

        // 4) Empilhando cupons (Decorator): 10% e depois R$ 20 fixos
        carrinho.aplicarCupom(preco -> new CupomPercentual(preco, 10, "PROMO10"));
        carrinho.aplicarCupom(preco -> new CupomValorFixo(preco, 20, "BEMVINDO20"));
        imprimir("Frete grátis + 2 cupons empilhados", carrinho);

        // 5) Retirada na loja
        carrinho.definirFrete(new RetiradaNaLoja());
        imprimir("Retirada na loja + cupons", carrinho);
    }
}
