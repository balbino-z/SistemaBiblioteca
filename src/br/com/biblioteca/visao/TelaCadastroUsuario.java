package br.com.biblioteca.visao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import br.com.biblioteca.dados.GerenciadorUsuarios;
import br.com.biblioteca.modelo.*;

public class TelaCadastroUsuario extends JFrame {
    private JTextField txtNome;
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JPasswordField txtConfirmaSenha;
    private JComboBox<String> cmbTipo;
    private JButton btnCadastrar;
    private JButton btnCancelar;
    private JButton btnListar;
    private GerenciadorUsuarios gerenciador;
    
    public TelaCadastroUsuario(GerenciadorUsuarios gerenciador) {
        this.gerenciador = gerenciador;
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        setTitle("Cadastro de Usuario");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 240, 240));
        
        // Titulo
        JLabel lblTitulo = new JLabel("CADASTRO DE USUARIO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setBounds(120, 20, 250, 30);
        panel.add(lblTitulo);
        
        // Nome
        JLabel lblNome = new JLabel("Nome Completo:");
        lblNome.setBounds(50, 70, 120, 25);
        panel.add(lblNome);
        
        txtNome = new JTextField();
        txtNome.setBounds(170, 70, 220, 25);
        panel.add(txtNome);
        
        // Login
        JLabel lblLogin = new JLabel("Login:");
        lblLogin.setBounds(50, 110, 120, 25);
        panel.add(lblLogin);
        
        txtLogin = new JTextField();
        txtLogin.setBounds(170, 110, 220, 25);
        panel.add(txtLogin);
        
        // Senha
        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(50, 150, 120, 25);
        panel.add(lblSenha);
        
        txtSenha = new JPasswordField();
        txtSenha.setBounds(170, 150, 220, 25);
        panel.add(txtSenha);
        
        // Confirmar Senha
        JLabel lblConfirmaSenha = new JLabel("Confirmar Senha:");
        lblConfirmaSenha.setBounds(50, 190, 120, 25);
        panel.add(lblConfirmaSenha);
        
        txtConfirmaSenha = new JPasswordField();
        txtConfirmaSenha.setBounds(170, 190, 220, 25);
        panel.add(txtConfirmaSenha);
        
        // Tipo de Usuario
        JLabel lblTipo = new JLabel("Tipo de Usuario:");
        lblTipo.setBounds(50, 230, 120, 25);
        panel.add(lblTipo);
        
        String[] tipos = {"Administrador", "Bibliotecario", "Leitor"};
        cmbTipo = new JComboBox<>(tipos);
        cmbTipo.setBounds(170, 230, 220, 25);
        panel.add(cmbTipo);
        
        // Botoes
        btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(80, 280, 120, 35);
        btnCadastrar.setBackground(new Color(34, 139, 34));
        btnCadastrar.setForeground(Color.WHITE);
        panel.add(btnCadastrar);
        
        btnListar = new JButton("Listar Usuarios");
        btnListar.setBounds(220, 280, 130, 35);
        btnListar.setBackground(new Color(70, 130, 180));
        btnListar.setForeground(Color.WHITE);
        panel.add(btnListar);
        
        btnCancelar = new JButton("Fechar");
        btnCancelar.setBounds(170, 325, 100, 30);
        panel.add(btnCancelar);
        
        // Eventos
        btnCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cadastrarUsuario();
            }
        });
        
        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listarUsuarios();
            }
        });
        
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        add(panel);
    }
    
    private void cadastrarUsuario() {
        String nome = txtNome.getText().trim();
        String login = txtLogin.getText().trim();
        String senha = new String(txtSenha.getPassword());
        String confirmaSenha = new String(txtConfirmaSenha.getPassword());
        String tipo = (String) cmbTipo.getSelectedItem();
        
        // Validacoes
        if (nome.isEmpty() || login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Preencha todos os campos!", 
                "Atencao", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!senha.equals(confirmaSenha)) {
            JOptionPane.showMessageDialog(this, 
                "As senhas nao coincidem!", 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Criar usuario baseado no tipo
        Usuario novoUsuario = null;
        switch (tipo) {
            case "Administrador":
                novoUsuario = new Administrador(nome, login, senha);
                break;
            case "Bibliotecario":
                novoUsuario = new Bibliotecario(nome, login, senha);
                break;
            case "Leitor":
                novoUsuario = new Leitor(nome, login, senha);
                break;
        }
        
        // Tentar cadastrar
        if (gerenciador.cadastrarUsuario(novoUsuario)) {
            JOptionPane.showMessageDialog(this, 
                "Usuario cadastrado com sucesso!", 
                "Sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Login ja existe! Escolha outro.", 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void listarUsuarios() {
        StringBuilder lista = new StringBuilder("USUARIOS CADASTRADOS:\n\n");
        
        for (Usuario u : gerenciador.listarUsuarios()) {
            lista.append(u.toString()).append("\n");
        }
        
        JTextArea textArea = new JTextArea(lista.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        
        JOptionPane.showMessageDialog(this, 
            scrollPane, 
            "Lista de Usuarios", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtLogin.setText("");
        txtSenha.setText("");
        txtConfirmaSenha.setText("");
        cmbTipo.setSelectedIndex(0);
        txtNome.requestFocus();
    }
}