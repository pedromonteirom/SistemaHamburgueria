package model;

/**
 * Produto concreto: bebida (refrigerante, suco, água, etc.).
 *
 * Criada exclusivamente pela BebidaFactory (Factory Method).
 */
public class Bebida extends Produto {

    private String tipo;      // ex: "Refrigerante", "Suco", "Água"
    private double volumeMl;

    public Bebida(int id, String nome, String descricao,
                  double preco, String tipo, double volumeMl) {
        super(id, nome, descricao, preco);
        this.tipo     = tipo;
        this.volumeMl = volumeMl;
    }

    @Override
    public String getCategoria() {
        return "BEBIDA";
    }

    // ── Getters e Setters ──────────────────────────────────────────

    public String getTipo()             { return tipo; }
    public void setTipo(String tipo)    { this.tipo = tipo; }

    public double getVolumeMl()              { return volumeMl; }
    public void setVolumeMl(double volumeMl) { this.volumeMl = volumeMl; }

    @Override
    public String toString() {
        return String.format("[BEBIDA]     ID:%-3d | %-25s tipo='%s' %gml  R$ %.2f",
                getId(), getNome(), tipo, volumeMl, getPreco());
    }
}
