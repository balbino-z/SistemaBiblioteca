package br.com.biblioteca.modelo;

public class Leitor extends Usuario {
    
    public Leitor(String nome, String login, String senha) {
        super(nome, login, senha, "Leitor");
    }
    
    @Override
    public String[] getPermissoes() {
        return new String[] {
            "Consultar Livros",
            "Fazer Reservas",
            "Ver Meus Empréstimos",
            "Renovar Empréstimos"
        };
    }
}