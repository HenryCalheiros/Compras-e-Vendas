/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Compra;

import Venda.*;
import Categoria.Categoria;
import DAO.Conexao;
import ItemCompra.ItemCompra;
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
public class CompraDAO {
    
            
    private Conexao conexao;
    private Connection conn;
    
    CompraDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    public void InserirCompra(Compra compra){
        String sql = "Update Compra set com_data = ?, for_codigo = ?, fpg_codigo = ? where com_codigo = ?";
        
        
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, compra.getData());
            stmt.setInt(2, compra.getFor_codigo());
            stmt.setInt(3, compra.getFpg_codigo());
            stmt.setInt(4, compra.getCodigo());
            stmt.execute();
           
            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "Compra adicionado com sucesso!");
            
            
        }catch (SQLException ex){
            System.out.println("Erro ao inserir Compra: " + ex.getMessage());
        }
    }
    
    
public int InserirCompraID(Compra compra) {
    int idGerado = 0;
    String sql = "INSERT INTO Compra(com_precodigo) VALUES (?)";

    try {
        PreparedStatement stmt = this.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setBoolean(1, compra.getPrecodigo());
        stmt.executeUpdate();
        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            idGerado = rs.getInt(1); // pega o ven_codigo gerado
            System.out.println("ID gerado: " + idGerado);
        }

    } catch (SQLException ex) {
        System.out.println("Erro ao inserir compra id: " + ex.getMessage());
    }

    return idGerado;
}

    
    public void UpdateToFalse(int codigo) {
        String sql = "UPDATE Compra SET com_precodigo = FALSE WHERE com_codigo = ?";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setBoolean(1, false);
            stmt.executeUpdate(); // executa a atualização
            stmt.close(); // boa prática fechar o statement
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar: " + ex.getMessage());
        }
    }

   public int SelecionarPrecoTotal(Compra compra) {
    int precototal = 0;
    String sql = "select com_valorTotal from Compra where com_codigo = ?";

    try {
        PreparedStatement stmt = this.conn.prepareStatement(sql);
        stmt.setBoolean(1, compra.getPrecodigo());
        
                
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            precototal = rs.getInt(1); // pega o ven_codigo gerado
            System.out.println("ID gerado: " + precototal);
        }
        
    } catch (SQLException ex) {
        System.out.println("Erro ao inserir compra id: " + ex.getMessage());
    }

    return precototal;
}
}
