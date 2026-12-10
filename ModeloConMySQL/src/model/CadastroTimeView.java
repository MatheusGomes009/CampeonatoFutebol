package model;

import javax.swing.*;
import model.TimeDAO;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastroTimeView extends JFrame {
    private JTextField txtNome;
    private JTextField txtCidade;

    public CadastroTimeView() {
        setTitle("Cadastrar Novo Time");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel lblNome = new JLabel("Nome do Time:");
        lblNome.setBounds(40, 50, 100, 25);
        getContentPane().add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(140, 50, 180, 25);
        getContentPane().add(txtNome);

        JLabel lblCidade = new JLabel("Cidade:");
        lblCidade.setBounds(40, 100, 100, 25);
        getContentPane().add(lblCidade);

        txtCidade = new JTextField();
        txtCidade.setBounds(140, 100, 180, 25);
        getContentPane().add(txtCidade);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(140, 160, 100, 30);
        getContentPane().add(btnSalvar);

        // Ação do botão salvar utilizando o TimeDAO
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = txtNome.getText();
                String cidade = txtCidade.getText();

                if (!nome.isEmpty() && !cidade.isEmpty()) {
                    TimeDAO dao = new TimeDAO();
                    dao.inserir(nome, cidade); // Chama o método de inserir no banco
                    
                    JOptionPane.showMessageDialog(null, "Time cadastrado com sucesso!");
                    dispose(); // Fecha a janela de cadastro
                } else {
                    JOptionPane.showMessageDialog(null, "Preencha todos os campos!", "Aviso", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }
}