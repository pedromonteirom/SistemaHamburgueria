package model;

/**
 * Representa um item dentro de um pedido (produto + quantidade).
 * Demonstra composição: Pedido TEM uma lista de ItemPedido.
 */
public class ItemPedido {

    private Produto produto;
    private int     quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto    = produto;
        this.quantidade = quantidade;
    }

    /** Calcula o subtotal deste item (preço unitário × quantidade). */
    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    // ── Getters e Setters ──────────────────────────────────────────

    public Produto getProduto(){ 
        return produto; 
    }
    public void setProduto(Produto produto){ 
        this.produto = produto; 
    }
    public int getQuantidade(){
        return quantidade; 
    }
    public void setQuantidade(int qtd){ 
        this.quantidade = qtd; 
    }

    @Override
    public String toString() {
        return String.format("  %-30s x%d   R$ %.2f", 
                produto.getNome(), quantidade, getSubtotal());
    }
}
