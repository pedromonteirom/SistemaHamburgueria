package factory;

import model.Bebida;
import model.Produto;

/**
 * FACTORY METHOD — Concrete Creator para bebidas.
 *
 */
public class BebidaFactory extends ProdutoFactory {

    private static final double PRECO_MINIMO = 4.0;

    @Override
    public Produto criarProduto(int id, String nome, String descricao,double preco, String... extras) {

        if (preco < PRECO_MINIMO) { 
            preco = PRECO_MINIMO;
        }

        String tipo     = (extras != null && extras.length > 0) ? extras[0] : "Refrigerante";
        double volumeMl = 350;
        if (extras != null && extras.length > 1) {
            try { 
                volumeMl = Double.parseDouble(extras[1]);
            }
            catch (NumberFormatException ignored) { 
            }
        }

        return new Bebida(id, nome, descricao, preco, tipo, volumeMl);
    }

    @Override
    public String getCategoria() {
        return "BEBIDA";
    }
}
