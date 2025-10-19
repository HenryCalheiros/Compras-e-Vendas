package Listar;

import Classes.ItemNota;
import DAOs.ItemNotaDAO;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class ListarItemNota extends javax.swing.JFrame {
    public ListarItemNota() {
        initComponents();
        preencherTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_itemnotas = new javax.swing.JTable();
        lbl_Cadastro = new javax.swing.JLabel();
        BTNVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tbl_itemnotas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Quantidade", "Produto", "Nota"
            }
        ));
        jScrollPane1.setViewportView(tbl_itemnotas);

        lbl_Cadastro.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        lbl_Cadastro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Cadastro.setText("Item das Notas");

        BTNVoltar.setText("Voltar");
        BTNVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNVoltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(355, 355, 355)
                        .addComponent(lbl_Cadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 347, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BTNVoltar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(BTNVoltar)
                .addGap(30, 30, 30)
                .addComponent(lbl_Cadastro)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 379, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNVoltarActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_BTNVoltarActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ListarItemNota().setVisible(true);
            }
        });
    }
    
    public void preencherTabela(){
        ItemNotaDAO itemnotaDAO = new ItemNotaDAO();
        List<ItemNota> listaItemNotas = itemnotaDAO.getItemNotas();
        
        DefaultTableModel tabelaNotas = (DefaultTableModel) tbl_itemnotas.getModel();
        for(ItemNota itemnotas: listaItemNotas){
            Object[] obj = new Object[]{
                itemnotas.getCodigo(),
                itemnotas.getQuantidade(),
                itemnotas.getProNome(),
                itemnotas.getNotaCodigo()
            };
            tabelaNotas.addRow(obj);
        }
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNVoltar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_Cadastro;
    private javax.swing.JTable tbl_itemnotas;
    // End of variables declaration//GEN-END:variables
}
