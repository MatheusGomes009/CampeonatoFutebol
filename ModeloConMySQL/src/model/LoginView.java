
package model;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public LoginView() {
        setTitle("Login - Campeonato de Futebol");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setBounds(50, 60, 80, 25);
        getContentPane().add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(130, 60, 180, 25);
        getContentPane().add(txtUsuario);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(50, 110, 80, 25);
        getContentPane().add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(130, 110, 180, 25);
        getContentPane().add(txtSenha);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(150, 170, 100, 30);
        getContentPane().add(btnEntrar);

        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuarioDigitado = getUsuario().trim();
                String senhaDigitada = getSenha();

                if (usuarioDigitado.isEmpty() || senhaDigitada.isEmpty()) {
                    JOptionPane.showMessageDialog(LoginView.this,
                        "Preencha o usuário e a senha!");
                    return;
                }

                UsuarioDAO usuarioDAO = new UsuarioDAO();
                if (usuarioDAO.autenticar(usuarioDigitado, senhaDigitada)) {
                    JOptionPane.showMessageDialog(LoginView.this,
                        "Login realizado com sucesso!");
                    HomeView home = new HomeView();
                    home.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(LoginView.this,
                        "Usuário ou senha inválidos!");
                }
            }
        });

    }

    public String getUsuario() {
        return txtUsuario.getText();
    }

    public String getSenha() {
        return new String(txtSenha.getPassword());
    }

 // --- MÉTODO MAIN PARA EXECUTAR A TELA DIRETAMENTE ---
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                UsuarioDAO usuarioDAO = new UsuarioDAO();
                usuarioDAO.prepararTabelaPadrao();

                new LoginView().setVisible(true);
            }
        });
    }

}

package model;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public LoginView() {
        setTitle("Login - Campeonato de Futebol");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setBounds(50, 60, 80, 25);
        getContentPane().add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(130, 60, 180, 25);
        getContentPane().add(txtUsuario);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(50, 110, 80, 25);
        getContentPane().add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(130, 110, 180, 25);
        getContentPane().add(txtSenha);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(150, 170, 100, 30);
        getContentPane().add(btnEntrar);

        // Ação do botão de login
     // Ação do botão de login
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuarioDigitado = getUsuario();
                String senhaDigitada = getSenha();
                
                System.out.println("Tentativa de login com o usuário: " + usuarioDigitado);
                
                // --- ADICIONE ESTE BLOCO PARA ABRIR A HOME E FECHAR O LOGIN ---
                // Aqui você pode colocar uma validação simples ou abrir direto:
                HomeView home = new HomeView(); // Cria a tela principal
                home.setVisible(true);          // Torna a tela principal visível
                
                dispose(); // Fecha a tela de login atual
            }
        });
    }

    // --- MÉTODOS GET PARA RECUPERAR OS DADOS DIGITADOS ---
    
    public String getUsuario() {
        return txtUsuario.getText();
    }

    public String getSenha() {
        return new String(txtSenha.getPassword());
    }

    // --- MÉTODO MAIN PARA EXECUTAR A TELA DIRETAMENTE ---
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginView().setVisible(true);
            }
        });
    }
}

