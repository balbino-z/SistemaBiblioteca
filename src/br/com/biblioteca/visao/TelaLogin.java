package br.com.biblioteca.visao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import br.com.biblioteca.dados.GerenciadorUsuarios;
import br.com.biblioteca.modelo.Usuario;

public class TelaLogin extends JFrame {
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JButton btnEntrar;
    private JButton btnSair;
    private GerenciadorUsuarios gerenciador;
    
    public TelaLogin() {
        gerenciador = new GerenciadorUsuarios();
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        setTitle("Sistema de Biblioteca - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 240, 240));
        
        // Titulo
        JLabel lblTitulo = new JLabel("SISTEMA DE BIBLIOTECA");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setBounds(80, 20, 250, 30);
        panel.add(lblTitulo);
        
        // Login
        JLabel lblLogin = new JLabel("Login:");
        lblLogin.setBounds(50, 70, 80, 25);
        panel.add(lblLogin);
        
        txtLogin = new JTextField();
        txtLogin.setBounds(130, 70, 200, 25);
        panel.add(txtLogin);
        
        // Senha
        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(50, 110, 80, 25);
        panel.add(lblSenha);
        
        txtSenha = new JPasswordField();
        txtSenha.setBounds(130, 110, 200, 25);
        panel.add(txtSenha);
        
        // Botoes
        btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(130, 160, 90, 30);
        btnEntrar.setBackground(new Color(70, 130, 180));
        btnEntrar.setForeground(Color.WHITE);
        panel.add(btnEntrar);
        
        btnSair = new JButton("Sair");
        btnSair.setBounds(240, 160, 90, 30);
        panel.add(btnSair);
        
        // Eventos
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fazerLogin();
            }
        });
        
        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        // Enter no campo senha faz login
        txtSenha.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    fazerLogin();
                }
            }
        });
        
        add(panel);
    }
    
    private void fazerLogin() {
        String login = txtLogin.getText().trim();
        String senha = new String(txtSenha.getPassword());
        
        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Preencha login e senha!", 
                "Atencao", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Usuario usuario = gerenciador.autenticar(login, senha);
        
        if (usuario != null) {
            this.dispose();
            new TelaPrincipal(usuario, gerenciador).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, 
                "Login ou senha incorretos!", 
                "Erro", 
                JOptionPane.ERROR_MESSAGE);
            txtSenha.setText("");
            txtLogin.requestFocus();
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TelaLogin().setVisible(true);
            }
        });
    }
}