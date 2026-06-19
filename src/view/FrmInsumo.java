package view;

import dao.IDaoExtendido;
import dao.IDaoGenerico;
import daoImpl.CategoriaDaoImpl;
import daoImpl.InsumoDaoImpl;
import daoImpl.ProveedorDaoImpl;
import daoImpl.UnidadMedidaDaoImpl;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import model.Categoria;
import model.Insumo;
import model.Proveedor;
import model.UnidadMedida;

public class FrmInsumo extends javax.swing.JFrame {

    private int idInsumo;
    private IDaoGenerico<Insumo> crudDao;
    private DefaultTableModel modelo;
    private Object[] filaDatos;

    public FrmInsumo() {
        initComponents();
        this.setExtendedState(MAXIMIZED_BOTH);//Para maximizar.
        txtValorFiltro.setVisible(false);

        filaDatos = new Object[5];
        modelo = new DefaultTableModel();
        crudDao = new InsumoDaoImpl();

        listar();
        comboUnidadMedida();
        comboCategoria();
        comboProveedor();
    }

    private void limpiarTabla() {
        modelo = (DefaultTableModel) tblInsumo.getModel();
        modelo.getDataVector().removeAllElements();
        tblInsumo.removeAll();
    }

    private void listar() {

        try {
            limpiarTabla();
            modelo = (DefaultTableModel) tblInsumo.getModel();
            UnidadMedidaDaoImpl unidadDao = new UnidadMedidaDaoImpl();
        CategoriaDaoImpl categoriaDao = new CategoriaDaoImpl();
        ProveedorDaoImpl proveedorDao = new ProveedorDaoImpl();
            for (Insumo i : crudDao.listar()) {
                filaDatos[0] = i.getIdInsumo();
                filaDatos[1] = i.getNombreInsumo();
filaDatos[2] = unidadDao.obtenerNombre(i.getIdUnidadMedida()); // ✅ Esto muestra el nombre
            filaDatos[3] = categoriaDao.obtenerNombre(i.getIdCategoria());  // nombre categoría
            filaDatos[4] = proveedorDao.obtenerNombre(i.getIdProveedor());  // nombre proveedor
                modelo.addRow(filaDatos);
            }
        } catch (Exception e) {
        }
    }

    private void comboUnidadMedida() {
        IDaoExtendido<UnidadMedida> daoExtendido;
        daoExtendido = new UnidadMedidaDaoImpl();
        cboUnidadMedida.addItem("Seleccionar");
        for (UnidadMedida unidadMedida : daoExtendido.listar()) {
            cboUnidadMedida.addItem(unidadMedida.getNombreUnidadMedida());
        }
    }

    private void comboCategoria() {
        IDaoExtendido<Categoria> crudDaoExtendido = new CategoriaDaoImpl();
        cboCategoria.addItem("Seleccionar");
        for (Categoria categoria : crudDaoExtendido.listar()) {
            cboCategoria.addItem(categoria.getNombreCategoria());
        }
    }

    private void comboProveedor() {
        IDaoExtendido<Proveedor> crudDaoExtendido = new ProveedorDaoImpl();
        cboProveedor.addItem("Seleccionar");
        for (Proveedor proveedor : crudDaoExtendido.listar()) {
            cboProveedor.addItem(proveedor.getNombreProveedor());
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        cboUnidadMedida.setSelectedIndex(0);
        cboCategoria.setSelectedIndex(0);
        cboProveedor.setSelectedIndex(0);
        txtNombre.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblRegistroProductos = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblPrecioUnidad = new javax.swing.JLabel();
        lblCategoria = new javax.swing.JLabel();
        lblUnidadMedida = new javax.swing.JLabel();
        lblIntruccion = new javax.swing.JLabel();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnAtras = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblInsumo = new javax.swing.JTable();
        cboUnidadMedida = new javax.swing.JComboBox<>();
        cboCategoria = new javax.swing.JComboBox<>();
        cboProveedor = new javax.swing.JComboBox<>();
        btnReporte = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        cbxFiltrar = new javax.swing.JComboBox<>();
        txtValorFiltro = new javax.swing.JTextField();
        cboValorFiltro = new javax.swing.JComboBox<>();
        btnMostrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(1300, 800));

        lblRegistroProductos.setBackground(new java.awt.Color(0, 0, 0));
        lblRegistroProductos.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        lblRegistroProductos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/RegistraProducto.png"))); // NOI18N
        lblRegistroProductos.setText("Registro de Insumo");

        lblNombre.setBackground(new java.awt.Color(0, 0, 0));
        lblNombre.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblNombre.setText("Nombre ");

        lblPrecioUnidad.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblPrecioUnidad.setText("Proveedor ");

        lblCategoria.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblCategoria.setText("Categoría");

        lblUnidadMedida.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblUnidadMedida.setText("Unidad de medida");

        lblIntruccion.setFont(new java.awt.Font("Dialog", 3, 12)); // NOI18N
        lblIntruccion.setText("Ingresar la información correcta para los Insumos");

        btnNuevo.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/ic_nuevo.png"))); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnGuardar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/ic_guardar.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnActualizar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/ic_modificar.png"))); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnEliminar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/ic_eliminar.png"))); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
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

        tblInsumo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Insumo ", "Nombre ", "ID unidad de medida", "ID categoría", "ID proveedor "
            }
        ));
        tblInsumo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tblInsumoMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tblInsumo);
        if (tblInsumo.getColumnModel().getColumnCount() > 0) {
            tblInsumo.getColumnModel().getColumn(0).setMinWidth(150);
            tblInsumo.getColumnModel().getColumn(0).setPreferredWidth(150);
            tblInsumo.getColumnModel().getColumn(0).setMaxWidth(150);
            tblInsumo.getColumnModel().getColumn(2).setMinWidth(150);
            tblInsumo.getColumnModel().getColumn(2).setPreferredWidth(150);
            tblInsumo.getColumnModel().getColumn(2).setMaxWidth(150);
            tblInsumo.getColumnModel().getColumn(3).setMinWidth(150);
            tblInsumo.getColumnModel().getColumn(3).setPreferredWidth(150);
            tblInsumo.getColumnModel().getColumn(3).setMaxWidth(150);
            tblInsumo.getColumnModel().getColumn(4).setMinWidth(150);
            tblInsumo.getColumnModel().getColumn(4).setPreferredWidth(150);
            tblInsumo.getColumnModel().getColumn(4).setMaxWidth(150);
        }

        cboUnidadMedida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboUnidadMedidaActionPerformed(evt);
            }
        });

        cboCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboCategoriaActionPerformed(evt);
            }
        });

        cboProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboProveedorActionPerformed(evt);
            }
        });

        btnReporte.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnReporte.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/images/formulario-de-llenado.png"))); // NOI18N
        btnReporte.setText("Reporte");
        btnReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteActionPerformed(evt);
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

        cbxFiltrar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Insumo", "Unidad De Medida", "Categoria", "Proveedor" }));
        cbxFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxFiltrarActionPerformed(evt);
            }
        });

        cboValorFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboValorFiltroActionPerformed(evt);
            }
        });

        btnMostrar.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnMostrar.setText("Mostrar Todo");
        btnMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jLabel8))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(147, 147, 147)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(cboUnidadMedida, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(cboCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(cboProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAtras, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(12, 12, 12)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1091, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(147, 147, 147)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblNombre)
                                .addGap(232, 232, 232)
                                .addComponent(lblUnidadMedida)
                                .addGap(179, 179, 179)
                                .addComponent(lblCategoria)
                                .addGap(225, 225, 225)
                                .addComponent(lblPrecioUnidad))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addGap(147, 147, 147)
                                    .addComponent(lblRegistroProductos)
                                    .addGap(666, 666, 666))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(lblIntruccion)
                                    .addGap(88, 88, 88)
                                    .addComponent(btnBuscar)
                                    .addGap(18, 18, 18)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtValorFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(cbxFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(cboValorFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(btnMostrar))))))))
                .addContainerGap(146, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(lblRegistroProductos)
                .addGap(0, 0, 0)
                .addComponent(jLabel8)
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIntruccion)
                    .addComponent(btnBuscar)
                    .addComponent(cbxFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboValorFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMostrar))
                .addGap(18, 18, 18)
                .addComponent(txtValorFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombre)
                    .addComponent(lblUnidadMedida)
                    .addComponent(lblCategoria)
                    .addComponent(lblPrecioUnidad))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboUnidadMedida, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnNuevo)
                        .addGap(20, 20, 20)
                        .addComponent(btnGuardar)
                        .addGap(20, 20, 20)
                        .addComponent(btnActualizar)
                        .addGap(20, 20, 20)
                        .addComponent(btnEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(btnReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAtras))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 442, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1384, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
           
   IDaoExtendido daoExtendido = new UnidadMedidaDaoImpl();
    int idUnidadMedida = daoExtendido.obtenerId(cboUnidadMedida.getSelectedItem().toString());

    daoExtendido = new CategoriaDaoImpl();
    int idCategoria = daoExtendido.obtenerId(cboCategoria.getSelectedItem().toString());

    daoExtendido = new ProveedorDaoImpl();
    int idProveedor = daoExtendido.obtenerId(cboProveedor.getSelectedItem().toString());

    String nombreInsumo = txtNombre.getText().trim();

    if (nombreInsumo.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Debe ingresar un nombre válido para el insumo.");
        return;
    }
    
    boolean duplicado = false;
    for (Insumo i : crudDao.listar()) {
        if (i.getNombreInsumo().toLowerCase().equals(nombreInsumo.toLowerCase())) {
            duplicado = true;
            break;
        }
    }

    if (!duplicado) {
        
        if (crudDao.agregar(new Insumo(nombreInsumo, idUnidadMedida, idCategoria, idProveedor))) {
            JOptionPane.showMessageDialog(null, "El registro se agregó correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "El registro no se pudo agregar");
        }
    } else {
        JOptionPane.showMessageDialog(null, "Este insumo ya existe con el mismo nombre.");
    }

    limpiarTabla();
    listar();

    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiar();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        IDaoExtendido daoExtendido = new UnidadMedidaDaoImpl();
        int idUnidadMedida = daoExtendido.obtenerId(cboUnidadMedida.getSelectedItem().toString());
        daoExtendido = new CategoriaDaoImpl();
        int idCategoria = daoExtendido.obtenerId(cboCategoria.getSelectedItem().toString());
        daoExtendido = new ProveedorDaoImpl();
        int idProveedor = daoExtendido.obtenerId(cboProveedor.getSelectedItem().toString());

        if (crudDao.actualizar(new Insumo(idInsumo,txtNombre.getText(), idUnidadMedida, idCategoria, idProveedor))) {
            JOptionPane.showMessageDialog(null, "El registro se actualizó corectamente");
        } else {
            JOptionPane.showMessageDialog(null, "El registro no se pudo actualizar");
        }

        limpiarTabla();
        listar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tblInsumo.getSelectedRow();

        if (fila == -1)
            JOptionPane.showMessageDialog(this, "Debe seleccionar una Fila");
        else if (JOptionPane.showConfirmDialog(null, "Desea eliminar el registro", "Eliminar", JOptionPane.YES_NO_OPTION, 3) == 0) {

            if (crudDao.eliminar(new Insumo(idInsumo))) {
                JOptionPane.showMessageDialog(null, "EL Registro fue eliminado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar el registro");
            }

            limpiarTabla();
            listar();
            btnNuevoActionPerformed(evt);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        this.setVisible(false);
        FrmMenu.getInstancia().setVisible(true);
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void tblInsumoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblInsumoMouseReleased
        int fila = tblInsumo.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe Seleccionar una Fila");
        } else {
            idInsumo = Integer.parseInt(tblInsumo.getValueAt(fila, 0).toString());
            txtNombre.setText(tblInsumo.getValueAt(fila, 1).toString());
            IDaoExtendido daoExtendido = new UnidadMedidaDaoImpl();
            cboUnidadMedida.setSelectedItem(daoExtendido.obtenerNombre(Integer.parseInt(tblInsumo.getValueAt(fila, 2).toString())));
            daoExtendido = new CategoriaDaoImpl();
            cboCategoria.setSelectedItem(daoExtendido.obtenerNombre(Integer.parseInt(tblInsumo.getValueAt(fila, 3).toString())));
            daoExtendido = new ProveedorDaoImpl();
            cboProveedor.setSelectedItem(daoExtendido.obtenerNombre(Integer.parseInt(tblInsumo.getValueAt(fila, 4).toString())));
        }
        
    }//GEN-LAST:event_tblInsumoMouseReleased

    private void cboProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboProveedorActionPerformed

    private void cboCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboCategoriaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboCategoriaActionPerformed

    private void cboUnidadMedidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboUnidadMedidaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboUnidadMedidaActionPerformed

    private void btnReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteActionPerformed
       new VentanaReporte().setVisible(true);
    }//GEN-LAST:event_btnReporteActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       String filtro = cbxFiltrar.getSelectedItem().toString();
    
    if (filtro.equals("Seleccionar")) {
        JOptionPane.showMessageDialog(this, "Seleccione un filtro válido.");
        return;
    }

    String valorBuscado = "";
    if (filtro.equals("Insumo")) {
        valorBuscado = txtValorFiltro.getText().trim().toLowerCase();
        if (valorBuscado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor para buscar.");
            return;
        }
    } else {
        if (cboValorFiltro.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un valor para buscar.");
            return;
        }
        valorBuscado = cboValorFiltro.getSelectedItem().toString().toLowerCase();
    }

    int columnaBusqueda;
    switch (filtro) {
        case "Insumo" -> columnaBusqueda = 1;
        case "Unidad De Medida" -> columnaBusqueda = 2;
        case "Categoria" -> columnaBusqueda = 3;
        case "Proveedor" -> columnaBusqueda = 4;
        default -> {
            JOptionPane.showMessageDialog(this, "Filtro no válido.");
            return;
        }
    }

    DefaultTableModel modeloActual = (DefaultTableModel) tblInsumo.getModel();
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

    tblInsumo.setModel(modeloFiltrado);
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void cboValorFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboValorFiltroActionPerformed
    
    }//GEN-LAST:event_cboValorFiltroActionPerformed

    private void cbxFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxFiltrarActionPerformed
    String filtro = cbxFiltrar.getSelectedItem().toString();

    if (filtro.equals("Insumo")) {
        txtValorFiltro.setVisible(true);
        cboValorFiltro.setVisible(false);
    } else {
        txtValorFiltro.setVisible(false);
        cboValorFiltro.setVisible(true);

        cboValorFiltro.removeAllItems();
        if (filtro.equals("Unidad De Medida")) {
            for (UnidadMedida u : new UnidadMedidaDaoImpl().listar()) {
                cboValorFiltro.addItem(u.getNombreUnidadMedida());
            }
        } else if (filtro.equals("Categoria")) {
            for (Categoria c : new CategoriaDaoImpl().listar()) {
                cboValorFiltro.addItem(c.getNombreCategoria());
            }
        } else if (filtro.equals("Proveedor")) {
            for (Proveedor p : new ProveedorDaoImpl().listar()) {
                cboValorFiltro.addItem(p.getNombreProveedor());
            }
        }
    }

    }//GEN-LAST:event_cbxFiltrarActionPerformed

    private void btnMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarActionPerformed
          listar();
        txtValorFiltro.setText("");
        cbxFiltrar.setSelectedIndex(0);
    }//GEN-LAST:event_btnMostrarActionPerformed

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
            java.util.logging.Logger.getLogger(FrmInsumo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmInsumo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmInsumo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmInsumo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmInsumo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnMostrar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnReporte;
    private javax.swing.JComboBox<String> cboCategoria;
    private javax.swing.JComboBox<String> cboProveedor;
    private javax.swing.JComboBox<String> cboUnidadMedida;
    private javax.swing.JComboBox<String> cboValorFiltro;
    private javax.swing.JComboBox<String> cbxFiltrar;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblIntruccion;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecioUnidad;
    private javax.swing.JLabel lblRegistroProductos;
    private javax.swing.JLabel lblUnidadMedida;
    private javax.swing.JTable tblInsumo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtValorFiltro;
    // End of variables declaration//GEN-END:variables
 //==== Ventanas Reporte de Almacen ======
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

        public void setReporte(String texto) {
            txtReporte.setText(texto);
        }

        public JTextArea getTxtReporte() {
            return txtReporte;
        }

        private void ReporteCompleto() {
            StringBuilder reporte = new StringBuilder();

            reporte.append("📦 PRODUCTOS:\n");
            reporte.append(String.format("%-10s %-25s %-12s %-8s %-8s\n",
                    "Id Insumo", "Nombre", "Id Unidad", "Id Categoria", "Id Proveedor"));

            for (int i = 0; i < tblInsumo.getRowCount(); i++) {
                String IdInsumo = tblInsumo.getValueAt(i, 0).toString();
                String nombre = tblInsumo.getValueAt(i, 1).toString();
                String idUnidad = tblInsumo.getValueAt(i, 2).toString();
                String idCategoria = tblInsumo.getValueAt(i, 3).toString();
                String idProveedor = tblInsumo.getValueAt(i, 4).toString();

                reporte.append(String.format("%-10s %-25s %-15s %-8s %-8s\n",
                        IdInsumo, nombre, idUnidad, idCategoria, idProveedor));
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
