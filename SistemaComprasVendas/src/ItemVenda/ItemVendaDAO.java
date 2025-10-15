/*
* To change this license header, choose License Headers in Project Properties.
* To change this template file, choose Tools | Templates
* and open the template in the editor.
*/
package ItemVenda;

import DAO.Conexao;
import Venda.Venda;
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
public class ItemVendaDAO {
    private Conexao conexao;
    private Connection conn;
            int idGerado = 0;

    ItemVendaDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
public void InserirVenda(ItemVenda itemvenda) {
    
    String sql = "INSERT INTO ItemVenda(ven_codigo, pro_codigo, itv_qnt, itv_precoTotal) VALUES(?,?,?,?);";

    try {
        PreparedStatement stmt = this.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        stmt.setInt(1, itemvenda.getCodigoVenda());
        stmt.setInt(2, itemvenda.getCodigoProduto());
        stmt.setInt(3, itemvenda.getQuantidade());
        stmt.setFloat(4, itemvenda.getPrecototal());

        stmt.executeUpdate();  // Use executeUpdate() ao invés de execute()

        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            int idGerado = rs.getInt(1);
            itemvenda.setCodigo(idGerado);
            System.out.println("ID gerado: " + idGerado);
        }

        System.out.println("Parabéns");
        JOptionPane.showMessageDialog(null, "Item da venda adicionado com sucesso!");

    } catch (SQLException ex) {
        System.out.println("Erro ao inserir Item Venda: " + ex.getMessage());
    }
}
public void updateid(ItemVenda itemvenda){
    String sql = "UPDATE Venda SET ven_codigo = ? WHERE ven_precodigo = ?";
    try{
        PreparedStatement stmt = this.conn.prepareStatement(sql);
        stmt.setInt(1, itemvenda.getCodigoVenda());
        stmt.setBoolean(2, true);
        
        System.out.println("SFEFA");
        
    }    catch (SQLException ex) {
        System.out.println("Erro ao udate id: " + ex.getMessage());
    }
    
    
}
public void updateQuantidade(ItemVenda itemvenda) {
    String sql = "UPDATE Produto SET pro_qnt = pro_qnt - ? WHERE pro_codigo = ?";

    try {
        PreparedStatement stmt = this.conn.prepareStatement(sql);

        stmt.setInt(1, itemvenda.getQuantidade());       // quantidade vendida
        stmt.setInt(2, itemvenda.getCodigoProduto());    // código do produto

        int rowsAffected = stmt.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Estoque atualizado com sucesso.");
        } else {
            System.out.println("Produto não encontrado ou quantidade não atualizada.");
        }

    } catch (SQLException ex) {
        System.out.println("Erro ao atualizar quantidade do produto: " + ex.getMessage());
    }
}

}