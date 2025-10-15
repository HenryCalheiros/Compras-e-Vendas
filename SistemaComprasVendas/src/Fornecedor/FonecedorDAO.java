/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Fornecedor;

import DAO.Conexao;
import Fornecedor.Fornecedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author 2830482411035
 */
public class FonecedorDAO {
    private Conexao conexao;
    private Connection conn;
    
    public FonecedorDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void inserirFornecedor(Fornecedor fornecedor){
        String sql = "INSERT INTO Fornecedor(for_cnpj, for_nome"
                + ", for_nomefantasia, for_email, for_telefone, end_codigo) VALUES(?,?,?,?,?,?);";
        
        try{
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, fornecedor.getCnpj());
            stmt.setString(2, fornecedor.getNome());
            stmt.setString(3, fornecedor.getNomeFantasia());
            stmt.setString(4, fornecedor.getEmail());
            stmt.setString(5, fornecedor.getTelefone());
            stmt.setInt(6, fornecedor.getEnd_codigo());
            stmt.execute();
            
            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "fornecedor adicionado com sucesso!");
        }
        catch(SQLException ex){
            System.out.println("Erro ao inserir Forecedor:" + ex.getMessage());
            
        }
    }       
    public int ProcurarId(String cnpj) {
        String sql = "SELECT for_codigo FROM Fornecedor WHERE for_cnpj = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, cnpj);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("for_codigo");
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao Procurar Codigo: " + ex.getMessage());
            return 0;
        }
        return 0;
    }
   
    
}


