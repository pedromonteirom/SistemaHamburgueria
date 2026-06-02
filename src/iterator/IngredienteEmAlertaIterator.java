package iterator;

import model.Ingrediente;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * PADRÃO ITERATOR — percorre apenas os ingredientes em alerta de estoque.
 *
 */
public class IngredienteEmAlertaIterator implements Iterator<Ingrediente> {

    private final List<Ingrediente> ingredientes;
    private int posicao;
    private Ingrediente proximo; // guarda o próximo em alerta

    public IngredienteEmAlertaIterator(List<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
        this.posicao      = 0;
        avancarParaProximo();
    }

    /** Avança internamente até encontrar o próximo ingrediente em alerta. */
    private void avancarParaProximo() {
        proximo = null;
        while (posicao < ingredientes.size()) {
            Ingrediente ing = ingredientes.get(posicao++);
            if (ing.emAlerta()) {
                proximo = ing;
                break;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return proximo != null;
    }

    @Override
    public Ingrediente next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Nao ha mais ingredientes em alerta.");
        }
        Ingrediente resultado = proximo;
        avancarParaProximo(); // já prepara o próximo
        return resultado;
    }
}
