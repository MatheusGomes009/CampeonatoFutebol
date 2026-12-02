package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class TimeDAO {
    
    // CREATE - Inserir um novo time no banco
    public void inserir(String nome, String cidade) {
        Conexao objConexao = new Conexao();
        if (objConexao.conectar()) {
            Connection conexao = objConexao.getConexao();
            try {
                String sql = "INSERT INTO time (nome, cidade) VALUES (?, ?)";
                PreparedStatement stmt = conexao.prepareStatement(sql);
                stmt.setString(1, nome);
                stmt.setString(2, cidade);
                stmt.executeUpdate();
                
                System.out.println("Time cadastrado com sucesso!");
                stmt.close();
                conexao.close();
            } catch (Exception e) {
                System.out.println("Erro ao cadastrar time: " + e.getMessage());
            }
        }
    }

    // READ - Listar todos os times cadastrados
    public void listarTimes() {
        Conexao objConexao = new Conexao();
        if (objConexao.conectar()) {
            Connection conexao = objConexao.getConexao();
            try {
                String sql = "SELECT * FROM time";
                Statement stmt = conexao.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                
                System.out.println("--- Lista de Times ---");
                while (rs.next()) {
                    int id = rs.getInt("id_time");
                    String nome = rs.getString("nome");
                    String cidade = rs.getString("cidade");
                    
                    System.out.println("ID: " + id + " | Nome: " + nome + " | Cidade: " + cidade);
                }
                
                rs.close();
                stmt.close();
                conexao.close();
            } catch (Exception e) {
                System.out.println("Erro ao consultar: " + e.getMessage());
            }
        }
    }

    // UPDATE - Atualizar os dados de um time existente
    public void atualizar(int idTime, String novoNome, String novaCidade) {
        Conexao objConexao = new Conexao();
        if (objConexao.conectar()) {
            Connection conexao = objConexao.getConexao();
            try {
                String sql = "UPDATE time SET nome = ?, cidade = ? WHERE id_time = ?";
                PreparedStatement stmt = conexao.prepareStatement(sql);
                stmt.setString(1, novoNome);
                stmt.setString(2, novaCidade);
                stmt.setInt(3, idTime);
                stmt.executeUpdate();
                
                System.out.println("Time atualizado com sucesso!");
                stmt.close();
                conexao.close();
            } catch (Exception e) {
                System.out.println("Erro ao atualizar time: " + e.getMessage());
            }
        }
    }

    // DELETE - Excluir um time pelo ID
    public void excluir(int idTime) {
        Conexao objConexao = new Conexao();
        if (objConexao.conectar()) {
            Connection conexao = objConexao.getConexao();
            try {
                String sql = "DELETE FROM time WHERE id_time = ?";
                PreparedStatement stmt = conexao.prepareStatement(sql);
                stmt.setInt(1, idTime);
                stmt.executeUpdate();
                
                System.out.println("Time excluído com sucesso!");
                stmt.close();
                conexao.close();
            } catch (Exception e) {
                System.out.println("Erro ao excluir time: " + e.getMessage());
            }
        }
    }
}