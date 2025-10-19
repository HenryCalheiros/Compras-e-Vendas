package DAOs;

import Classes.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ClienteDAO {
    private Conexao conexao;
    private Connection conn;
    
    public ClienteDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void cadastrar(Cliente cliente){
        String sql = "INSERT INTO cliente (cli_nome, cli_CPF, cli_email, cli_telefone, cli_numero, cli_bairro, cli_cidade, cli_uf)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?);";
        try{
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefone());
            stmt.setString(5, cliente.getNumero());
            stmt.setString(6, cliente.getBairro());
            stmt.setString(7, cliente.getCidade());
            stmt.setString(8, cliente.getUf());
            
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Cliente Cadastrado");
        }catch(SQLException ex){
            System.out.println("Erro ao Cadastrar "+ ex.getMessage());
        }
    }
    
    public List<Cliente> getClientes(){
        String sql = "SELECT cli_codigo, cli_nome, cli_CPF, cli_email, cli_telefone, cli_numero, cli_bairro, cli_cidade, cli_uf"
                + " FROM cliente";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery();
            List<Cliente> listaClientes = new ArrayList();
            
            while (rs.next()){
                Cliente cliente = new Cliente();
                cliente.setCodigo(rs.getInt("cli_codigo"));
                cliente.setNome(rs.getString("cli_nome"));
                cliente.setCpf(rs.getString("cli_CPF"));
                cliente.setEmail(rs.getString("cli_email"));
                cliente.setTelefone(rs.getString("cli_telefone"));
                cliente.setNumero(rs.getString("cli_numero"));
                cliente.setBairro(rs.getString("cli_bairro"));
                cliente.setCidade(rs.getString("cli_cidade"));
                cliente.setUf(rs.getString("cli_uf"));
                
                listaClientes.add(cliente);
            }
            return listaClientes;
        } catch(SQLException ex){
            System.out.println("Erro ao consultar "+ ex.getMessage());
            return null;
        }
    }
}
