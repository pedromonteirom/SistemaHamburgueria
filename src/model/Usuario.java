package model;

/**
 * Representa um usuário do sistema (base para login e autenticação).
 */
public class Usuario {

    private static int proximoId = 1;

    private int    id;
    private String nome;
    private String login;
    private String senha;

    public Usuario(String nome, String login, String senha) {
        this.id    = proximoId++;
        this.nome  = nome;
        this.login = login;
        this.senha = senha;
    }

    /** Verifica se as credenciais batem com as deste usuário. */
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    /** Permite ao usuário alterar sua própria senha. */
    public boolean alterarSenha(String senhaAtual, String novaSenha) {
        if (this.senha.equals(senhaAtual)) {
            this.senha = novaSenha;
            return true;
        }
        return false;
    }

    // ── Getters e Setters ──────────────────────────────────────────

    public int getId(){
        return id;
    }
    public String getNome(){ return nome;
    }
    public void setNome(String nome){ 
        this.nome = nome; 
    }
    public String getLogin(){ 
        return login; 
    }
    public void setLogin(String login){ 
        this.login = login; 
    }
    public String getSenha(){
        return senha; 
    }
    public void setSenha(String senha){ 
        this.senha = senha; 
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nome='" + nome + "', login='" + login + "'}";
    }
}
