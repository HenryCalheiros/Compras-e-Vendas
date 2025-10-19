package DAOs;


import Classes.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProdutoDAO {
    private Conexao conexao;
    private Connection conn;
    
    public ProdutoDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void cadastrar(Produto produto){
        String sql = "INSERT INTO produto (pro_nome, pro_desc, pro_precovenda, pro_qtdestoque) VALUES (?, ?, ?, ?);";
        try{
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setFloat(3, produto.getPrecoVenda());
            stmt.setInt(4, produto.getEstoque());
            
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Produto Cadastrado com sucesso!!", "Cadastro", 1);
        }catch(SQLException ex){
            System.out.println("Erro ao Cadastrar"+ ex.getMessage());
        }
    }
    
    public void alterar(Produto produto){
        String sql = "UPDATE produto SET pro_nome = ?, pro_desc = ?, pro_precovenda = ?, pro_qtdestoque = ? WHERE pro_codigo = ?;";
        
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setFloat(3, produto.getPrecoVenda());
            stmt.setInt(4, produto.getEstoque());
            stmt.setInt(5, produto.getCodigo());
            
            stmt.execute();
        }catch(SQLException ex){
            System.out.println("Erro ao alterar "+ ex.getMessage());
        }
    }
    
    public List<Produto> getProdutos(){
        String sql = "SELECT * FROM produto;";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery();
            List<Produto> listaProdutos = new ArrayList();
            while (rs.next()){
                Produto produto = new Produto();
                produto.setCodigo(rs.getInt("pro_codigo"));
                produto.setNome(rs.getString("pro_nome"));
                produto.setDescricao(rs.getString("pro_desc"));
                produto.setPrecoVenda(rs.getFloat("pro_precovenda"));
                produto.setEstoque(rs.getInt("pro_qtdestoque"));
                listaProdutos.add(produto);
            }
            return listaProdutos;
        } catch(SQLException ex){
            System.out.println("Erro ao consultar: "+ ex.getMessage());
            return null;
        }
    }
}
