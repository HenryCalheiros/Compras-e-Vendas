/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package FormaPagamento;

import Categoria.Categoria;
import DAO.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Henry
 */
public class FormaPagamentoDAO {
        
    
    private Conexao conexao;
    private Connection conn;
    
    public FormaPagamentoDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    public FormaPagamento CarregarFormaPagamento(int procura) {
        String sql = "SELECT * FROM FormaPagamento WHERE fpg_codigo = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, procura);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                FormaPagamento formapagamento = new FormaPagamento();
                formapagamento.setCodigo(rs.getInt("fpg_codigo"));
                formapagamento.setNome(rs.getString("fpg_nome"));
                return formapagamento;
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao selecionar Forma de Pagamento: " + ex.getMessage());
        }

        return null; 
    }
    public int ProcurarId(String nome) {
        String sql = "SELECT fpg_codigo FROM FormaPagamento WHERE fpg_nome = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("fpg_codigo");
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao procurar codigo: " + ex.getMessage());
            return 0;
        }
        return 0;
    }
}
