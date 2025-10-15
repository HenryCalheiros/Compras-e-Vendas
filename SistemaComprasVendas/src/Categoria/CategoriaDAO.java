/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Categoria;

import Categoria.Categoria;
import DAO.Conexao;
import Produto.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author 2830482411035
 */
public class CategoriaDAO {
    
    
    private Conexao conexao;
    private Connection conn;
    
    public CategoriaDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    public Categoria CarregarCategoria(int procura) {
        String sql = "SELECT * FROM Categoria WHERE cat_codigo = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, procura);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setCodigo(rs.getInt("cat_codigo"));
                categoria.setNome(rs.getString("cat_nome"));
                return categoria;
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao selecionar categoria: " + ex.getMessage());
        }

        return null; // caso não encontre ou ocorra erro
    }
    public int ProcurarId(String nome) {
        String sql = "SELECT cat_codigo FROM Categoria WHERE cat_nome = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("cat_codigo");
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao procurar codigo: " + ex.getMessage());
            return 0;
        }
        return 0;
    }
}