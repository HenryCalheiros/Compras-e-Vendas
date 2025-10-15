/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Endereco;

import Categoria.Categoria;
import Cliente.Cliente;
import DAO.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Henry
 */
public class EnderecoDAO {
        
    
    private Conexao conexao;
    private Connection conn;
    
    public EnderecoDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
        public void inserirEndereco(Endereco endereco){
        String sql = "INSERT INTO Endereco(end_estado"
                + ", end_cidade, end_rua, end_numero) VALUES(?,?,?,?);";
        
        try{
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, endereco.getEstado());
            stmt.setString(2, endereco.getCidade());
            stmt.setString(3, endereco.getRua());
            stmt.setString(4, endereco.getNumero());
            stmt.execute();
            
            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "Endereco adicionado com sucesso!");
        }
        catch(SQLException ex){
            System.out.println("Erro ao inserir Endereco:" + ex.getMessage());
            
        }
    }   
    
    public Endereco CarregarEndereco(int procura) {
        String sql = "SELECT * FROM Endereco WHERE = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, procura);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Endereco endereco = new Endereco();
                endereco.setCodigo(rs.getInt("end_codigo"));
                endereco.setEstado(rs.getString("end_estado"));
                endereco.setCidade(rs.getString("end_cidade"));
                endereco.setRua(rs.getString("end_rua"));
                endereco.setNumero(rs.getString("end_numero"));
                return endereco;
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao selecionar categoria: " + ex.getMessage());
        }

        return null; // caso não encontre ou ocorra erro
    }
    public int ProcurarId(String Estado, String Cidade, String Rua, String Numero) {
        String sql = "SELECT end_codigo FROM Endereco WHERE end_numero = ? AND end_rua = ? AND end_cidade = ? AND end_estado = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, Estado);
            stmt.setString(2, Cidade);
            stmt.setString(3, Rua);
            stmt.setString(4, Numero);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("end_codigo");
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao selecionar Endereco: " + ex.getMessage());
            return 0;
        }
        return 0;
    }

}
