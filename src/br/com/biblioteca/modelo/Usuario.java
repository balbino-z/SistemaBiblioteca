package br.com.biblioteca.modelo;

public abstract class Usuario {
    protected String nome;
    protected String login;
    protected String senha;
    protected String tipo;
    
    public Usuario(String nome, String login, String senha, String tipo) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
    }
    
    // Método abstrato - cada tipo de usuário terá suas permissões
    public abstract String[] getPermissoes();
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public String getLogin() {
        return login;
    }
    
    public String getSenha() {
        return senha;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public boolean validarSenha(String senha) {
        return this.senha.equals(senha);
    }
    
    @Override
    public String toString() {
        return "Tipo: " + tipo + " | Nome: " + nome + " | Login: " + login;
    }
}