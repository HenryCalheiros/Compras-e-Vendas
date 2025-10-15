/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Produto;

import DAO.Conexao;
import Produto.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author 2830482411035
 */
public class ProdutoDAO {
    private Conexao conexao;
    private Connection conn;
    
    public ProdutoDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void inserirProduto(Produto produto){
        String sql = "INSERT INTO Produto(pro_nome, pro_preco, pro_qnt, pro_descricao, cat_codigo) VALUES(?,?,?,?,?);";
        
        try{
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, produto.getNome());
            stmt.setFloat(2, produto.getPreco());
            stmt.setInt(3, produto.getQnt());
            stmt.setString(4,produto.getDescricao());
            stmt.setInt(5, produto.getCat_codigo());
            stmt.execute();
            
            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "Produto adicionado com sucesso!");
        }
        catch(SQLException ex){
            System.out.println("Erro ao inserir pessoa:" + ex.getMessage());
            
        }
    }   
    public String ProcurarNome(int id) {
        String sql = "SELECT pro_nome FROM Produto WHERE pro_codigo = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("pro_nome");
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao procurar Nome: " + ex.getMessage());
            return "erro";
        }
        return "NAO FOI";
    }
    
}
