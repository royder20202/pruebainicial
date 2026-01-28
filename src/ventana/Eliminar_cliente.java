package ventana;


import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import java.sql.Connection; 
import java.sql.PreparedStatement; 
import java.sql.ResultSet; 
import java.sql.SQLException; 
import conexiones.Conexiones; 

public class Eliminar_cliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Eliminar_cliente.class.getName());

    public Eliminar_cliente() {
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
        btn_eliminar = new javax.swing.JButton();
        l_fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Eliminar Clientes");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_id_cliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_id_cliente.setForeground(new java.awt.Color(0, 102, 102));
        lbl_id_cliente.setText("Id del Cliente:");
        getContentPane().add(lbl_id_cliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, -1, -1));

        l_titulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        l_titulo.setForeground(new java.awt.Color(0, 102, 102));
        l_titulo.setText("Eliminar Cliente");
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
        txtnombre.setEnabled(false);
        getContentPane().add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 340, -1));

        txtdireccion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtdireccion.setForeground(new java.awt.Color(0, 102, 102));
        txtdireccion.setEnabled(false);
        getContentPane().add(txtdireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 190, 330, -1));

        txttelefono.setForeground(new java.awt.Color(0, 102, 102));
        try {
            txttelefono.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("####-####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        txttelefono.setEnabled(false);
        txttelefono.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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

        btn_eliminar.setBackground(new java.awt.Color(0, 102, 102));
        btn_eliminar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_eliminar.setForeground(new java.awt.Color(255, 255, 255));
        btn_eliminar.setText("Eliminar");
        btn_eliminar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btn_eliminar.addActionListener(this::btn_eliminarActionPerformed);
        getContentPane().add(btn_eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 290, 120, 60));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_insertClientes.jpg"))); // NOI18N
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 490, 380));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminarActionPerformed
        if (txtid_cliente.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Por favor, busque el cliente que desea elminar","Error", JOptionPane.ERROR_MESSAGE);
            txtid_cliente.requestFocus();
           
        }else{
        
            Connection bd = conexiones.Conexiones.conectar(); 
            String sql = "delete from clientes where id_cliente=?"; 
            try {
            PreparedStatement ejecutar= bd.prepareStatement(sql); 
            ejecutar.setString(1, txtid_cliente.getText().trim());
            int resultado = ejecutar.executeUpdate(); 
            
            if (resultado > 0)
            {
                JOptionPane.showMessageDialog(null, "El registro ha sido eliminado sastifactoriamente", "Eliminacion", JOptionPane.INFORMATION_MESSAGE);
                txtid_cliente.setText(""); 
                txtnombre.setText(""); 
                txtdireccion.setText("");
                txttelefono.setText("");
                txtid_cliente.requestFocus();               
            }else{
                JOptionPane.showMessageDialog(null,"Este registro depende de otro, por lo tanto no puede eliminarse", "Error eliminación",JOptionPane.INFORMATION_MESSAGE);
            }
            
            }catch (SQLException e){
              
                JOptionPane.showMessageDialog(null, "Error inesperado","Error",JOptionPane.WARNING_MESSAGE);
                
            }
        
        
        
        
        }
        
        
        
    }//GEN-LAST:event_btn_eliminarActionPerformed

    private void btn_cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancelarActionPerformed
        dispose();
        new VentaClientes().setVisible(true);
    }//GEN-LAST:event_btn_cancelarActionPerformed

    private void txtid_clienteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtid_clienteKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (txtid_cliente.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese el id del cliente que desea actualizar", "Información", JOptionPane.WARNING_MESSAGE);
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
        String vid_cliente = txtid_cliente.getText().trim();
        
        if (txtid_cliente.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese el id del cliente","Campo Requerido", JOptionPane.WARNING_MESSAGE);
            txtid_cliente.requestFocus();
        }
        
        String sql = "select nombre, direccion, telefono from clientes where id_cliente=?"; 
        try {
            Connection bd = conexiones.Conexiones.conectar(); 
            PreparedStatement declaracion = bd.prepareStatement(sql); 
            declaracion.setString(1, vid_cliente);
            ResultSet resultado = declaracion.executeQuery(); 
            if (resultado.next())
            {
                txtnombre.setText(resultado.getString("nombre"));
                txtdireccion.setText(resultado.getString("direccion"));
                txttelefono.setText(resultado.getString("telefono"));
            }else JOptionPane.showMessageDialog(null, "Cliente no encontrado","Resultado de búsqueda", JOptionPane.INFORMATION_MESSAGE);
            
                    
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,"Se produjo un error inesperado","Error", JOptionPane.WARNING_MESSAGE);
        }
        
    }//GEN-LAST:event_btnbuscarActionPerformed

    
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new Eliminar_cliente().setVisible(true));
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cancelar;
    private javax.swing.JButton btn_eliminar;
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
