package ventana;

import com.mysql.cj.protocol.Resultset;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet; 


public class Actualizar_clientes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Actualizar_clientes.class.getName());

    public Actualizar_clientes() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/icono.png")); 
        setIconImage(icono);
        txtid_cliente.requestFocus();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbl_id_cliente = new javax.swing.JLabel();
        l_titulo = new javax.swing.JLabel();
        lbl_nombre = new javax.swing.JLabel();
        lbl_telefono = new javax.swing.JLabel();
        lbl_direccion = new javax.swing.JLabel();
        txtid_cliente = new javax.swing.JTextField();
        txtnombre = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        txttelefono = new javax.swing.JFormattedTextField();
        btnbuscar = new javax.swing.JButton();
        btn_cancelar = new javax.swing.JButton();
        btn_actualizar = new javax.swing.JButton();
        l_fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Actualizar Clientes");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_id_cliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_id_cliente.setForeground(new java.awt.Color(0, 102, 102));
        lbl_id_cliente.setText("Id del Cliente:");
        getContentPane().add(lbl_id_cliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, -1, -1));

        l_titulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        l_titulo.setForeground(new java.awt.Color(0, 102, 102));
        l_titulo.setText("Actualizar Cliente");
        getContentPane().add(l_titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 20, -1, -1));

        lbl_nombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_nombre.setForeground(new java.awt.Color(0, 102, 102));
        lbl_nombre.setText("Nombre:");
        getContentPane().add(lbl_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));

        lbl_telefono.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_telefono.setForeground(new java.awt.Color(0, 102, 102));
        lbl_telefono.setText("Telefono:");
        getContentPane().add(lbl_telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, -1, -1));

        lbl_direccion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_direccion.setForeground(new java.awt.Color(0, 102, 102));
        lbl_direccion.setText("Dirección:");
        getContentPane().add(lbl_direccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, -1, -1));

        txtid_cliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtid_cliente.setForeground(new java.awt.Color(0, 102, 102));
        txtid_cliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtid_clienteKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtid_clienteKeyTyped(evt);
            }
        });
        getContentPane().add(txtid_cliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 100, 60, -1));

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
        getContentPane().add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 340, -1));

        txtdireccion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtdireccion.setForeground(new java.awt.Color(0, 102, 102));
        txtdireccion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtdireccionKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtdireccionKeyTyped(evt);
            }
        });
        getContentPane().add(txtdireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 190, 330, -1));

        txttelefono.setForeground(new java.awt.Color(0, 102, 102));
        try {
            txttelefono.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####-####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        txttelefono.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txttelefono.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txttelefonoKeyPressed(evt);
            }
        });
        getContentPane().add(txttelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, 100, -1));

        btnbuscar.setBackground(new java.awt.Color(0, 102, 102));
        btnbuscar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnbuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnbuscar.setText("Buscar");
        btnbuscar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnbuscar.addActionListener(this::btnbuscarActionPerformed);
        getContentPane().add(btnbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(212, 95, 70, 30));

        btn_cancelar.setBackground(new java.awt.Color(0, 102, 102));
        btn_cancelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_cancelar.setForeground(new java.awt.Color(255, 255, 255));
        btn_cancelar.setText("Cancelar");
        btn_cancelar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btn_cancelar.addActionListener(this::btn_cancelarActionPerformed);
        getContentPane().add(btn_cancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 290, 120, 60));

        btn_actualizar.setBackground(new java.awt.Color(0, 102, 102));
        btn_actualizar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_actualizar.setForeground(new java.awt.Color(255, 255, 255));
        btn_actualizar.setText("Actualizar");
        btn_actualizar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btn_actualizar.addActionListener(this::btn_actualizarActionPerformed);
        getContentPane().add(btn_actualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 290, 120, 60));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_insertClientes.jpg"))); // NOI18N
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 490, 380));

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
                txtdireccion.requestFocus();
            }

        }


    }//GEN-LAST:event_txtnombreKeyPressed

    private void txtdireccionKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtdireccionKeyTyped
        /*  char letra = evt.getKeyChar(); 
            if (!Character.isLetter(letra) && letra != ' ')evt.consume();*/
    }//GEN-LAST:event_txtdireccionKeyTyped

    private void txttelefonoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txttelefonoKeyPressed
        String numero = txttelefono.getText().replace("-", "");

        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            // if (txttelefono.getText().length() != 9 && txttelefono.getText().trim().isEmpty())
            if (numero.matches("\\d{8}")) {
                btn_actualizar.requestFocus();
            } else {
                JOptionPane.showMessageDialog(this, "Error el telefono está incompleto", "Texto Incompleto", JOptionPane.INFORMATION_MESSAGE);
                txttelefono.requestFocus();
            }

        }
    }//GEN-LAST:event_txttelefonoKeyPressed

    private void txtdireccionKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtdireccionKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (txtdireccion.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La dirección es obligatoria. Por favor ingrésala para continuar.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
                txtdireccion.requestFocus();
            } else {
                txttelefono.requestFocus();
            }
        }
    }//GEN-LAST:event_txtdireccionKeyPressed

    private void btn_actualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_actualizarActionPerformed
        String vnombre = txtnombre.getText();
        String vdireccion = txtdireccion.getText();
        String vtelefono = txttelefono.getText();
        String vntelefono = txttelefono.getText().replace("-", "");
        
        if (vnombre.isEmpty() || vdireccion.isEmpty() || !vntelefono.matches("\\d{8}"))
        {
            JOptionPane.showMessageDialog(this,"Por favor, rellene los campos requeridos","Campos requeridos",JOptionPane.WARNING_MESSAGE);
            
        }else{
            try {
                String sql= "update clientes set nombre=?, direccion=?, telefono=? where id_cliente=?"; 
                Connection bd = conexiones.Conexiones.conectar(); 
                PreparedStatement declaracion = bd.prepareStatement(sql); 
                declaracion.setString(1, vnombre);
                declaracion.setString(2, vdireccion);
                declaracion.setString(3, vtelefono);
                declaracion.setString(4, txtid_cliente.getText().trim());
                int resultado = declaracion.executeUpdate(); 
                if (resultado != 0)
                {
                    JOptionPane.showMessageDialog(this, "Registros guardados exitosamente","Guardado exitoso",JOptionPane.INFORMATION_MESSAGE);
                    txtid_cliente.setText(""); 
                    txtnombre.setText("");
                    txtdireccion.setText("");
                    txttelefono.setText("");
                    txtid_cliente.requestFocus();
                 }else JOptionPane.showMessageDialog(this,"Ha sucedido un error inesperado al momento de actualizar sus datos", "Error", JOptionPane.ERROR_MESSAGE);
                
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,"Ha sucedido un error inesperado al momento de actualizar sus datos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        
        }
        

    }//GEN-LAST:event_btn_actualizarActionPerformed

    private void btn_cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancelarActionPerformed
        dispose();
        new VentaClientes().setVisible(true);
    }//GEN-LAST:event_btn_cancelarActionPerformed

    private void txtid_clienteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtid_clienteKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (txtid_cliente.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese el id del cliente que desea actualizar", "Información", JOptionPane.WARNING_MESSAGE);
                txtid_cliente.requestFocus();
            } else {
                btnbuscar.requestFocus();
            }
        }
    }//GEN-LAST:event_txtid_clienteKeyPressed

    private void txtid_clienteKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtid_clienteKeyTyped
        char letra = evt.getKeyChar();
        if (!Character.isDigit(letra))
            evt.consume();
    }//GEN-LAST:event_txtid_clienteKeyTyped

    private void btnbuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarActionPerformed
        String vcodigo = txtid_cliente.getText().trim();

        if (vcodigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese el id del cliente", "Campo requerido", JOptionPane.WARNING_MESSAGE);
            txtid_cliente.requestFocus();
        }else {
            try {
                String sql = "select * from clientes where id_cliente=?"; 
                Connection bd= conexiones.Conexiones.conectar(); 
                PreparedStatement declaracion= bd.prepareStatement(sql);
                declaracion.setString(1, vcodigo);
                ResultSet resultado = declaracion.executeQuery(); 
                if (resultado.next()){
                    txtnombre.setText(resultado.getString("nombre")); 
                    txtdireccion.setText(resultado.getString("direccion"));
                    txttelefono.setText(resultado.getString("telefono"));
                    txtnombre.requestFocus();
                }else JOptionPane.showMessageDialog(this, "No existe cliente con ese id", "Error", JOptionPane.INFORMATION_MESSAGE);
                
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Se ha producido un error inesperado","Error", JOptionPane.ERROR_MESSAGE);
                        
            }
        }
    }//GEN-LAST:event_btnbuscarActionPerformed

    
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new Actualizar_clientes().setVisible(true));
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_actualizar;
    private javax.swing.JButton btn_cancelar;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JLabel l_fondo;
    private javax.swing.JLabel l_titulo;
    private javax.swing.JLabel lbl_direccion;
    private javax.swing.JLabel lbl_id_cliente;
    private javax.swing.JLabel lbl_nombre;
    private javax.swing.JLabel lbl_telefono;
    private javax.swing.JTextField txtdireccion;
    private javax.swing.JTextField txtid_cliente;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JFormattedTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
