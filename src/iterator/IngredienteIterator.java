package iterator;

import model.Ingrediente;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * PADRÃO ITERATOR — percorre todos os ingredientes de uma lista.
 *
 * Por que criar um Iterator em vez de usar for-each diretamente?
 *   1. Demonstra o padrão de forma explícita e didática.
 *   2. Quem usa o iterator não sabe (e não precisa saber) que
 *      internamente é um ArrayList — poderia ser qualquer coleção.
 *   3. Permite criar variações (ex: IngredienteEmAlertaIterator)
 *      sem mudar o código que os utiliza.
 *
 * Uso:
 *   Iterator<Ingrediente> it = new IngredienteIterator(lista);
 *   while (it.hasNext()) {
 *       System.out.println(it.next());
 *   }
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
