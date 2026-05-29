package factory;

import model.Produto;
import model.Sobremesa;

/**
 * FACTORY METHOD — Concrete Creator para sobremesas.
 *
 * Única classe responsável por instanciar Sobremesa.
 * Aplica as regras antes de criar:
 *   - extras[0] = tipo (padrão: "Milk-shake")
 *   - extras[1] = sabor (padrão: "Chocolate")
 *   - preço mínimo de R$ 6,00
 */
public class SobremesaFactory extends ProdutoFactory {

    private static final double PRECO_MINIMO = 6.0;

    @Override
    public Produto criarProduto(int id, String nome, String descricao,
                                double preco, String... extras) {

        if (preco < PRECO_MINIMO) {
            preco = PRECO_MINIMO;
        }

        String tipo  = (extras != null && extras.length > 0) ? extras[0] : "Milk-shake";
        String sabor = (extras != null && extras.length > 1) ? extras[1] : "Chocolate";

        return new Sobremesa(id, nome, descricao, preco, tipo, sabor);
    }

    @Override
    public String getCategoria() {
        return "SOBREMESA";
    }
}
