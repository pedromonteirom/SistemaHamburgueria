package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata base para todos os produtos do cardápio.
 *
 * Demonstra:
 *   - encapsulamento (campos private)
 *   - método abstrato getCategoria() que cada subclasse implementa
 *   - dois contadores static (requisito Q2-11 do trabalho)
 *
 * ── Por que dois contadores? ──────────────────────────────────────
 *
 * ESTRATÉGIA A — private static + get/set:
 *   Vantagem: encapsulamento total. Nenhum código fora da classe
 *   altera o valor diretamente. Segue o princípio de menor privilégio.
 *   Desvantagem: exige métodos extras (mais linhas de código).
 *
 * ESTRATÉGIA B — protected static:
 *   Vantagem: subclasses e classes do mesmo pacote acessam diretamente,
 *   menos código boilerplate.
 *   Desvantagem: uma subclasse pode alterar o valor por acidente,
 *   quebrando a integridade do contador.
 */
public abstract class Produto {

    // ── Estratégia A: private static + get/set ────────────────────
    private static int totalProdutosA = 0;

    public static int getTotalProdutosA()           { return totalProdutosA; }
    protected static void setTotalProdutosA(int v)  { totalProdutosA = v;   }

    // ── Estratégia B: protected static ───────────────────────────
    // Acesso direto por subclasses (sem getter); Main acessa via getTotalProdutosB()
    protected static int totalProdutosB = 0;

    /** Getter para exibir o contador B no Main (acesso controlado). */
    public static int getTotalProdutosB() { return totalProdutosB; }

    // ── Atributos de instância ────────────────────────────────────

    private int    id;
    private String nome;
    private String descricao;
    private double preco;
    private List<Ingrediente> ingredientes;

    public Produto(int id, String nome, String descricao, double preco) {
        this.id          = id;
        this.nome        = nome;
        this.descricao   = descricao;
        this.preco       = preco;
        this.ingredientes = new ArrayList<>();

        // Incrementa os dois contadores a cada novo produto criado
        totalProdutosA++;
        totalProdutosB++;
    }

    /** Adiciona um ingrediente à lista deste produto. */
    public void adicionarIngrediente(Ingrediente ingrediente) {
        ingredientes.add(ingrediente);
    }

    /**
     * Método abstrato: cada subclasse informa sua categoria.
     * Exemplo: Hamburguer retorna "Hamburguer", Bebida retorna "Bebida".
     */
    public abstract String getCategoria();

    // ── Getters e Setters ─────────────────────────────────────────

    public int getId()                      { return id; }
    public void setId(int id)               { this.id = id; }

    public String getNome()                        { return nome; }
    public void setNome(String nome)               { this.nome = nome; }

    public String getDescricao()                   { return descricao; }
    public void setDescricao(String descricao)     { this.descricao = descricao; }

    public double getPreco()                { return preco; }
    public void setPreco(double preco)      { this.preco = preco; }

    public List<Ingrediente> getIngredientes()                  { return ingredientes; }
    public void setIngredientes(List<Ingrediente> ingredientes) { this.ingredientes = ingredientes; }

    @Override
    public String toString() {
        return String.format("[%s] ID:%-3d | %-28s R$ %.2f",
                getCategoria(), id, nome, preco);
    }
}
