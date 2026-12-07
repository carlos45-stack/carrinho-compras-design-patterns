# Módulo de Carrinho de Compras (Strategy + Decorator) — Java

Prova de conceito em Java (console) do trabalho de UML e Padrões de Projeto.

- **Strategy** (comportamental): `carrinho/frete`, com cálculo de frete intercambiável.
- **Decorator** (estrutural): `carrinho/desconto`, com cupons de desconto empilháveis.


## Estrutura

```
src/carrinho/
  Main.java
  frete/      FreteStrategy, FretePac, FreteSedex, FreteGratisAcimaDe, RetiradaNaLoja, Dinheiro
  desconto/   Preco, PrecoBase, CupomDecorator, CupomPercentual, CupomValorFixo
  modelo/     Produto, ItemCarrinho, ResumoPedido, Carrinho (Context)
test/carrinho/TesteCarrinho.java
```
