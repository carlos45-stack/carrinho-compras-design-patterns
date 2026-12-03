package carrinho;

import carrinho.desconto.CupomPercentual;
import carrinho.desconto.CupomValorFixo;
import carrinho.frete.FreteGratisAcimaDe;
import carrinho.frete.FretePac;
import carrinho.frete.FreteSedex;
import carrinho.frete.RetiradaNaLoja;
import carrinho.modelo.Carrinho;
import carrinho.modelo.Produto;
import carrinho.modelo.ResumoPedido;

/**
 * Testes sem dependências externas (sem JUnit): cada teste lança AssertionError
 * ao falhar, e o main reporta o resultado e encerra com código 1 se algum falhar.
 */
public class TesteCarrinho {

    private static final Produto TECLADO = new Produto("TEC-01", "Teclado", 250.0, 1.0);
    private static final Produto MOUSE = new Produto("MOU-02", "Mouse", 90.0, 0.3);

    private static int executados = 0;
    private static int falhas = 0;

    private static Carrinho carrinhoBase() {
        Carrinho c = new Carrinho();
        c.adicionar(TECLADO);
        c.adicionar(MOUSE, 2); // subtotal 430, peso 1.6 kg
        return c;
    }

    private static void igual(double esperado, double atual) {
        if (Math.abs(esperado - atual) > 0.001) {
            throw new AssertionError("esperado " + esperado + " mas foi " + atual);
        }
    }

    private static void lanca(Class<? extends Exception> tipo, Runnable acao) {
        try {
            acao.run();
        } catch (Exception e) {
            if (tipo.isInstance(e)) {
                return;
            }
            throw new AssertionError("esperado " + tipo.getSimpleName() + " mas foi " + e);
        }
        throw new AssertionError("esperado " + tipo.getSimpleName() + " mas nada foi lançado");
    }

    private static void teste(String nome, Runnable corpo) {
        executados++;
        try {
            corpo.run();
            System.out.println("ok   " + nome);
        } catch (AssertionError | RuntimeException e) {
            falhas++;
            System.out.println("FALHA " + nome + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // --- frete (Strategy)
        teste("frete_pac", () -> igual(21.4, new FretePac().calcular(1.6, 430)));
        teste("frete_sedex", () -> igual(37.8, new FreteSedex().calcular(1.6, 430)));
        teste("frete_gratis_acima_do_minimo", () -> igual(0.0, new FreteGratisAcimaDe(400).calcular(1.6, 430)));
        teste("frete_gratis_abaixo_do_minimo_cobra_pac", () -> igual(21.4, new FreteGratisAcimaDe(500).calcular(1.6, 430)));
        teste("frete_retirada", () -> igual(0.0, new RetiradaNaLoja().calcular(1.6, 430)));
        teste("troca_de_estrategia_em_tempo_de_execucao", () -> {
            Carrinho c = carrinhoBase();
            igual(21.4, c.calcularTotal().frete());
            c.definirFrete(new FreteSedex());
            igual(37.8, c.calcularTotal().frete());
        });

        // --- cupons (Decorator)
        teste("cupom_percentual", () -> {
            Carrinho c = carrinhoBase();
            c.aplicarCupom(p -> new CupomPercentual(p, 10, "P10"));
            igual(43.0, c.calcularTotal().descontoTotal());
        });
        teste("cupons_empilhados", () -> {
            Carrinho c = carrinhoBase();
            c.aplicarCupom(p -> new CupomPercentual(p, 10, "P10"));
            c.aplicarCupom(p -> new CupomValorFixo(p, 20, "V20"));
            ResumoPedido r = c.calcularTotal();
            igual(367.0, r.subtotal() - r.descontoTotal()); // 430 -> 387 -> 367
        });
        teste("ordem_dos_cupons_importa", () -> {
            Carrinho c = carrinhoBase();
            c.aplicarCupom(p -> new CupomValorFixo(p, 20, "V20"));
            c.aplicarCupom(p -> new CupomPercentual(p, 10, "P10"));
            ResumoPedido r = c.calcularTotal();
            igual(369.0, r.subtotal() - r.descontoTotal()); // 430 -> 410 -> 369
        });
        teste("valor_fixo_nao_fica_negativo", () -> {
            Carrinho c = new Carrinho();
            c.adicionar(MOUSE);
            c.aplicarCupom(p -> new CupomValorFixo(p, 500, "V500"));
            ResumoPedido r = c.calcularTotal();
            igual(0.0, r.total() - r.frete());
        });

        // --- carrinho
        teste("carrinho_vazio", () -> lanca(IllegalStateException.class, () -> new Carrinho().calcularTotal()));
        teste("quantidade_invalida", () -> lanca(IllegalArgumentException.class, () -> new Carrinho().adicionar(MOUSE, 0)));
        teste("soma_quantidade_do_mesmo_sku", () -> {
            Carrinho c = new Carrinho();
            c.adicionar(MOUSE);
            c.adicionar(MOUSE, 2);
            igual(270.0, c.subtotal());
        });

        System.out.println("\nRan " + executados + " tests, " + falhas + " failure(s)");
        if (falhas > 0) {
            System.exit(1);
        }
        System.out.println("OK");
    }
}
