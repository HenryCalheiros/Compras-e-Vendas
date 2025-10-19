package Listar;

import Classes.Nota;
import DAOs.NotaDAO;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class ListarNota extends javax.swing.JFrame {


    public ListarNota() {
        initComponents();
        preencherTabela();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        Tabela = new javax.swing.JTable();
        lbl_Tabela = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "date", "Cliente", "Fornecedor", "Tipo"
            }
        ));
        jScrollPane1.setViewportView(Tabela);

        lbl_Tabela.setFont(new java.awt.Font("Calibri", 1, 12)); // NOI18N
        lbl_Tabela.setText("Produto");

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(479, Short.MAX_VALUE)
                .addComponent(lbl_Tabela)
                .addGap(465, 465, 465))
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(btnVoltar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnVoltar)
                .addGap(18, 18, 18)
                .addComponent(lbl_Tabela)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 373, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:]
        this.dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ListarNota().setVisible(true);
            }
        });
    }
    public void preencherTabela(){
        NotaDAO notaDAO = new NotaDAO();
        List<Nota> listaNotas = notaDAO.getNotas();
        
        DefaultTableModel tabelaNotas = (DefaultTableModel) Tabela.getModel();

        for(Nota notas: listaNotas){
            Object[] obj = new Object[]{
                notas.getCodigo(),
                notas.getData(),
                notas.getCli_Nome(),
                notas.getFun_NomeFantasia(),
                notas.getTip_Nome()
            };
            tabelaNotas.addRow(obj);
        }
        
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Tabela;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_Tabela;
    // End of variables declaration//GEN-END:variables
}
