package br.com.biblioteca.visao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import br.com.biblioteca.modelo.Usuario;
import br.com.biblioteca.dados.GerenciadorUsuarios;

public class TelaPrincipal extends JFrame {
    private Usuario usuarioLogado;
    private GerenciadorUsuarios gerenciador;
    
    public TelaPrincipal(Usuario usuario, GerenciadorUsuarios gerenciador) {
        this.usuarioLogado = usuario;
        this.gerenciador = gerenciador;
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        setTitle("Sistema de Biblioteca - " + usuarioLogado.getTipo());
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setPreferredSize(new Dimension(600, 60));
        
        JLabel lblBemVindo = new JLabel("Bem-vindo(a), " + usuarioLogado.getNome());
        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 16));
        lblBemVindo.setForeground(Color.WHITE);
        headerPanel.add(lblBemVindo);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Menu central
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(0, 1, 10, 10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        
        String[] permissoes = usuarioLogado.getPermissoes();
        
        for (String permissao : permissoes) {
            JButton btnOpcao = new JButton(permissao);
            btnOpcao.setFont(new Font("Arial", Font.PLAIN, 14));
            btnOpcao.setPreferredSize(new Dimension(400, 40));
            
            btnOpcao.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    executarAcao(permissao);
                }
            });
            
            menuPanel.add(btnOpcao);
        }
        
        // Botao especial para Admin cadastrar usuarios
        if (usuarioLogado.getTipo().equals("Administrador")) {
            JButton btnCadastro = new JButton("-> Cadastrar Novo Usuario");
            btnCadastro.setFont(new Font("Arial", Font.BOLD, 14));
            btnCadastro.setBackground(new Color(34, 139, 34));
            btnCadastro.setForeground(Color.WHITE);
            
            btnCadastro.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    new TelaCadastroUsuario(gerenciador).setVisible(true);
                }
            });
            
            menuPanel.add(btnCadastro);
        }
        
        panel.add(menuPanel, BorderLayout.CENTER);
        
        // Footer com botao sair
        JPanel footerPanel = new JPanel();
        JButton btnSair = new JButton("Sair");
        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new TelaLogin().setVisible(true);
            }
        });
        footerPanel.add(btnSair);
        
        panel.add(footerPanel, BorderLayout.SOUTH);
        
        add(panel);
    }
    
    private void executarAcao(String acao) {
        JOptionPane.showMessageDialog(this, 
            "Executando: " + acao + "\n\n" +
            "Usuario: " + usuarioLogado.getNome() + "\n" +
            "Tipo: " + usuarioLogado.getTipo(),
            "Acao do Sistema",
            JOptionPane.INFORMATION_MESSAGE);
    }
}