/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Venda;

import Categoria.Categoria;
import DAO.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author Henry
 */
public class VendaDAO {
    
            
    private Conexao conexao;
    private Connection conn;
    
    VendaDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    public void InserirVenda(Venda venda){
        String sql = "Update Venda set ven_data = ?, cli_codigo = ?, fpg_codigo = ? where ven_codigo = ?";
        
        
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, venda.getData());
            stmt.setInt(2, venda.getCli_codigo());
            stmt.setInt(3, venda.getFpg_codigo());
            stmt.setInt(4, venda.getCodigo());
            stmt.execute();
           
            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "Venda adicionado com sucesso!");
            
            
        }catch (SQLException ex){
            System.out.println("Erro ao inserir venda: " + ex.getMessage());
        }
    }
    
    
public int InserirVendaID(Venda venda) {
    int idGerado = 0;
    String sql = "INSERT INTO Venda(ven_precodigo) VALUES (?)";

    try {
        PreparedStatement stmt = this.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setBoolean(1, venda.getPrecodigo());
        stmt.executeUpdate();
        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            idGerado = rs.getInt(1); // pega o ven_codigo gerado
            System.out.println("ID gerado: " + idGerado);
        }

    } catch (SQLException ex) {
        System.out.println("Erro ao inserir venda id: " + ex.getMessage());
    }

    return idGerado;
}

    
    public void UpdateToFalse(int codigo) {
        String sql = "UPDATE Venda SET ven_precodigo = FALSE WHERE ven_codigo = ?";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setBoolean(1, false);
            stmt.executeUpdate(); // executa a atualização
            stmt.close(); // boa prática fechar o statement
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar: " + ex.getMessage());
        }
    }

}
