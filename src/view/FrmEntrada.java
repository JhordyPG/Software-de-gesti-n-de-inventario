package view;

import dao.IDaoExtendido;
import dao.IDaoGenerico;
import daoImpl.EntradaInsumoDaoImpl;
import daoImpl.InsumoDaoImpl;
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
import model.EntradaInsumo;
import model.Insumo;

public class FrmEntrada extends javax.swing.JFrame {

    private IDaoGenerico<EntradaInsumo> crudDao;
    private DefaultTableModel modelo;
    private Object[] filaDatos;

    public FrmEntrada() {
        initComponents();
        this.setExtendedState(MAXIMIZED_BOTH);
        txtIdUsuario.setEditable(false); 

        filaDatos = new Object[7];
        modelo = new DefaultTableModel();
        crudDao = new EntradaInsumoDaoImpl();
        listar();
        comboInsumo();
    }

    private void limpiarTabla() {
        modelo = (DefaultTableModel) tblEntrada.getModel();
        modelo.getDataVector().removeAllElements();
        tblEntrada.removeAll();
    }

    private void listar() {
        try {
            limpiarTabla();
            modelo = (DefaultTableModel) tblEntrada.getModel();
            InsumoDaoImpl insumoDao = new InsumoDaoImpl();
            UsuarioDaoImpl usuarioDao = new UsuarioDaoImpl();
            for (EntradaInsumo e : crudDao.listar()) {
                filaDatos[0] = e.getIdEntrada();
                filaDatos[1] = insumoDao.obtenerNombre(e.getIdInsumo());
                filaDatos[2] = e.getCantidad();
                filaDatos[3] = e.getNumeroFactura();
                filaDatos[4] = e.getImporte();
                filaDatos[5] = e.getFechaEntrada();
                filaDatos[6] = usuarioDao.obtenerNombre(e.getIdUsuario());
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
        txtNumeroFactura.setText("");
        txtCantidad.setText("");
        txtImporte.setText("");
        cboInsumo.setSelectedIndex(0);
        txtNumeroFactura.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblProducto = new javax.swing.JLabel();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnNuevo = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnAtras = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txtNumeroFactura = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtImporte = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEntrada = new javax.swing.JTable();
        cboInsumo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        btnRegistrar1 = new javax.swing.JButton();
        txtBuscar = new javax.swing.JTextField();
        cboFiltro = new javax.swing.JComboBox<>();
        btnBuscar = new javax.swing.JButton();
        btnMostrarTodo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/inventory-management.png"))); // NOI18N
        jLabel1.setText("Entrada de Insumos");

        jLabel4.setFont(new java.awt.Font("Dialog", 3, 12)); // NOI18N
        jLabel4.setText("Ingresar la información correcta para la entrada de Insumos");

        lblProducto.setBackground(new java.awt.Color(0, 0, 0));
        lblProducto.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblProducto.setText("Insumo");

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

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel2.setText("Número de Factura ");

        txtNumeroFactura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNumeroFacturaActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel3.setText("Importe");

        tblEntrada.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Entrada", "ID Insumo", "Cantidad ", "Número de Factura ", "Importe", "Fecha de entrada", "ID usuario"
            }
        ));
        tblEntrada.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tblEntradaMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tblEntrada);
        if (tblEntrada.getColumnModel().getColumnCount() > 0) {
            tblEntrada.getColumnModel().getColumn(0).setMinWidth(80);
            tblEntrada.getColumnModel().getColumn(0).setPreferredWidth(80);
            tblEntrada.getColumnModel().getColumn(0).setMaxWidth(80);
            tblEntrada.getColumnModel().getColumn(1).setMinWidth(80);
            tblEntrada.getColumnModel().getColumn(1).setPreferredWidth(80);
            tblEntrada.getColumnModel().getColumn(1).setMaxWidth(80);
            tblEntrada.getColumnModel().getColumn(6).setMinWidth(80);
            tblEntrada.getColumnModel().getColumn(6).setPreferredWidth(80);
            tblEntrada.getColumnModel().getColumn(6).setMaxWidth(80);
        }

        cboInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboInsumoActionPerformed(evt);
            }
        });

        txtIdUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdUsuarioActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        jLabel5.setText("ID usuario ");

        btnRegistrar1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnRegistrar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/formulario-de-llenado.png"))); // NOI18N
        btnRegistrar1.setText("Reporte");
        btnRegistrar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrar1ActionPerformed(evt);
            }
        });

        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });

        cboFiltro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Insumo", "Factura", "Importe", "Usuario", "Fecha" }));
        cboFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboFiltroActionPerformed(evt);
            }
        });

        btnBuscar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/lupa.png"))); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnMostrarTodo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnMostrarTodo.setText("Mostrar Todo");
        btnMostrarTodo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarTodoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAtras, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRegistrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRegistrar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnMostrarTodo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(140, 140, 140)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(109, 109, 109)
                                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(cboFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnBuscar))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblProducto)
                                    .addComponent(cboInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(80, 80, 80)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblCantidad)
                                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(80, 80, 80)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(txtNumeroFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(100, 100, 100)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtImporte, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3))
                                .addGap(100, 100, 100)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(txtIdUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(100, 100, 100))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel1)
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar))
                .addGap(77, 77, 77)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblProducto)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(lblCantidad))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel5)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(cboInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtNumeroFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtIdUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnNuevo)
                                .addGap(15, 15, 15)
                                .addComponent(btnRegistrar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnRegistrar1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnMostrarTodo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnAtras))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtImporte, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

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
        
        try {
            String factura = txtNumeroFactura.getText().trim();
            String importeTexto = txtImporte.getText().trim();
            String cantidadTexto = txtCantidad.getText().trim();

            // Validar formato de factura F000-000000
            if (!factura.matches("(?i)^F\\d{3}-\\d{6}$")) {
                JOptionPane.showMessageDialog(null, "El número de factura debe tener el formato F000-000000.");
                return;
            }

            int cantidad = Integer.parseInt(cantidadTexto);
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor que cero.");
                return;
            }

            float importe = Float.parseFloat(importeTexto);
            if (importe <= 0) {
                JOptionPane.showMessageDialog(null, "El importe debe ser mayor que cero.");
                return;
            }

            int idUsuario = Integer.parseInt(txtIdUsuario.getText().trim());

            IDaoExtendido daoExtendido = new InsumoDaoImpl();
            int idInsumo = daoExtendido.obtenerId(cboInsumo.getSelectedItem().toString());

            EntradaInsumo entrada = new EntradaInsumo(factura,Timestamp.from(Instant.now()),
                    cantidad,
                    importe,
                    idUsuario,
                    idInsumo
            );

            if (crudDao.agregar(entrada)) {
                JOptionPane.showMessageDialog(null, "El registro se agregó correctamente.");
                limpiarTabla();
                listar();
            } else {
                JOptionPane.showMessageDialog(null, "El registro no se pudo agregar.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Debe ingresar valores numéricos válidos para cantidad e importe.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void txtCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCantidadActionPerformed

    private void txtNumeroFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNumeroFacturaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumeroFacturaActionPerformed

    private void tblEntradaMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEntradaMouseReleased

    }//GEN-LAST:event_tblEntradaMouseReleased

    private void txtIdUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdUsuarioActionPerformed

    private void cboInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboInsumoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboInsumoActionPerformed

    private void btnRegistrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrar1ActionPerformed
        new VentanaReporte().setVisible(true);
    }//GEN-LAST:event_btnRegistrar1ActionPerformed

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarActionPerformed

    private void cboFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboFiltroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboFiltroActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
           String filtro = cboFiltro.getSelectedItem().toString();
    String valorBuscado = txtBuscar.getText().trim().toLowerCase();

    if (valorBuscado.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingrese un valor para buscar.");
        return;
    }

    int columnaBusqueda = switch (filtro) {
        case "Insumo" -> 1;
        case "Factura" -> 3;
        case "Importe" -> 4;
        case "Usuario" -> 6;
        case "Fecha" -> 5;
        default -> -1;
    };

    if (columnaBusqueda == -1) {
        JOptionPane.showMessageDialog(this, "Filtro no válido.");
        return;
    }

    DefaultTableModel modeloActual = (DefaultTableModel) tblEntrada.getModel();
    DefaultTableModel modeloFiltrado = new DefaultTableModel();

    for (int i = 0; i < modeloActual.getColumnCount(); i++) {
        modeloFiltrado.addColumn(modeloActual.getColumnName(i));
    }
    for (int i = 0; i < modeloActual.getRowCount(); i++) {
        Object valorCelda = modeloActual.getValueAt(i, columnaBusqueda);
        if (valorCelda != null && valorCelda.toString().toLowerCase().contains(valorBuscado)) {
            Object[] fila = new Object[modeloActual.getColumnCount()];
            for (int j = 0; j < modeloActual.getColumnCount(); j++) {
                fila[j] = modeloActual.getValueAt(i, j);
            }
            modeloFiltrado.addRow(fila);
        }
    }

    tblEntrada.setModel(modeloFiltrado);
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnMostrarTodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarTodoActionPerformed
        listar();
        txtBuscar.setText("");
        cboFiltro.setSelectedIndex(0);
    }//GEN-LAST:event_btnMostrarTodoActionPerformed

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
            java.util.logging.Logger.getLogger(FrmEntrada.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmEntrada.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmEntrada.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmEntrada.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmEntrada().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnMostrarTodo;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnRegistrar1;
    private javax.swing.JComboBox<String> cboFiltro;
    private javax.swing.JComboBox<String> cboInsumo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblProducto;
    private javax.swing.JTable tblEntrada;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCantidad;
    protected static final javax.swing.JTextField txtIdUsuario = new javax.swing.JTextField();
    private javax.swing.JTextField txtImporte;
    private javax.swing.JTextField txtNumeroFactura;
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

            reporte.append("📦 Entrada:\n");
            reporte.append(String.format("%-12s %-10s %-10s %-15s %-10s %-23s %-10s\n",
                    "Id Entrada", "Id Insumo", "Cantidad", "Factura", "Importe", "Fecha", "Id Usuario"));
            for (int i = 0; i < tblEntrada.getRowCount(); i++) {
                String IdEntrada = tblEntrada.getValueAt(i, 0).toString();
                String IdInsumo = tblEntrada.getValueAt(i, 1).toString();
                String cantidad = tblEntrada.getValueAt(i, 2).toString();
                String factura = tblEntrada.getValueAt(i, 3).toString();
                String importe = tblEntrada.getValueAt(i, 4).toString();
                String fecha = tblEntrada.getValueAt(i, 5).toString();
                String idUsuario = tblEntrada.getValueAt(i, 6).toString();
                reporte.append(String.format("%-12s %-10s %-10s %-15s %-10s %-23s %-10s\n",
                        IdEntrada, IdInsumo, cantidad, factura, importe, fecha, idUsuario));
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
                    String contenido = txtReporte.getText();
                    String csv = contenido.replace("\t", ",");
                    writer.write(csv);
                    JOptionPane.showMessageDialog(this, "Archivo CSV exportado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error al exportar CSV: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

    }

}
