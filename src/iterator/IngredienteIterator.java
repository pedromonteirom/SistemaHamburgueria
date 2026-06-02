package iterator;

import model.Ingrediente;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * PADRÃO ITERATOR — percorre todos os ingredientes de uma lista.
 */
public class IngredienteIterator implements Iterator<Ingrediente> {

    private final List<Ingrediente> ingredientes;
    private int posicao;

    public IngredienteIterator(List<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
        this.posicao      = 0;
    }

    /** Retorna true se ainda há ingredientes a percorrer. */
    @Override
    public boolean hasNext() {
        return posicao < ingredientes.size();
    }

    /** Retorna o próximo ingrediente e avança a posição interna. */
    @Override
    public Ingrediente next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Nao ha mais ingredientes.");
        }
        return ingredientes.get(posicao++);
    }
}
