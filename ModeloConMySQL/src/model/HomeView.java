package model;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomeView extends JFrame {
    
    public HomeView() {
        setTitle("Painel Principal - Campeonato de Futebol");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Criar a barra de menus principal
        JMenuBar menuBar = new JMenuBar();

        // --- MENU CADASTROS ---
        JMenu menuCadastros = new JMenu("Cadastros");
        
        // Submenu dentro de Cadastros para "Time"
        JMenu submenuTime = new JMenu("Time");
        JMenuItem itemCadastrarTime = new JMenuItem("Cadastrar Novo");
        JMenuItem itemListarTime = new JMenuItem("Listar Times");
        
        // Adicionando ações aos itens de menu de exemplo
        itemCadastrarTime.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CadastroTimeView cadastro = new CadastroTimeView();
                cadastro.setVisible(true);
            }
        });

        itemListarTime.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Instancia o TimeDAO e chama o método de listagem
                TimeDAO timeDAO = new TimeDAO();
                timeDAO.listarTimes(); 
                
                // Avisa que foi executado e onde ver o resultado
                JOptionPane.showMessageDialog(null, "Listagem executada! Verifique o console do Eclipse.");
            }
        });

        // Montando a estrutura do submenu
        submenuTime.add(itemCadastrarTime);
        submenuTime.add(itemListarTime);
        
        // Adicionando o submenu ao menu principal de Cadastros
        menuCadastros.add(submenuTime);

        // --- MENU RELATÓRIOS ---
        JMenu menuRelatorios = new JMenu("Relatórios");
        JMenuItem itemRelatorioGeral = new JMenuItem("Relatório Geral");
        menuRelatorios.add(itemRelatorioGeral);

        // --- MENU SISTEMA / SAIR ---
        JMenu menuSistema = new JMenu("Sistema");
        JMenuItem itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menuSistema.add(itemSair);

        // 2. Adicionar os menus na barra de menus
        menuBar.add(menuCadastros);
        menuBar.add(menuRelatorios);
        menuBar.add(menuSistema);

        // 3. Definir a barra de menus na janela
        setJMenuBar(menuBar);

        // Rótulo central de boas-vindas
        JLabel lblBemVindo = new JLabel("Bem-vindo ao Sistema do Campeonato de Futebol!", SwingConstants.CENTER);
        getContentPane().add(lblBemVindo);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new HomeView().setVisible(true);
            }
        });
    }
}