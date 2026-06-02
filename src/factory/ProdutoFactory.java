package factory;

import model.Produto;

/**
 * PADRÃO FACTORY METHOD — Creator (Criador Abstrato)
 */
public abstract class ProdutoFactory {

    /**
     * Método fábrica — cada subclasse decide qual Produto concreto criar.
     * @param id        ID do produto no cardápio
     * @param nome      Nome do produto
     * @param descricao Descrição detalhada
     * @param preco     Preço de venda
     * @param extras    Parâmetros extras específicos de cada tipo
     * @param return Produto concreto criado
     */
    public abstract Produto criarProduto(int id, String nome, String descricao, double preco, String... extras);

    /** Retorna a categoria dos produtos desta factory (para exibição). */
    public abstract String getCategoria();
}
