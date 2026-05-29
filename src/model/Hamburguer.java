package model;

/**
 * Produto concreto: hambúrguer artesanal.
 *
 * Demonstra herança (extends Produto) e uso de super() no construtor.
 * Criado exclusivamente pela HamburguerFactory (Factory Method).
 */
public class Hamburguer extends Produto {

    private String tipoPao;
    private String tipoCarne;

    public Hamburguer(int id, String nome, String descricao,
                      double preco, String tipoPao, String tipoCarne) {
        super(id, nome, descricao, preco); // chama o construtor de Produto
        this.tipoPao   = tipoPao;
        this.tipoCarne = tipoCarne;
    }

    @Override
    public String getCategoria() {
        return "HAMBURGUER";
    }

    // ── Getters e Setters ──────────────────────────────────────────

    public String getTipoPao()                { return tipoPao; }
    public void setTipoPao(String tipoPao)    { this.tipoPao = tipoPao; }

    public String getTipoCarne()              { return tipoCarne; }
    public void setTipoCarne(String tipoCarne){ this.tipoCarne = tipoCarne; }

    @Override
    public String toString() {
        return String.format("[HAMBURGUER] ID:%-3d | %-25s pao='%s' carne='%s'  R$ %.2f",
                getId(), getNome(), tipoPao, tipoCarne, getPreco());
    }
}
