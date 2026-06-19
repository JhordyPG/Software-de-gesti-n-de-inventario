package view;

import dao.IDaoExtendido;
import dao.IDaoGenerico;
import daoImpl.InsumoDaoImpl;
import daoImpl.InventarioDaoImpl;
import daoImpl.SalidaInsumoDaoImpl;
import daoImpl.UsuarioDaoImpl;
import java.awt.BorderLayout;
import java.awt.Font;
import java.sql.Timestamp;
import java.time.Instant;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import model.Insumo;
import model.SalidaInsumo;

public class FrmSalida extends javax.swing.JFrame {

    private IDaoGenerico<SalidaInsumo> crudDao;
    private DefaultTableModel modelo;
    private Object[] filaDatos;

    public FrmSalida() {
        initComponents();
        this.setExtendedState(MAXIMIZED_BOTH);
        txtIdUsuario.setEditable(false); // Hacer el campo de texto de solo lectura

        filaDatos = new Object[5];
        modelo = new DefaultTableModel();
        crudDao = new SalidaInsumoDaoImpl();

        listar();
        comboInsumo();
    }

    private void limpiarTabla() {
        modelo = (DefaultTableModel) tblSalida.getModel();
        modelo.getDataVector().removeAllElements();
        tblSalida.removeAll();
    }

    private void listar() {

        try {
            limpiarTabla();
            modelo = (DefaultTableModel) tblSalida.getModel();
            InsumoDaoImpl insumoDao = new InsumoDaoImpl();
            UsuarioDaoImpl usuarioDao = new UsuarioDaoImpl();

            for (SalidaInsumo e : crudDao.listar()) {
                filaDatos[0] = e.getIdSalida();
                filaDatos[1] = insumoDao.obtenerNombre(e.getIdInsumo());
                filaDatos[2] = e.getCantidad();
                filaDatos[3] = e.getFechaSalida();
                filaDatos[4] = usuarioDao.obtenerNombre(e.getIdUsuario());
                modelo.addRow(filaDatos);
            }
        } catch (Exception e) {
        }
    }

    private void comboInsumo() {
        IDaoExtendido<Insumo> daoExtendido;
        daoExtendido = new InsumoDaoImpl();
        cboInsumo.addItem("Seleccionar");
        for (Insumo insumo : daoExtendido.listar()) {
            cboInsumo.addItem(insumo.getNombreInsumo());
        }
    }

    private void limpiar() {
        txtCantidad.setText("");
        cboInsumo.setSelectedIndex(0);
        txtCantidad.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblInsumo = new javax.swing.JLabel();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnNuevo = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnAtras = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSalida = new javax.swing.JTable();
        cboInsumo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        btnReporte = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/out-of-stock.png"))); // NOI18N
        jLabel1.setText("Salida de Insumos");

        jLabel4.setFont(new java.awt.Font("Dialog", 3, 12)); // NOI18N
        jLabel4.setText("Ingresar la información correcta para la salida de Insumos");

        lblInsumo.setBackground(new java.awt.Color(0, 0, 0));
        lblInsumo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblInsumo.setText("Insumo");

        lblCantidad.setBackground(new java.awt.Color(0, 0, 0));
        lblCantidad.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblCantidad.setText("Cantidad");

        txtCantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCantidadActionPerformed(evt);
            }
        });

        btnNuevo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/ic_nuevo.png"))); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnRegistrar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/ic_registra.png"))); // NOI18N
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnAtras.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnAtras.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/undo.png"))); // NOI18N
        btnAtras.setText("Atras");
        btnAtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtrasActionPerformed(evt);
            }
        });

        tblSalida.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Salida", "ID Insumo ", "Cantidad ", "Fecha de Salida", "ID usuario "
            }
        ));
        tblSalida.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tblSalidaMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tblSalida);
        if (tblSalida.getColumnModel().getColumnCount() > 0) {
            tblSalida.getColumnModel().getColumn(0).setResizable(false);
            tblSalida.getColumnModel().getColumn(1).setResizable(false);
            tblSalida.getColumnModel().getColumn(4).setResizable(false);
        }

        cboInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboInsumoActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel5.setText("ID usuario ");

        txtIdUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdUsuarioActionPerformed(evt);
            }
        });

        btnReporte.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnReporte.setText("Reporte");
        btnReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(140, 140, 140)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblInsumo)
                                    .addComponent(cboInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(150, 150, 150)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblCantidad)
                                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(150, 150, 150)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(txtIdUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel1)
                            .addComponent(jLabel4)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnReporte, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(103, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel1)
                .addGap(6, 6, 6)
                .addComponent(jLabel4)
                .addGap(71, 71, 71)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCantidad)
                    .addComponent(jLabel5)
                    .addComponent(lblInsumo))
                .addGap(2, 2, 2)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnNuevo)
                        .addGap(20, 20, 20)
                        .addComponent(btnRegistrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAtras))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(115, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1370, 780));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiar();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        this.setVisible(false);
        FrmMenu.getInstancia().setVisible(true); // Mostrar la instancia existente de FrmInventario
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        int cantidad = Integer.parseInt(txtCantidad.getText());

    if (cantidad > 0) {
        IDaoExtendido daoExtendido = new InsumoDaoImpl();
        int idInsumo = daoExtendido.obtenerId(cboInsumo.getSelectedItem().toString());

        // Obtener el stock actual del insumo
        InventarioDaoImpl inventarioDao = new InventarioDaoImpl();
        int stockActual = inventarioDao.obtenerStockPorIdInsumo(idInsumo);

        if (stockActual >= cantidad) {
            if (crudDao.agregar(new SalidaInsumo(Timestamp.from(Instant.now()), cantidad, Integer.parseInt(txtIdUsuario.getText()), idInsumo))) {
                JOptionPane.showMessageDialog(null, "El registro se agregó correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "El registro no se pudo agregar");
            }

            limpiarTabla();
            listar();
        } else {
            JOptionPane.showMessageDialog(null, "Stock insuficiente. Stock actual: " + stockActual);
        }

    } else {
        JOptionPane.showMessageDialog(null, "La cantidad de productos ingresados no es correcta");
    }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void txtCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCantidadActionPerformed

    private void cboInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboInsumoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboInsumoActionPerformed

    private void tblSalidaMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSalidaMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tblSalidaMouseReleased

    private void txtIdUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdUsuarioActionPerformed

    private void btnReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteActionPerformed
        new VentanaReporte().setVisible(true);
    }//GEN-LAST:event_btnReporteActionPerformed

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
            java.util.logging.Logger.getLogger(FrmSalida.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmSalida.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmSalida.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmSalida.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmSalida().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnReporte;
    private javax.swing.JComboBox<String> cboInsumo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblInsumo;
    private javax.swing.JTable tblSalida;
    private javax.swing.JTextField txtCantidad;
    protected static final javax.swing.JTextField txtIdUsuario = new javax.swing.JTextField();
    // End of variables declaration//GEN-END:variables
    class VentanaReporte extends JFrame {

        private JTextArea txtReporte;

        private JButton btnExportar;

        public VentanaReporte() {
            setTitle("Reporte de Almacén");
            setSize(700, 500);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            // Crear JTextArea con scroll
            txtReporte = new JTextArea();
            txtReporte.setEditable(false);
            txtReporte.setFont(new Font("Monospaced", Font.PLAIN, 12));

            JScrollPane scroll = new JScrollPane(txtReporte);
            scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

            btnExportar = new JButton("Exportar a TXT");
            btnExportar.addActionListener(e -> exportarReporte());

            JPanel panelInferior = new JPanel();
            panelInferior.add(btnExportar);

            JButton btnExportarExcel = new JButton("Exportar a Excel");
            btnExportarExcel.addActionListener(e -> exportarComoCSV());
            panelInferior.add(btnExportarExcel);

            // Agregar al panel
            getContentPane().setLayout(new BorderLayout());
            getContentPane().add(scroll, BorderLayout.CENTER);
            getContentPane().add(panelInferior, BorderLayout.SOUTH);
            // IMPORTANTE: generar el reporte DESPUÉS de crear txtReporte
            ReporteCompleto();
        }

        // Método para mostrar texto en el JTextArea
        public void setReporte(String texto) {
            txtReporte.setText(texto);
        }

        public JTextArea getTxtReporte() {
            return txtReporte;
        }

        private void ReporteCompleto() {
            StringBuilder reporte = new StringBuilder();

            // -------------------
            // Tabla Productos
            // -------------------
            reporte.append("📦 Salidas:\n");
            reporte.append(String.format("%-12s %-10s %-10s %-25s %-12s\n",
                    "Id Salida", "Id Insumo", "Cantidad", "Fecha", "Id Usuario"));
            for (int i = 0; i < tblSalida.getRowCount(); i++) {
                String IdSalida = tblSalida.getValueAt(i, 0).toString();
                String IdInsumo = tblSalida.getValueAt(i, 1).toString();
                String cantidad = tblSalida.getValueAt(i, 2).toString();
                String fecha = tblSalida.getValueAt(i, 3).toString();
                String idUsuario = tblSalida.getValueAt(i, 4).toString();
                reporte.append(String.format("%-12s %-10s %-10s %-25s %-12s\n",
                        IdSalida, IdInsumo, cantidad, fecha, idUsuario));
            }
            reporte.append("\n");
            // Mostrar el reporte en el JTextArea
            txtReporte.setText(reporte.toString());
        }

        private void exportarReporte() {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar reporte como...");
            fileChooser.setSelectedFile(new java.io.File("reporte.txt"));

            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                java.io.File fileToSave = fileChooser.getSelectedFile();

                try (java.io.FileWriter writer = new java.io.FileWriter(fileToSave)) {
                    writer.write(txtReporte.getText());
                    JOptionPane.showMessageDialog(this, "Reporte exportado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error al guardar el archivo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        private void exportarComoCSV() {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar como Excel (.csv)");
            fileChooser.setSelectedFile(new java.io.File("reporte.csv"));

            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                java.io.File fileToSave = fileChooser.getSelectedFile();

                try (java.io.FileWriter writer = new java.io.FileWriter(fileToSave)) {
                    // Convertir contenido del JTextArea a CSV
                    String contenido = txtReporte.getText();
                    String csv = contenido.replace("\t", ","); // Reemplaza tabulaciones por comas
                    writer.write(csv);
                    JOptionPane.showMessageDialog(this, "Archivo CSV exportado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error al exportar CSV: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

    }

}
