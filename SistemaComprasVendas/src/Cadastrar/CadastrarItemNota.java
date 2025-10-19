package Cadastrar;

import Classes.ItemNota;
import DAOs.ItemNotaDAO;
import DAOs.NotaDAO;
import DAOs.ProdutoDAO;
import Classes.Nota;
import Classes.Produto;
import java.util.List;
import javax.swing.JOptionPane;

public class CadastrarItemNota extends javax.swing.JFrame {

    public CadastrarItemNota() {
        initComponents();
        preencherComboProduto();
        preencherComboNota();
    }
    
    public void preencherComboProduto(){
        ProdutoDAO dao = new ProdutoDAO();
        List<Produto> listaProdutos = dao.getProdutos();
        COMBOPRODUTO.addItem("");
        for(Produto produto : listaProdutos){
            COMBOPRODUTO.addItem(produto);
        }
    }
    
    public void preencherComboNota(){
        NotaDAO dao = new NotaDAO();
        List<Nota> listaNotas = dao.getNotas();
        COMBONOTAS.addItem("");
        
        for(Nota nota : listaNotas){
            System.out.println(nota.getTip_Codigo());
            COMBONOTAS.addItem(nota);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        COMBONOTAS = new javax.swing.JComboBox();
        CADASTRAR = new javax.swing.JButton();
        LIMPAR = new javax.swing.JButton();
        COMBOPRODUTO = new javax.swing.JComboBox();
        TXTQUANTIDADE = new javax.swing.JTextField();
        BTNVoltar = new javax.swing.JButton();
        lbl_Cadastro1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        CADASTRAR.setText("Cadastrar");
        CADASTRAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CADASTRARActionPerformed(evt);
            }
        });

        LIMPAR.setText("Limpar");
        LIMPAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LIMPARActionPerformed(evt);
            }
        });

        TXTQUANTIDADE.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        BTNVoltar.setText("Voltar");
        BTNVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNVoltarActionPerformed(evt);
            }
        });

        lbl_Cadastro1.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        lbl_Cadastro1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Cadastro1.setText("Cadastrar ");

        jLabel1.setText("Produto");

        jLabel2.setText("Qnt");

        jLabel3.setText("Codigo da nota");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(BTNVoltar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LIMPAR, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(CADASTRAR)
                        .addGap(50, 50, 50))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lbl_Cadastro1, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(313, 313, 313))))
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(COMBONOTAS, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(620, 620, 620))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(33, 33, 33)
                        .addComponent(COMBOPRODUTO, 0, 636, Short.MAX_VALUE)
                        .addGap(231, 231, 231))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(83, 83, 83)
                        .addComponent(TXTQUANTIDADE, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(LIMPAR)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                        .addComponent(lbl_Cadastro1))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(BTNVoltar)
                        .addGap(75, 75, 75)))
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(COMBOPRODUTO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TXTQUANTIDADE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(COMBONOTAS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 99, Short.MAX_VALUE)
                .addComponent(CADASTRAR)
                .addGap(62, 62, 62))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CADASTRARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CADASTRARActionPerformed

       
        ItemNota itemNota = new ItemNota();
        Nota nota = (Nota) COMBONOTAS.getSelectedItem();
        Produto produto = (Produto) COMBOPRODUTO.getSelectedItem();

        itemNota.setQuantidade(Integer.parseInt(TXTQUANTIDADE.getText()));
        itemNota.setNotCodigo(nota);
        itemNota.setProCodigo(produto);


        ItemNotaDAO itemnotaDAO = new ItemNotaDAO();
        itemnotaDAO.cadastrar(itemNota);

        limparFormulario();
        this.dispose();
    }//GEN-LAST:event_CADASTRARActionPerformed

    private void LIMPARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LIMPARActionPerformed
        limparFormulario();
    }//GEN-LAST:event_LIMPARActionPerformed

    private void BTNVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNVoltarActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_BTNVoltarActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastrarItemNota().setVisible(true);
            }
        });
    }
    
    public void limparFormulario(){
        COMBOPRODUTO.setSelectedIndex(0);
        COMBONOTAS.setSelectedIndex(0);
        TXTQUANTIDADE.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNVoltar;
    private javax.swing.JButton CADASTRAR;
    private javax.swing.JComboBox COMBONOTAS;
    private javax.swing.JComboBox COMBOPRODUTO;
    private javax.swing.JButton LIMPAR;
    private javax.swing.JTextField TXTQUANTIDADE;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lbl_Cadastro1;
    // End of variables declaration//GEN-END:variables
}
