package factory;

import model.Hamburguer;
import model.Produto;

/**
 * FACTORY METHOD — Concrete Creator para hambúrgueres.
 *
 * Única classe responsável por instanciar Hamburguer.
 * Aplica as regras de negócio antes de criar o objeto:
 *   - se nenhum tipo de pão for informado, usa "Brioche" como padrão
 *   - se nenhum tipo de carne for informado, usa "Blend" como padrão
 *   - preço mínimo de R$ 10,00
 *
 * Uso:
 *   ProdutoFactory factory = new HamburguerFactory();
 *   Produto p = factory.criarProduto(1, "X-Burguer", "Classico", 22.50, "Brioche", "Blend");
 */
public class HamburguerFactory extends ProdutoFactory {

    private static final double PRECO_MINIMO = 10.0;

    @Override
    public Produto criarProduto(int id, String nome, String descricao,
                                double preco, String... extras) {

        // Aplica o preço mínimo
        if (preco < PRECO_MINIMO) {
            preco = PRECO_MINIMO;
        }

        // Lê os parâmetros extras (tipoPao e tipoCarne)
        String tipoPao   = (extras != null && extras.length > 0) ? extras[0] : "Brioche";
        String tipoCarne = (extras != null && extras.length > 1) ? extras[1] : "Blend";

        return new Hamburguer(id, nome, descricao, preco, tipoPao, tipoCarne);
    }

    @Override
    public String getCategoria() {
        return "HAMBURGUER";
    }
}
