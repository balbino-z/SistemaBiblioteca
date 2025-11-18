package br.com.biblioteca.dados;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import br.com.biblioteca.modelo.*;

public class GerenciadorUsuarios {
    private static final String ARQUIVO = "usuarios.txt";
    private List<Usuario> usuarios;
    
    public GerenciadorUsuarios() {
        usuarios = new ArrayList<>();
        carregarUsuarios();
        
        // Criar usuario admin padrao se nao existir
        if (usuarios.isEmpty()) {
            usuarios.add(new Administrador("Admin", "admin", "admin"));
            salvarUsuarios();
        }
    }
    
    public boolean cadastrarUsuario(Usuario usuario) {
        // Verifica se login ja existe
        for (Usuario u : usuarios) {
            if (u.getLogin().equals(usuario.getLogin())) {
                return false; // Login ja existe
            }
        }
        usuarios.add(usuario);
        salvarUsuarios();
        return true;
    }
    
    public Usuario autenticar(String login, String senha) {
        for (Usuario u : usuarios) {
            if (u.getLogin().equals(login) && u.validarSenha(senha)) {
                return u;
            }
        }
        return null;
    }
    
    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }
    
    private void salvarUsuarios() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Usuario u : usuarios) {
                writer.write(u.getTipo() + ";" + u.getNome() + ";" + 
                           u.getLogin() + ";" + u.getSenha());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void carregarUsuarios() {
        File file = new File(ARQUIVO);
        if (!file.exists()) {
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");
                if (dados.length == 4) {
                    String tipo = dados[0];
                    String nome = dados[1];
                    String login = dados[2];
                    String senha = dados[3];
                    
                    Usuario usuario = null;
                    switch (tipo) {
                        case "Administrador":
                            usuario = new Administrador(nome, login, senha);
                            break;
                        case "Bibliotecario":
                            usuario = new Bibliotecario(nome, login, senha);
                            break;
                        case "Leitor":
                            usuario = new Leitor(nome, login, senha);
                            break;
                    }
                    
                    if (usuario != null) {
                        usuarios.add(usuario);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}