package model;

/**
 * Produto concreto: sobremesa (milk-shake, sorvete, torta, etc.).
 *
 * Criada exclusivamente pela SobremesaFactory (Factory Method).
 */
public class Sobremesa extends Produto {

    private String tipo;   // ex: "Milk-shake", "Sorvete", "Torta"
    private String sabor;

    public Sobremesa(int id, String nome, String descricao,
                     double preco, String tipo, String sabor) {
        super(id, nome, descricao, preco);
        this.tipo  = tipo;
        this.sabor = sabor;
    }

    @Override
    public String getCategoria() {
        return "SOBREMESA";
    }

    // ── Getters e Setters ──────────────────────────────────────────

    public String getTipo()             { return tipo; }
    public void setTipo(String tipo)    { this.tipo = tipo; }

    public String getSabor()            { return sabor; }
    public void setSabor(String sabor)  { this.sabor = sabor; }

    @Override
    public String toString() {
        return String.format("[SOBREMESA]  ID:%-3d | %-25s tipo='%s' sabor='%s'  R$ %.2f",
                getId(), getNome(), tipo, sabor, getPreco());
    }
}
