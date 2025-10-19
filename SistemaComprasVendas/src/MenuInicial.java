
import Cadastrar.CadastrarClientes;
import Listar.ListarClientes;
import Cadastrar.CadastrarFornecedor;
import Listar.ListarFornecedor;
import Cadastrar.CadastrarItemNota;
import Listar.ListarItemNota;
import Cadastrar.CadastrarNota;
import Listar.ListarNota;
import Cadastrar.CadastrarProduto;
import Listar.ListarProduto;

public class MenuInicial extends javax.swing.JFrame {

    public MenuInicial() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BTNProdutoCadastrar = new javax.swing.JButton();
        BTNProdutoListar = new javax.swing.JButton();
        BTNCadastrarFornecedor = new javax.swing.JButton();
        BTNForncedorListar = new javax.swing.JButton();
        BTNCadastrarCliente = new javax.swing.JButton();
        BTNClienteListar = new javax.swing.JButton();
        BTNCadastrarNota = new javax.swing.JButton();
        BTNNotaListar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        BTNSAIR = new javax.swing.JButton();
        BTNCadastrarItemNota = new javax.swing.JButton();
        BTNListarItemNota = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        BTNProdutoCadastrar.setText("Cadastrar Produto");
        BTNProdutoCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNProdutoCadastrarActionPerformed(evt);
            }
        });

        BTNProdutoListar.setText("Listar Produto");
        BTNProdutoListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNProdutoListarActionPerformed(evt);
            }
        });

        BTNCadastrarFornecedor.setText("Cadastrar Fornecedor");
        BTNCadastrarFornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCadastrarFornecedorActionPerformed(evt);
            }
        });

        BTNForncedorListar.setText("Listar Fornecedor");
        BTNForncedorListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNForncedorListarActionPerformed(evt);
            }
        });

        BTNCadastrarCliente.setText("Cadastrar Clientes");
        BTNCadastrarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCadastrarClienteActionPerformed(evt);
            }
        });

        BTNClienteListar.setText("Listar Clientes");
        BTNClienteListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNClienteListarActionPerformed(evt);
            }
        });

        BTNCadastrarNota.setText("Cadastrar Nota");
        BTNCadastrarNota.setToolTipText("");
        BTNCadastrarNota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCadastrarNotaActionPerformed(evt);
            }
        });

        BTNNotaListar.setText("Listar Notas");
        BTNNotaListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNNotaListarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Consolas", 0, 36)); // NOI18N
        jLabel1.setText("MENU");

        BTNSAIR.setText("SAIR");

        BTNCadastrarItemNota.setText("Cadastrar Itens na nota");
        BTNCadastrarItemNota.setToolTipText("");
        BTNCadastrarItemNota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCadastrarItemNotaActionPerformed(evt);
            }
        });

        BTNListarItemNota.setText("Listar Itens em notas");
        BTNListarItemNota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNListarItemNotaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(BTNSAIR, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BTNProdutoCadastrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTNProdutoListar, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BTNCadastrarFornecedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTNForncedorListar, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BTNCadastrarCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTNClienteListar, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BTNCadastrarNota, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTNNotaListar, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BTNCadastrarItemNota, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTNListarItemNota, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(70, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(403, 403, 403))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(BTNSAIR, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(jLabel1)
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BTNCadastrarNota, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNNotaListar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BTNCadastrarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNClienteListar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BTNCadastrarFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNForncedorListar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BTNProdutoCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNProdutoListar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BTNCadastrarItemNota, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNListarItemNota, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(133, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNProdutoCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNProdutoCadastrarActionPerformed
        // TODO add your handling code here:
        CadastrarProduto window = new CadastrarProduto();
        window.setVisible(true);
    }//GEN-LAST:event_BTNProdutoCadastrarActionPerformed

    private void BTNCadastrarFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCadastrarFornecedorActionPerformed
        // TODO add your handling code here:
        CadastrarFornecedor window = new CadastrarFornecedor();
        window.setVisible(true);
    }//GEN-LAST:event_BTNCadastrarFornecedorActionPerformed

    private void BTNCadastrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCadastrarClienteActionPerformed
        // TODO add your handling code here:
        CadastrarClientes window = new CadastrarClientes();
        window.setVisible(true);
    }//GEN-LAST:event_BTNCadastrarClienteActionPerformed

    private void BTNCadastrarNotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCadastrarNotaActionPerformed
        // TODO add your handling code here:
        CadastrarNota window = new CadastrarNota();
        window.setVisible(true);
    }//GEN-LAST:event_BTNCadastrarNotaActionPerformed

    private void BTNProdutoListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNProdutoListarActionPerformed
        // TODO add your handling code here:
        ListarProduto window = new ListarProduto();
        window.setVisible(true);
    }//GEN-LAST:event_BTNProdutoListarActionPerformed

    private void BTNForncedorListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNForncedorListarActionPerformed
        // TODO add your handling code here:
        ListarFornecedor window = new ListarFornecedor();
        window.setVisible(true);
    }//GEN-LAST:event_BTNForncedorListarActionPerformed

    private void BTNClienteListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNClienteListarActionPerformed
        // TODO add your handling code here:
        ListarClientes window = new ListarClientes();
        window.setVisible(true);
    }//GEN-LAST:event_BTNClienteListarActionPerformed

    private void BTNNotaListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNNotaListarActionPerformed
        // TODO add your handling code here:
        ListarNota window = new ListarNota();
        window.setVisible(true);
    }//GEN-LAST:event_BTNNotaListarActionPerformed

    private void BTNCadastrarItemNotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCadastrarItemNotaActionPerformed
        // TODO add your handling code here:
        CadastrarItemNota window = new CadastrarItemNota();
        window.setVisible(true);
    }//GEN-LAST:event_BTNCadastrarItemNotaActionPerformed

    private void BTNListarItemNotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNListarItemNotaActionPerformed
        // TODO add your handling code here:
        ListarItemNota window = new ListarItemNota();
        window.setVisible(true);
    }//GEN-LAST:event_BTNListarItemNotaActionPerformed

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
            java.util.logging.Logger.getLogger(MenuInicial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuInicial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuInicial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuInicial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuInicial().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNCadastrarCliente;
    private javax.swing.JButton BTNCadastrarFornecedor;
    private javax.swing.JButton BTNCadastrarItemNota;
    private javax.swing.JButton BTNCadastrarNota;
    private javax.swing.JButton BTNClienteListar;
    private javax.swing.JButton BTNForncedorListar;
    private javax.swing.JButton BTNListarItemNota;
    private javax.swing.JButton BTNNotaListar;
    private javax.swing.JButton BTNProdutoCadastrar;
    private javax.swing.JButton BTNProdutoListar;
    private javax.swing.JButton BTNSAIR;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
