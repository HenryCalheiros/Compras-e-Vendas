package Cadastrar;

import Classes.Nota;
import Classes.Cliente;
import DAOs.ClienteDAO;
import DAOs.FornecedorDAO;
import DAOs.NotaDAO;
import Classes.Fornecedor;
import java.util.List;
import javax.swing.JOptionPane;

public class CadastrarNota extends javax.swing.JFrame {
    int tipo = 0;
    public CadastrarNota() {
        initComponents();
        preencherComboCliente();
        preencherComboFornecedor();
        
        labelCliente.setVisible(false);
        labelFornecedor.setVisible(false);
        
        COMBOCLIENTE.setVisible(false);
        COMBOFORNECEDOR.setVisible(false);

    }
    
    public void preencherComboCliente(){
        ClienteDAO clienteDAO = new ClienteDAO();
        List<Cliente> listaClientes = clienteDAO.getClientes();
        COMBOCLIENTE.addItem("");
        for(Cliente cliente : listaClientes){
            COMBOCLIENTE.addItem(cliente);
        }
    }
    
    public void preencherComboFornecedor(){
        FornecedorDAO fornecedorDAO = new FornecedorDAO();
        List<Fornecedor> listaFornecedor = fornecedorDAO.getFornecedores();
        COMBOFORNECEDOR.addItem("");
        for(Fornecedor fornecedor : listaFornecedor){
            COMBOFORNECEDOR.addItem(fornecedor);
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TipoNota = new javax.swing.ButtonGroup();
        btn_cadastrar = new javax.swing.JButton();
        btn_limpar = new javax.swing.JButton();
        COMBOCLIENTE = new javax.swing.JComboBox();
        COMBOFORNECEDOR = new javax.swing.JComboBox();
        rdoCOMPRA = new javax.swing.JRadioButton();
        VENDA = new javax.swing.JRadioButton();
        lbl_Cadastro1 = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JButton();
        labelCliente = new javax.swing.JLabel();
        labelFornecedor = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        btn_cadastrar.setText("Cadastrar");
        btn_cadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cadastrarActionPerformed(evt);
            }
        });

        btn_limpar.setText("Limpar");
        btn_limpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limparActionPerformed(evt);
            }
        });

        COMBOCLIENTE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                COMBOCLIENTEActionPerformed(evt);
            }
        });

        TipoNota.add(rdoCOMPRA);
        rdoCOMPRA.setText("Compra");
        rdoCOMPRA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoCOMPRAActionPerformed(evt);
            }
        });

        TipoNota.add(VENDA);
        VENDA.setText("Venda");
        VENDA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VENDAActionPerformed(evt);
            }
        });

        lbl_Cadastro1.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        lbl_Cadastro1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Cadastro1.setText("Cadastrar ");

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        labelCliente.setText("Cliente");

        labelFornecedor.setText("Fornecedor");

        jLabel3.setText("Tipo");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(COMBOCLIENTE, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelFornecedor)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(COMBOFORNECEDOR, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnVoltar)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(VENDA)
                                    .addComponent(rdoCOMPRA))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(336, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btn_cadastrar)
                        .addGap(59, 59, 59))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btn_limpar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lbl_Cadastro1, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(296, 296, 296))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_limpar)
                    .addComponent(btnVoltar))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lbl_Cadastro1)
                        .addGap(24, 24, 24)
                        .addComponent(rdoCOMPRA)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 4, Short.MAX_VALUE)))
                .addComponent(VENDA)
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelFornecedor)
                    .addComponent(COMBOFORNECEDOR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelCliente)
                    .addComponent(COMBOCLIENTE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69)
                .addComponent(btn_cadastrar)
                .addContainerGap(68, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_cadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cadastrarActionPerformed

        
        if(rdoCOMPRA.isSelected()){
            tipo = 1;
        } else if(VENDA.isSelected()){
            tipo = 2;
        }
       
        Nota nota = new Nota();
        if(COMBOCLIENTE.getSelectedItem().equals("")){
            Fornecedor fornecedor = (Fornecedor) COMBOFORNECEDOR.getSelectedItem();
            nota.setFor_Codigo(fornecedor);
        } else{
            Cliente cli = (Cliente) COMBOCLIENTE.getSelectedItem();
            nota.setCli_Codigo(cli);
        }
        nota.setTip_Codigo(tipo);

        NotaDAO notaDAO = new NotaDAO();
        notaDAO.cadastrar(nota);

        limparFormulario();
        this.dispose();
    }//GEN-LAST:event_btn_cadastrarActionPerformed

    private void btn_limparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limparActionPerformed
        limparFormulario();
    }//GEN-LAST:event_btn_limparActionPerformed

    private void VENDAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VENDAActionPerformed
        // TODO add your handling code here:
        labelCliente.setVisible(true);
        labelFornecedor.setVisible(false);
        
        COMBOFORNECEDOR.setVisible(false);
        COMBOCLIENTE.setVisible(true);
    }//GEN-LAST:event_VENDAActionPerformed

    private void COMBOCLIENTEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_COMBOCLIENTEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_COMBOCLIENTEActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:]
        this.dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void rdoCOMPRAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoCOMPRAActionPerformed
        // TODO add your handling code here:
        labelCliente.setVisible(false);
        labelFornecedor.setVisible(true);
        
        COMBOCLIENTE.setVisible(false);
        COMBOFORNECEDOR.setVisible(true);
    }//GEN-LAST:event_rdoCOMPRAActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(CadastrarNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CadastrarNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CadastrarNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CadastrarNota.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastrarNota().setVisible(true);
            }
        });
    }
    
    public void limparFormulario(){
        COMBOCLIENTE.setSelectedIndex(0);
        COMBOFORNECEDOR.setSelectedIndex(0);
        TipoNota.clearSelection();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox COMBOCLIENTE;
    private javax.swing.JComboBox COMBOFORNECEDOR;
    private javax.swing.ButtonGroup TipoNota;
    private javax.swing.JRadioButton VENDA;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JButton btn_cadastrar;
    private javax.swing.JButton btn_limpar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel labelCliente;
    private javax.swing.JLabel labelFornecedor;
    private javax.swing.JLabel lbl_Cadastro1;
    private javax.swing.JRadioButton rdoCOMPRA;
    // End of variables declaration//GEN-END:variables
}
