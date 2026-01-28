package ventana;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.Date;
import javax.swing.DefaultComboBoxModel;
import otras.Categorias;

public class adminproductos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(adminproductos.class.getName());
    public boolean estado = false; //variable que controla si esta listo para actualizar o eliminar

    protected final void llenar_combo_categorias() {
        //DefaultComboBoxModel<Categorias> modelo2 = new DefaultComboBoxModel<>();
        DefaultComboBoxModel<Categorias> modelo = new DefaultComboBoxModel<>();
        String sql = "select id_categoria, nombre_categoria from categorias";

        try (Connection bd = conexiones.Conexiones.conectar(); PreparedStatement declaracion = bd.prepareStatement(sql); ResultSet resultado = declaracion.executeQuery()) {

            while (resultado.next()) {
                Categorias c = new Categorias(resultado.getInt("id_categoria"), resultado.getString("nombre_categoria"));
                modelo.addElement(c);
            }
            cbxcategoria.setModel(modelo);

        } catch (SQLException e) {
            System.out.println(e);
            JOptionPane.showMessageDialog(this, "Error inesperado al momento de cargar la categoría", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public adminproductos() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/icono.png"));
        setIconImage(icono);
        txtid_producto.requestFocus();
        llenar_combo_categorias();
        cbxcategoria.setSelectedIndex(-1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbl_fecha = new javax.swing.JLabel();
        lbl_categoria = new javax.swing.JLabel();
        lblexistencia = new javax.swing.JLabel();
        lbl_id_producto = new javax.swing.JLabel();
        l_titulo = new javax.swing.JLabel();
        lbl_nombre = new javax.swing.JLabel();
        lbl_telefono = new javax.swing.JLabel();
        lbl_descripcion = new javax.swing.JLabel();
        cbxcategoria = new javax.swing.JComboBox<>();
        txtfecha = new javax.swing.JTextField();
        txtexistencia = new javax.swing.JTextField();
        txtprecio = new javax.swing.JTextField();
        txtid_producto = new javax.swing.JTextField();
        txtnombre = new javax.swing.JTextField();
        txtdescripcion = new javax.swing.JTextField();
        btncancelar = new javax.swing.JButton();
        btnvolver = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btninsertar = new javax.swing.JButton();
        btnbuscar = new javax.swing.JButton();
        btn_actualizar = new javax.swing.JButton();
        l_fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Actualizar Clientes");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_fecha.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_fecha.setForeground(new java.awt.Color(0, 102, 102));
        lbl_fecha.setText("Fecha/Ingreso:");
        getContentPane().add(lbl_fecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 220, -1, -1));

        lbl_categoria.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_categoria.setForeground(new java.awt.Color(0, 102, 102));
        lbl_categoria.setText("Categoria:");
        getContentPane().add(lbl_categoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, -1));

        lblexistencia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblexistencia.setForeground(new java.awt.Color(0, 102, 102));
        lblexistencia.setText("Existencia:");
        getContentPane().add(lblexistencia, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 220, -1, -1));

        lbl_id_producto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_id_producto.setForeground(new java.awt.Color(0, 102, 102));
        lbl_id_producto.setText("ID:");
        getContentPane().add(lbl_id_producto, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 100, -1, -1));

        l_titulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        l_titulo.setForeground(new java.awt.Color(0, 102, 102));
        l_titulo.setText("Administrar Productos");
        getContentPane().add(l_titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 30, -1, -1));

        lbl_nombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_nombre.setForeground(new java.awt.Color(0, 102, 102));
        lbl_nombre.setText("Nombre:");
        getContentPane().add(lbl_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));

        lbl_telefono.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_telefono.setForeground(new java.awt.Color(0, 102, 102));
        lbl_telefono.setText("Precio:");
        getContentPane().add(lbl_telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 220, -1, -1));

        lbl_descripcion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_descripcion.setForeground(new java.awt.Color(0, 102, 102));
        lbl_descripcion.setText("Descripción:");
        getContentPane().add(lbl_descripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, -1, -1));

        cbxcategoria.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cbxcategoria.setForeground(new java.awt.Color(0, 102, 102));
        getContentPane().add(cbxcategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 260, 470, -1));

        txtfecha.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtfecha.setForeground(new java.awt.Color(0, 102, 102));
        txtfecha.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtfechaKeyTyped(evt);
            }
        });
        getContentPane().add(txtfecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 220, 130, -1));

        txtexistencia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtexistencia.setForeground(new java.awt.Color(0, 102, 102));
        txtexistencia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtexistenciaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtexistenciaKeyTyped(evt);
            }
        });
        getContentPane().add(txtexistencia, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 220, 70, -1));

        txtprecio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtprecio.setForeground(new java.awt.Color(0, 102, 102));
        txtprecio.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtprecioKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtprecioKeyTyped(evt);
            }
        });
        getContentPane().add(txtprecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 70, -1));

        txtid_producto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtid_producto.setForeground(new java.awt.Color(0, 102, 102));
        txtid_producto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtid_productoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtid_productoKeyTyped(evt);
            }
        });
        getContentPane().add(txtid_producto, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 100, 60, -1));

        txtnombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtnombre.setForeground(new java.awt.Color(0, 102, 102));
        txtnombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtnombreKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtnombreKeyTyped(evt);
            }
        });
        getContentPane().add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 470, -1));

        txtdescripcion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtdescripcion.setForeground(new java.awt.Color(0, 102, 102));
        txtdescripcion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtdescripcionKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtdescripcionKeyTyped(evt);
            }
        });
        getContentPane().add(txtdescripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, 470, -1));

        btncancelar.setBackground(new java.awt.Color(0, 102, 102));
        btncancelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btncancelar.setForeground(new java.awt.Color(255, 255, 255));
        btncancelar.setText("Cancelar");
        btncancelar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btncancelar.addActionListener(this::btncancelarActionPerformed);
        getContentPane().add(btncancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 330, 100, 60));

        btnvolver.setBackground(new java.awt.Color(0, 102, 102));
        btnvolver.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnvolver.setForeground(new java.awt.Color(255, 255, 255));
        btnvolver.setText("Volver");
        btnvolver.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnvolver.addActionListener(this::btnvolverActionPerformed);
        getContentPane().add(btnvolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 330, 100, 60));

        btneliminar.setBackground(new java.awt.Color(0, 102, 102));
        btneliminar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btneliminar.setForeground(new java.awt.Color(255, 255, 255));
        btneliminar.setText("Eliminar");
        btneliminar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btneliminar.addActionListener(this::btneliminarActionPerformed);
        getContentPane().add(btneliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 330, 100, 60));

        btninsertar.setBackground(new java.awt.Color(0, 102, 102));
        btninsertar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btninsertar.setForeground(new java.awt.Color(255, 255, 255));
        btninsertar.setText("Insertar");
        btninsertar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btninsertar.addActionListener(this::btninsertarActionPerformed);
        getContentPane().add(btninsertar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, 100, 60));

        btnbuscar.setBackground(new java.awt.Color(0, 102, 102));
        btnbuscar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnbuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnbuscar.setText("Buscar");
        btnbuscar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnbuscar.addActionListener(this::btnbuscarActionPerformed);
        getContentPane().add(btnbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 70, 30));

        btn_actualizar.setBackground(new java.awt.Color(0, 102, 102));
        btn_actualizar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_actualizar.setForeground(new java.awt.Color(255, 255, 255));
        btn_actualizar.setText("Actualizar");
        btn_actualizar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btn_actualizar.addActionListener(this::btn_actualizarActionPerformed);
        getContentPane().add(btn_actualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 330, 100, 60));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondoAdmin_Productos.jpg"))); // NOI18N
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 600, 410));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtnombreKeyTyped
        char letra = evt.getKeyChar();
        if (!Character.isLetter(letra) && letra != ' ') {
            evt.consume();
        }

    }//GEN-LAST:event_txtnombreKeyTyped

    private void txtnombreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtnombreKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (txtnombre.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor inserte un nombre", "Error de escritura", JOptionPane.INFORMATION_MESSAGE);
                txtnombre.requestFocus();
            } else {
                txtdescripcion.requestFocus();
            }

        }


    }//GEN-LAST:event_txtnombreKeyPressed

    private void txtdescripcionKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtdescripcionKeyTyped
        /*  char letra = evt.getKeyChar(); 
            if (!Character.isLetter(letra) && letra != ' ')evt.consume();*/
    }//GEN-LAST:event_txtdescripcionKeyTyped

    private void txtdescripcionKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtdescripcionKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (txtdescripcion.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La dirección es obligatoria. Por favor ingrésala para continuar.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
                txtdescripcion.requestFocus();
            } else {
                txtprecio.requestFocus();
            }
        }
    }//GEN-LAST:event_txtdescripcionKeyPressed

    private void btn_actualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_actualizarActionPerformed
        if (estado == true) {

            if (!esFechaValida(txtfecha.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Error en formato de fecha", "Error", JOptionPane.ERROR_MESSAGE);
                txtfecha.setText("");
                txtfecha.requestFocus();
                return;
            }

            if (txtid_producto.getText().trim().isEmpty() || txtnombre.getText().trim().isEmpty() || txtdescripcion.getText().trim().isEmpty() || txtprecio.getText().trim().isEmpty() || txtexistencia.getText().trim().isEmpty() || cbxcategoria.getSelectedIndex() == -1) {
                JOptionPane.showMessageDialog(this, "Error todos los campos son requeridos, por favor ingrese datos", "Campos requeridos", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int vid_producto = Integer.parseInt(txtid_producto.getText().trim());
                String vnombre = txtnombre.getText().trim();
                String vdescripcion = txtdescripcion.getText().trim();
                double vprecio = Double.parseDouble(txtprecio.getText().trim());
                int vexistencia = Integer.parseInt(txtexistencia.getText().trim());

                DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate vfechaingreso = LocalDate.parse(txtfecha.getText().trim(), formato);

                Categorias c = (Categorias) cbxcategoria.getSelectedItem();
                int idcategoria = c.getId();

                String sql = "update productos set nombre=?, descripcion=?, precio=?, existencia=?, id_categoria=?, fecha_ingreso=? where id_producto=?";
                Connection bd = conexiones.Conexiones.conectar();
                PreparedStatement declaracion = bd.prepareStatement(sql);
                declaracion.setString(1, vnombre);
                declaracion.setString(2, vdescripcion);
                declaracion.setDouble(3, vprecio);
                declaracion.setInt(4, vexistencia);
                declaracion.setInt(5, idcategoria);
                declaracion.setDate(6, Date.valueOf(vfechaingreso));
                declaracion.setInt(7, vid_producto);
                int resultado = declaracion.executeUpdate();
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(this, "Sus datos han sido actualizados", "Proceso completado", JOptionPane.INFORMATION_MESSAGE);
                    txtid_producto.setText("");
                    txtnombre.setText("");
                    txtdescripcion.setText("");
                    txtprecio.setText("");
                    txtexistencia.setText("");
                    txtfecha.setText("");
                    cbxcategoria.setSelectedIndex(-1);
                    txtnombre.requestFocus();
                    estado = false;
                }

            } catch (SQLException e) {
                //System.out.println(e);
                estado = false;
                JOptionPane.showMessageDialog(this, "Error inesperado al momento de actualizar", "Error inesperado", JOptionPane.ERROR_MESSAGE);

            }
        } else {
            JOptionPane.showMessageDialog(this, "Debe buscar el registro para poder actualizarlo", "Busqueda necesaria", JOptionPane.INFORMATION_MESSAGE);
        }

    }//GEN-LAST:event_btn_actualizarActionPerformed

    private void txtid_productoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtid_productoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (txtid_producto.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese el id del cliente que desea actualizar", "Información", JOptionPane.WARNING_MESSAGE);
                txtid_producto.requestFocus();
            } else {
                btnbuscar.requestFocus();
            }
        }
    }//GEN-LAST:event_txtid_productoKeyPressed

    private void txtid_productoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtid_productoKeyTyped
        char letra = evt.getKeyChar();
        if (!Character.isDigit(letra))
            evt.consume();
    }//GEN-LAST:event_txtid_productoKeyTyped

    private void btnbuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarActionPerformed
        String vid = txtid_producto.getText().trim();

        if (vid.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese un id para buscar", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            txtid_producto.requestFocus();
        } else {
            Connection bd = conexiones.Conexiones.conectar();
            String sql = "select p.id_producto, p.nombre, p.descripcion, p.precio, p.existencia, c.id_categoria, p.fecha_ingreso from productos p INNER JOIN categorias c on p.id_categoria=c.id_categoria where p.id_producto= ?";

            try {
                PreparedStatement declaracion = bd.prepareStatement(sql);
                declaracion.setString(1, vid);
                ResultSet resultado = declaracion.executeQuery();
                if (resultado.next()) {
                    txtnombre.setText(resultado.getString("nombre"));
                    txtdescripcion.setText(resultado.getString("descripcion"));
                    txtprecio.setText(resultado.getString("precio"));
                    txtexistencia.setText(resultado.getString("existencia"));
                    txtfecha.setText(resultado.getString("fecha_ingreso"));
                    int idCategoriaBD = resultado.getInt("id_categoria");
                    // System.out.println("Id recien salido de la BD: " + idCategoriaBD);
                    // Selecciona el item correcto en el combo
                    for (int i = 0; i < cbxcategoria.getItemCount(); i++) {
                        Categorias c = cbxcategoria.getItemAt(i);
                        // System.out.println("id clase: " + c.getId());
                        // System.out.println("id BD: " + idCategoriaBD);
                        if (c.getId() == idCategoriaBD) {
                            cbxcategoria.setSelectedIndex(i);
                            estado = true;
                            break;
                        }
                    }

                } else {
                    JOptionPane.showMessageDialog(this, "No existe ese producto con ese id", "Dato no encontrado", JOptionPane.INFORMATION_MESSAGE);
                    txtnombre.setText("");
                    txtdescripcion.setText("");
                    txtprecio.setText("");
                    txtexistencia.setText("");
                    txtfecha.setText("");
                    cbxcategoria.setSelectedIndex(-1);
                    txtid_producto.requestFocus();
                    estado = false;
                }

            } catch (SQLException e) {
                //System.out.println(e);
                estado = false;
                JOptionPane.showMessageDialog(this, "Se ha producido un error inesperado", "Error", JOptionPane.ERROR_MESSAGE);

            }

        }


    }//GEN-LAST:event_btnbuscarActionPerformed

    private void txtprecioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtprecioKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtprecioKeyPressed

    private void txtprecioKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtprecioKeyTyped
        char letra = evt.getKeyChar();
        if (!Character.isDigit(letra)) {
            evt.consume();
        }

    }//GEN-LAST:event_txtprecioKeyTyped

    private void txtexistenciaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtexistenciaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtexistenciaKeyPressed

    private void txtexistenciaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtexistenciaKeyTyped
        char letra = evt.getKeyChar();
        if (!Character.isDigit(letra)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtexistenciaKeyTyped

    public boolean esFechaValida(String fecha) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false); // MUY IMPORTANTE

        try {
            sdf.parse(fecha);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }


    private void txtfechaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtfechaKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtfechaKeyTyped


    private void btninsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btninsertarActionPerformed
        if (estado == false) {

            if (!esFechaValida(txtfecha.getText())) {
                JOptionPane.showMessageDialog(this, "Error de fecha, por favor ingrese una fecha valida", "Error de formato", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String vnombre = txtnombre.getText().trim();

            String vdescripcion = txtdescripcion.getText().trim();

            double vprecio = Double.parseDouble(txtprecio.getText().trim());

            int vexistencia = Integer.parseInt(txtexistencia.getText().trim());

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate vfechaingreso = LocalDate.parse(txtfecha.getText().trim(), formato);

            Categorias c = (Categorias) cbxcategoria.getSelectedItem();
            int idcategoria = c.getId();

            try {
                Connection bd = conexiones.Conexiones.conectar();
                String SQL = "INSERT INTO productos(nombre, descripcion, precio, existencia, id_categoria, fecha_ingreso) values (?,?,?,?,?,?)";
                PreparedStatement declaracion = bd.prepareStatement(SQL);
                declaracion.setString(1, vnombre);
                declaracion.setString(2, vdescripcion);
                declaracion.setDouble(3, vprecio);
                declaracion.setInt(4, vexistencia);
                declaracion.setInt(5, idcategoria);
                declaracion.setDate(6, Date.valueOf(vfechaingreso));
                int resultado = declaracion.executeUpdate();
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(this, "Sus datos han sido guardados exitosamente", "Datos guardados", JOptionPane.INFORMATION_MESSAGE);
                    txtid_producto.setText("");
                    txtnombre.setText("");
                    txtdescripcion.setText("");
                    txtprecio.setText("");
                    txtexistencia.setText("");
                    txtfecha.setText("");
                    cbxcategoria.setSelectedIndex(-1);
                    txtnombre.requestFocus();
                    estado = false;
                }

            } catch (SQLException e) {
                //System.out.println(e);
                estado = false;
                JOptionPane.showMessageDialog(this, "Error inesperado, no se han podido guardar sus datos", "Erro de guardado", JOptionPane.ERROR_MESSAGE);
            }

        } else {
            JOptionPane.showMessageDialog(this, "Usted esta en el proceso de actualización o eliminación", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btninsertarActionPerformed

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
        if (estado == true) {

            if (!txtid_producto.getText().trim().isEmpty()) {

                int vid_producto = Integer.parseInt(txtid_producto.getText().trim());

                var repuesta = JOptionPane.showConfirmDialog(this, "¿Esta seguro que desea eliminar el registro " + vid_producto, "Confirmación", JOptionPane.YES_NO_OPTION);

                if (repuesta == JOptionPane.YES_OPTION) {
                    String sql = "delete from productos where id_producto=?";
                    Connection bd = conexiones.Conexiones.conectar();
                    try {
                        PreparedStatement declaracion = bd.prepareStatement(sql);
                        declaracion.setInt(1, vid_producto);
                        int resultado = declaracion.executeUpdate();
                        if (resultado > 0) {
                            JOptionPane.showMessageDialog(this, "Su dato fue eliminado sastifactoriamente", "Eliminación completa", JOptionPane.INFORMATION_MESSAGE);
                            estado = false;
                            txtid_producto.setText("");
                            txtnombre.setText("");
                            txtdescripcion.setText("");
                            txtprecio.setText("");
                            txtexistencia.setText("");
                            txtfecha.setText("");
                            cbxcategoria.setSelectedIndex(-1);
                            txtid_producto.requestFocus();
                        } else {
                            JOptionPane.showMessageDialog(this, "No existe ningún registro con el id seleccionado", "Dato no encontrado", JOptionPane.ERROR_MESSAGE);
                        }
                        estado = false;

                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(this, "Se ha producido un error inesperado", "Error", JOptionPane.ERROR_MESSAGE);
                        estado = false;
                    }
                }

            } else {
                JOptionPane.showMessageDialog(this, "Debe de ingresar un id_producto o realice la busqueda", "Campo requerido", JOptionPane.ERROR_MESSAGE);
            }

        } else
            JOptionPane.showMessageDialog(this, "Por favor, debe de buscar primero el producto a elminar", "Busqueda necesaria", JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_btneliminarActionPerformed

    private void btnvolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnvolverActionPerformed
        new VentaProductos().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnvolverActionPerformed

    private void btncancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelarActionPerformed
        txtid_producto.setText("");
        txtnombre.setText("");
        txtdescripcion.setText("");
        txtprecio.setText("");
        txtexistencia.setText("");
        txtfecha.setText("");
        cbxcategoria.setSelectedIndex(-1);
        estado = false;
    }//GEN-LAST:event_btncancelarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new adminproductos().setVisible(true));

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_actualizar;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btncancelar;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btninsertar;
    private javax.swing.JButton btnvolver;
    private javax.swing.JComboBox<Categorias> cbxcategoria;
    private javax.swing.JLabel l_fondo;
    private javax.swing.JLabel l_titulo;
    private javax.swing.JLabel lbl_categoria;
    private javax.swing.JLabel lbl_descripcion;
    private javax.swing.JLabel lbl_fecha;
    private javax.swing.JLabel lbl_id_producto;
    private javax.swing.JLabel lbl_nombre;
    private javax.swing.JLabel lbl_telefono;
    private javax.swing.JLabel lblexistencia;
    private javax.swing.JTextField txtdescripcion;
    private javax.swing.JTextField txtexistencia;
    private javax.swing.JTextField txtfecha;
    private javax.swing.JTextField txtid_producto;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txtprecio;
    // End of variables declaration//GEN-END:variables
}
