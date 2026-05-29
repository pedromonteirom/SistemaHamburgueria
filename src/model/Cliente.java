package model;

/**
 * Representa um cliente da hamburgueria.
 *
 * Cliente NÃO acessa o sistema, portanto
 * não possui login e senha.
 */
public class Cliente {

    private int id;
    private String nome;
    private String telefone;
    private String endereco;
    private int idUltimoPedido;

    public Cliente(String nome, String telefone, String endereco) {

        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.idUltimoPedido = -1; // nenhum pedido ainda
    }

    // ===== Getters e Setters =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getIdUltimoPedido() {
        return idUltimoPedido;
    }

    public void setIdUltimoPedido(int idUltimoPedido) {
        this.idUltimoPedido = idUltimoPedido;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id
                + ", nome='" + nome + '\''
                + ", telefone='" + telefone + '\''
                + ", endereco='" + endereco + '\''
                + ", ultimoPedido="
                + (idUltimoPedido == -1 ? "nenhum" : idUltimoPedido)
                + '}';
    }
}