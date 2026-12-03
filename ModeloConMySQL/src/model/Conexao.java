package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexao {

    final private String bancoM = "campeonato_futebol";
    final private String UrlM = "jdbc:mysql://localhost:3306/" + bancoM;
    final private String usuarioM = "root";
    final private String senhaM = "aluno2";

    private Connection conexaoM;

    public boolean conectar() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexaoM = DriverManager.getConnection(
                UrlM, usuarioM, senhaM
            );

            JOptionPane.showMessageDialog(null,
                "Conexão realizada com sucesso!");

            return true;

        } catch (ClassNotFoundException e) {

            JOptionPane.showMessageDialog(null,
                "Driver MySQL não encontrado: " + e.getMessage());

            return false;

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                "Erro na conexão: " + e.getMessage());

            return false;
        }
    }

    public Connection getConexao() {
        return conexaoM;
    }
}