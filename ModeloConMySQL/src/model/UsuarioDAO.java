package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    // Garante que a tabela exista e insere um usuário padrão se estiver vazia
    public void prepararTabelaPadrao() {
        Conexao objConexao = new Conexao();
        if (objConexao.conectar()) {
            String sqlCreate = "CREATE TABLE IF NOT EXISTS usuario ("
                           + "id_usuario INT AUTO_INCREMENT PRIMARY KEY, "
                           + "usuario VARCHAR(50) NOT NULL UNIQUE, "
                           + "senha VARCHAR(100) NOT NULL"
                           + ")";

            String sqlInsertPadrao = "INSERT IGNORE INTO usuario (usuario, senha) VALUES ('root', 'aluno2')";

            try (Connection conexao = objConexao.getConexao();
                 Statement stmt = conexao.createStatement()) {

                stmt.executeUpdate(sqlCreate);
                stmt.executeUpdate(sqlInsertPadrao);
                System.out.println("Tabela usuario pronta para uso!");

            } catch (Exception e) {
                System.out.println("Erro ao preparar tabela usuario: " + e.getMessage());
            }
        }
    }

    // Cadastrar novo usuário
    public boolean cadastrar(String usuario, String senha) {
        Conexao objConexao = new Conexao();
        if (objConexao.conectar()) {
            String sql = "INSERT INTO usuario (usuario, senha) VALUES (?, ?)";

            try (Connection conexao = objConexao.getConexao();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, usuario.trim());
                stmt.setString(2, senha);
                stmt.executeUpdate();
                return true;

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Erro ao cadastrar usuário: " + e.getMessage());
            }
        }
        return false;
    }

    // Autenticar usuário e senha no banco
    public boolean autenticar(String usuario, String senha) {
        Conexao objConexao = new Conexao();
        if (objConexao.conectar()) {
            String sql = "SELECT id_usuario FROM usuario WHERE usuario = ? AND senha = ?";

            try (Connection conexao = objConexao.getConexao();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, usuario.trim());
                stmt.setString(2, senha);

                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next();
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Erro ao consultar usuário: " + e.getMessage());
            }
        }
        return false;
    }
}
