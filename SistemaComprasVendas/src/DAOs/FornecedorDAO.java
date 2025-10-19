package DAOs;

import Classes.Fornecedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class FornecedorDAO {
    private Conexao conexao;
    private Connection conn;
    
    public FornecedorDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void cadastrar(Fornecedor fornecedor){
        String sql = "INSERT INTO fornecedor (for_nome, for_nomefantasia, for_cnpj, for_email, for_telefone, for_numero, for_bairro, for_municipio, for_uf)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);";
        try{
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getNomeFantasia());
            stmt.setString(3, fornecedor.getCnpj());
            stmt.setString(4, fornecedor.getEmail());
            stmt.setString(5, fornecedor.getTelefone());
            stmt.setString(6, fornecedor.getNumero());
            stmt.setString(7, fornecedor.getBairro());
            stmt.setString(8, fornecedor.getMunicipio());
            stmt.setString(9, fornecedor.getUf());
            
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Fornecedor Cadastrado com sucesso!!", "Cadastro", 1);
        }catch(SQLException ex){
            System.out.println("Erro ao Cadastrar "+ ex.getMessage());
        }
    }
    
    public List<Fornecedor> getFornecedores(){
        String sql = "SELECT for_codigo, for_nome, for_nomefantasia, for_cnpj, for_email, for_telefone, for_numero, for_bairro, for_municipio, for_uf "
                + "FROM fornecedor;";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery();
            List<Fornecedor> listaFornecedores = new ArrayList();
            
            while (rs.next()){
                Fornecedor fornecedor = new Fornecedor();
                fornecedor.setCodigo(rs.getInt("for_codigo"));
                fornecedor.setNome(rs.getString("for_nome"));
                fornecedor.setNomeFantasia(rs.getString("for_nomefantasia"));
                fornecedor.setCnpj(rs.getString("for_cnpj"));
                fornecedor.setEmail(rs.getString("for_email"));
                fornecedor.setTelefone(rs.getString("for_telefone"));
                fornecedor.setNumero(rs.getString("for_numero"));
                fornecedor.setBairro(rs.getString("for_bairro"));
                fornecedor.setMunicipio(rs.getString("for_municipio"));
                fornecedor.setUf(rs.getString("for_uf"));
                
                listaFornecedores.add(fornecedor);
            }
            return listaFornecedores;
        } catch(SQLException ex){
            System.out.println("Erro ao consultar "+ ex.getMessage());
            return null;
        }
    }
}