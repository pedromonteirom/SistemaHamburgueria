package model;

/**
 * Representa um ingrediente do estoque da hamburgueria.
 *
 * Demonstra: encapsulamento, métodos de negócio simples (emAlerta, consumir, repor).
 * Usado pelo Iterator para percorrer o estoque.
 */
public class Ingrediente {

    private int    id;
    private String nome;
    private double quantidadeAtual;
    private double quantidadeMinima;
    private String unidadeMedida;

    public Ingrediente(int id, String nome, double quantidadeAtual,
                       double quantidadeMinima, String unidadeMedida) {
        this.id               = id;
        this.nome             = nome;
        this.quantidadeAtual  = quantidadeAtual;
        this.quantidadeMinima = quantidadeMinima;
        this.unidadeMedida    = unidadeMedida;
    }

    /** Retorna true se o estoque atingiu ou caiu abaixo do mínimo. */
    public boolean emAlerta() {
        return quantidadeAtual <= quantidadeMinima;
    }

    /** Reduz a quantidade em estoque. */
    public void consumir(double qtd) {
        this.quantidadeAtual = Math.max(0, this.quantidadeAtual - qtd);
    }

    /** Aumenta a quantidade em estoque (reposição de fornecedor). */
    public void repor(double qtd) {
        this.quantidadeAtual += qtd;
    }

    // ── Getters e Setters ──────────────────────────────────────────

    public int getId()                             { return id; }
    public void setId(int id)                      { this.id = id; }

    public String getNome()                        { return nome; }
    public void setNome(String nome)               { this.nome = nome; }

    public double getQuantidadeAtual()                      { return quantidadeAtual; }
    public void setQuantidadeAtual(double quantidadeAtual)  { this.quantidadeAtual = quantidadeAtual; }

    public double getQuantidadeMinima()                      { return quantidadeMinima; }
    public void setQuantidadeMinima(double quantidadeMinima) { this.quantidadeMinima = quantidadeMinima; }

    public String getUnidadeMedida()                    { return unidadeMedida; }
    public void setUnidadeMedida(String unidadeMedida)  { this.unidadeMedida = unidadeMedida; }

    @Override
    public String toString() {
        return String.format("Ingrediente{id=%d, nome='%s', qtd=%.1f %s, min=%.1f%s}",
                id, nome, quantidadeAtual, unidadeMedida,
                quantidadeMinima, emAlerta() ? " [ALERTA]" : "");
    }
}
