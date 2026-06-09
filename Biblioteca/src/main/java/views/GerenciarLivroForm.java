package views;

import controllers.LivroController;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import models.Livro;

public class GerenciarLivroForm extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GerenciarLivroForm.class.getName());
    
    public GerenciarLivroForm() {
        initComponents();
        
        List<Livro> livros = controller.buscarLivros();

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        
        for (Livro livro : livros) {
            model.addRow(new Object[]{
                livro.getId(),
                livro.getTitulo(),
                livro.getGenero(),
                livro.getAutor(),
                livro.getPaginas()
            });
        }
    }

    LivroController controller = new LivroController();
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btn_Novo = new javax.swing.JButton();
        btn_Carregar = new javax.swing.JButton();
        btn_Remover = new javax.swing.JButton();
        txt_Id = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Gerenciamento de Livros");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Titulo", "Genero", "Autor", "Paginas"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        btn_Novo.setText("Novo Livro");
        btn_Novo.addActionListener(this::btn_NovoActionPerformed);

        btn_Carregar.setText("Carregar");
        btn_Carregar.addActionListener(this::btn_CarregarActionPerformed);

        btn_Remover.setText("Remover");
        btn_Remover.addActionListener(this::btn_RemoverActionPerformed);

        txt_Id.addActionListener(this::txt_IdActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(195, 195, 195)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btn_Novo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btn_Carregar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txt_Id, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btn_Remover))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 636, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Novo)
                    .addComponent(btn_Carregar)
                    .addComponent(btn_Remover)
                    .addComponent(txt_Id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_NovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_NovoActionPerformed
        CadastroLivroForm form = new CadastroLivroForm();
        form.setVisible(true);
        form.setLocationRelativeTo(null);
    }//GEN-LAST:event_btn_NovoActionPerformed

    private void btn_RemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_RemoverActionPerformed
        int id = Integer.parseInt(txt_Id.getText());

        boolean encontrado = false;

        List<Livro> livros = controller.buscarLivros();

        for (Livro livro : livros)
        {
            if (livro.getId() == id)
            {
                encontrado = true;
                try
                {
                    if (controller.remover(livro))
                    {
                        JOptionPane.showMessageDialog(this, "Removido com sucesso!");
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(this, "Nao foi possivel remover!");
                    }
                }
                catch (SQLException ex)
                {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
                catch (Exception ex)
                {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }

                break;
            }
        }

        if (!encontrado)
            JOptionPane.showMessageDialog(this, "Nao foi possivel encontrar o livro!");
    }//GEN-LAST:event_btn_RemoverActionPerformed

    private void txt_IdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_IdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_IdActionPerformed

    private void btn_CarregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CarregarActionPerformed
        /*GerenciarLivroForm form = new GerenciarLivroForm();
       
        form.setLocationRelativeTo(null);
        form.setVisible(true);
        
        this.setVisible(false);*/
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        
        List<Livro> livros = controller.buscarLivros();

        model.setRowCount(0);
        
        for (Livro livro : livros) {
            model.addRow(new Object[]{
                livro.getId(),
                livro.getTitulo(),
                livro.getGenero(),
                livro.getAutor(),
                livro.getPaginas()
            });
        }
    }//GEN-LAST:event_btn_CarregarActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new GerenciarLivroForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Carregar;
    private javax.swing.JButton btn_Novo;
    private javax.swing.JButton btn_Remover;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txt_Id;
    // End of variables declaration//GEN-END:variables
}
