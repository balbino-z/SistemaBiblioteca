package br.com.biblioteca.modelo;

public class Administrador extends Usuario {
    
    public Administrador(String nome, String login, String senha) {
        super(nome, login, senha, "Administrador");
    }
    
    @Override
    public String[] getPermissoes() {
        return new String[] {
            "Cadastrar Usuários",
            "Gerenciar Livros",
            "Relatórios Gerais",
            "Configurações do Sistema"
        };
    }
}