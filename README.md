# Módulo de Carrinho de Compras (Strategy + Decorator) — Java

Prova de conceito em Java (console) do trabalho de UML e Padrões de Projeto.

- **Strategy** (comportamental): `carrinho/frete`, com cálculo de frete intercambiável.
- **Decorator** (estrutural): `carrinho/desconto`, com cupons de desconto empilháveis.

## Como executar

Requer JDK 17 ou superior, sem dependências externas.

```bash
javac -d out $(find src test -name "*.java")   # compilar
java -cp out carrinho.Main                      # demonstração em console
java -cp out carrinho.TesteCarrinho             # testes automatizados
```

No Windows (PowerShell):

```powershell
javac -d out (Get-ChildItem -Recurse src,test -Filter *.java).FullName
java -cp out carrinho.Main
java -cp out carrinho.TesteCarrinho
```

## Estrutura

```
src/carrinho/
  Main.java
  frete/      FreteStrategy, FretePac, FreteSedex, FreteGratisAcimaDe, RetiradaNaLoja, Dinheiro
  desconto/   Preco, PrecoBase, CupomDecorator, CupomPercentual, CupomValorFixo
  modelo/     Produto, ItemCarrinho, ResumoPedido, Carrinho (Context)
test/carrinho/TesteCarrinho.java
```

## Acentos no console

Se os acentos aparecerem como `?` ou caracteres estranhos, force UTF-8 na execução:

```bash
java -Dstdout.encoding=UTF-8 -cp out carrinho.Main
```

No Windows (cmd), rode antes `chcp 65001`.
