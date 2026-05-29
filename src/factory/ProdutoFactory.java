package factory;

import model.Produto;

/**
 * PADRÃO FACTORY METHOD — Creator (Criador Abstrato)
 *
 * Define o método criarProduto() que cada subclasse deve implementar.
 * A ideia é: quem usa a factory não precisa saber qual Produto concreto
 * será criado — só chama criarProduto() e recebe um Produto pronto.
 *
 * Estrutura do padrão:
 *   ProdutoFactory (esta classe)   ← Creator
 *   ├── HamburguerFactory          ← Concrete Creator → cria Hamburguer
 *   ├── BebidaFactory              ← Concrete Creator → cria Bebida
 *   └── SobremesaFactory           ← Concrete Creator → cria Sobremesa
 */
public abstract class ProdutoFactory {

    /**
     * Método fábrica — cada subclasse decide qual Produto concreto criar.
     *
     * @param id        ID do produto no cardápio
     * @param nome      Nome do produto
     * @param descricao Descrição detalhada
     * @param preco     Preço de venda
     * @param extras    Parâmetros extras específicos de cada tipo
     * @return Produto concreto criado
     */
    public abstract Produto criarProduto(int id, String nome, String descricao,
                                         double preco, String... extras);

    /** Retorna a categoria dos produtos desta factory (para exibição). */
    public abstract String getCategoria();
}
