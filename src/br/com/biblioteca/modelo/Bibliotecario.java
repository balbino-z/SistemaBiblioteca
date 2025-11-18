package br.com.biblioteca.modelo;

public class Bibliotecario extends Usuario {
    
    public Bibliotecario(String nome, String login, String senha) {
        super(nome, login, senha, "Bibliotecario");
    }
    
    @Override
    public String[] getPermissoes() {
        return new String[] {
            "Registrar Emprestimos",
            "Registrar Devolucoes",
            "Consultar Livros",
            "Gerenciar Reservas"
        };
    }
}