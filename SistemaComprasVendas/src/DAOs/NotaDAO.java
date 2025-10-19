package DAOs;

import Classes.Nota;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class NotaDAO {
    private Conexao conexao;
    private Connection conn;
    
    public NotaDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void cadastrar(Nota nota){
        if(nota.getCli_Codigo() != null){
            String sql = "INSERT INTO notas (not_data, cli_codigo, tip_codigo) VALUES (?, ?, ?);";
            try{

                PreparedStatement stmt = conn.prepareStatement(sql);
                LocalDate data = LocalDate.now();
                stmt.setString(1, data.toString());
                stmt.setInt(2, nota.getCli_Codigo().getCodigo());
                stmt.setInt(3, nota.getTip_Codigo());

                stmt.execute();

                JOptionPane.showMessageDialog(null, "Nota Cadastrada");
            }catch(SQLException ex){
                System.out.println("Erro ao Cadastrar  "+ ex.getMessage());
            }
        } else{
            String sql = "INSERT INTO notas (not_data, for_codigo, tip_codigo) VALUES (?, ?, ?);";
            try{

                PreparedStatement stmt = conn.prepareStatement(sql);
                LocalDate data = LocalDate.now();
                stmt.setString(1, data.toString());
                stmt.setInt(2, nota.getFor_Codigo().getCodigo());
                stmt.setInt(3, nota.getTip_Codigo());

                stmt.execute();

                JOptionPane.showMessageDialog(null, "Nota Cadastrada");
            }catch(SQLException ex){
                System.out.println("Erro ao Cadastrar"+ ex.getMessage());
            }
        }
        
    }
    
    public List<Nota> getNotas(){
        String sql = "SELECT not_codigo, not_data, cli_nome, for_nomefantasia, tip_nome, tip_codigo "
                + "FROM notas "
                    + "LEFT JOIN cliente USING(cli_codigo) "
                    + "LEFT JOIN fornecedor USING(for_codigo) "
                    + "INNER JOIN TIPOS_Nota USING (tip_codigo);";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = stmt.executeQuery();
            List<Nota> listaNotas = new ArrayList();
            while (rs.next()){
                Nota nota = new Nota();
                nota.setCodigo(rs.getInt("not_codigo"));
                nota.setData(rs.getString("not_data"));
                nota.setCli_Nome(rs.getString("cli_nome"));
                nota.setFun_NomeFantasia(rs.getString("for_nomefantasia"));
                nota.setTip_Nome(rs.getString("tip_nome"));
                nota.setTip_Codigo(rs.getInt("tip_codigo"));
                
                
                listaNotas.add(nota);
            }
            return listaNotas;
        } catch(SQLException ex){
            System.out.println("Erro ao consultar todas as Notas: "+ ex.getMessage());
            return null;
        }
    }
    
}
