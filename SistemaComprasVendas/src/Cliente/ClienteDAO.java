/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Cliente;

import DAO.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author 2830482411035
 */
public class ClienteDAO {
    private Conexao conexao;
    private Connection conn;
    
    public ClienteDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void inserirCliente(Cliente cliente){
        String sql = "INSERT INTO Cliente(cli_cpf, cli_nome"
                + ", cli_email, cli_telefone, end_codigo) VALUES(?,?,?,?,?);";
        
        try{
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, cliente.getCpf());
            stmt.setString(2, cliente.getNome());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefone());
            stmt.setInt(5, cliente.getEndCodigo());
            stmt.execute();
            
            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "cliente adicionado com sucesso!");
        }
        catch(SQLException ex){
            System.out.println("Erro ao inserir Cliente:" + ex.getMessage());
            
        }
    }       
    public int ProcurarId(String cpf) {
        String sql = "SELECT cli_codigo FROM Cliente WHERE cli_cpf = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("cli_codigo");
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao Procurar Codigo: " + ex.getMessage());
            return 0;
        }
        return 0;
    }
   
    
}


