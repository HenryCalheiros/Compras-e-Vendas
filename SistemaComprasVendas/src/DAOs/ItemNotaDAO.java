package DAOs;

import Classes.ItemNota;
import Classes.Nota;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ItemNotaDAO {
    private Conexao conexao;
    private Connection conn;
    
    public ItemNotaDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void cadastrar(ItemNota item){
        String sqlINsert = "INSERT INTO itemNota (itm_quantidade, pro_codigo, not_codigo) VALUES (?, ?, ?);";
        try{

            PreparedStatement stmt = conn.prepareStatement(sqlINsert);
            stmt.setInt(1, item.getQuantidade());
            stmt.setInt(2, item.getProCodigo().getCodigo());
            stmt.setInt(3, item.getNotCodigo().getCodigo());

            stmt.execute();
            
            String sqlSelect = "SELECT tip_codigo FROM notas WHERE not_codigo = ?;";
            try{
                PreparedStatement stmtSelect = conn.prepareStatement(sqlSelect, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                stmtSelect.setInt(1, item.getNotCodigo().getCodigo());
                ResultSet rs = stmtSelect.executeQuery();
                rs.first();

                String sqlUpdate;
                
                if(rs.getInt("tip_codigo") == 1){
                    sqlUpdate = "UPDATE produto SET pro_qtdestoque = pro_qtdestoque + ? WHERE pro_codigo = ?;";
                    
                    
                } else{
                    sqlUpdate = "UPDATE produto SET pro_qtdestoque = pro_qtdestoque - ? WHERE pro_codigo = ?;";
                }
                try{
                    PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                    stmtUpdate.setInt(1, item.getQuantidade());
                    stmtUpdate.setInt(2, item.getProCodigo().getCodigo());
                    
                    stmtUpdate.execute();
                    
                    JOptionPane.showMessageDialog(null, "Foi adicionado um item nota com sucesso");
                } catch(SQLException ex){
                    System.out.println("Erro ao Atualizar "+ ex.getMessage());
                }
            } catch(SQLException ex){
                System.out.println("Erro ao Consultar"+ ex.getMessage());
            }
        }catch(SQLException ex){
            System.out.println("Erro ao Cadastrar"+ ex.getMessage());
        }
        
    }
    
    public List<ItemNota> getItemNotas(){
        String sqlSelect = "SELECT itm_codigo, itm_quantidade, pro_nome, not_codigo "
                + "FROM itemNota "
                    + "INNER JOIN produto USING(pro_codigo) "
                    + "INNER JOIN notas USING (not_codigo)"
                + "ORDER BY itm_codigo;";
        try{
            PreparedStatement stmt = conn.prepareStatement(sqlSelect, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery();
            List<ItemNota> listaNtoas = new ArrayList(); 
            while (rs.next()){
                ItemNota notas = new ItemNota();
                notas.setCodigo(rs.getInt("itm_codigo"));
                notas.setQuantidade(rs.getInt("itm_quantidade"));
                notas.setProNome(rs.getString("pro_nome"));
                notas.setNotaCodigo(rs.getInt("not_codigo"));
               
                listaNtoas.add(notas);
            }
            return listaNtoas;
        } catch(SQLException ex){
            System.out.println("Erro ao consultar"+ ex.getMessage());
            return null;
        }
    }
    
}
