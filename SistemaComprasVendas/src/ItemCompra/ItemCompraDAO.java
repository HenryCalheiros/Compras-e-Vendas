/*
* To change this license header, choose License Headers in Project Properties.
* To change this template file, choose Tools | Templates
* and open the template in the editor.
*/
package ItemCompra;

import Compra.Compra;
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
public class ItemCompraDAO {
    private Conexao conexao;
    private Connection conn;
            int idGerado = 0;

    ItemCompraDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    public void InserirCompraID(ItemCompra itemcompra) {
        String sql = "INSERT INTO ItemCompra(com_codigo) VALUES(?);";
        int idGerado = 0;
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, itemcompra.getCodigoCompra());

            stmt.executeUpdate();  // Use executeUpdate() ao invés de execute()

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                idGerado = rs.getInt(1);
                itemcompra.setCodigo(idGerado);
                System.out.println("ID gerado itemcompradao: " + idGerado);
            }

            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "Item da compra ID adicionado com sucesso!");

        } catch (SQLException ex) {
            System.out.println("Erro ao inserir Item Compra: " + ex.getMessage());
        }
       // return idGerado;
    }
    public int InserirCompra(ItemCompra itemcompra) {
        String sql = "INSERT INTO ItemCompra(com_codigo, pro_codigo, itc_qnt, itc_precoTotal) VALUES(?,?,?,?);";
        int idGerado = 0;
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setInt(1, itemcompra.getCodigoCompra());
            stmt.setInt(2, itemcompra.getCodigoProduto());
            stmt.setInt(3, itemcompra.getQuantidade());
            stmt.setFloat(4, itemcompra.getPrecototal());

            stmt.executeUpdate();  // Use executeUpdate() ao invés de execute()

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                idGerado = rs.getInt(1);
                itemcompra.setCodigo(idGerado);
                System.out.println("ID gerado: " + idGerado);
            }

            System.out.println("Parabéns");
            JOptionPane.showMessageDialog(null, "Item da compra adicionado com sucesso!");

        } catch (SQLException ex) {
            System.out.println("Erro ao inserir Item Compra: " + ex.getMessage());
        }
        return idGerado;
    }

    public void updateQuantidade(ItemCompra itemcompra) {
        String sql = "UPDATE Produto SET pro_qnt = pro_qnt + ? WHERE pro_codigo = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1, itemcompra.getQuantidade());       // quantidade vendida
            stmt.setInt(2, itemcompra.getCodigoProduto());    // codigo do produto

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
    public void updatePrecoTotal(ItemCompra itemcompra) {
        String sql = "UPDATE Compra SET com_precoTotal += "
                + "(select itc_precoTotal*itc_qnt from ItemCompra where itc_codigo = ?) WHERE pro_codigo = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);

            stmt.setInt(1, itemcompra.getCodigo());       // quantidade vendida
            stmt.setInt(2, itemcompra.getCodigoCompra());    // codigo do produto

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) { 
                System.out.println("Preco atualizado com sucesso.");
                
            } else {
                System.out.println("Produto não encontrado ou preco não atualizada.");
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar preco do venda: " + ex.getMessage());
        }
    }
    
}