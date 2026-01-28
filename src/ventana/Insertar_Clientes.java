
package ventana;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent; 
import javax.swing.JOptionPane;
import java.sql.Connection;  
import java.sql.PreparedStatement; 
import java.sql.SQLException;


public class Insertar_Clientes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Insertar_Clientes.class.getName());

    public Insertar_Clientes() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/icono.png")); 
        setIconImage(icono);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_titulo = new javax.swing.JLabel();
        lbl_nombre = new javax.swing.JLabel();
        lbl_telefono = new javax.swing.JLabel();
        lbl_direccion = new javax.swing.JLabel();
        txtnombre = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        txttelefono = new javax.swing.JFormattedTextField();
        btn_cancelar = new javax.swing.JButton();
        btn_insertar = new javax.swing.JButton();
        l_fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Insertar Clientes");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_titulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        l_titulo.setForeground(new java.awt.Color(0, 102, 102));
        l_titulo.setText("Insertar Cliente");
        getContentPane().add(l_titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 20, -1, -1));

        lbl_nombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_nombre.setForeground(new java.awt.Color(0, 102, 102));
        lbl_nombre.setText("Nombre:");
        getContentPane().add(lbl_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        lbl_telefono.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_telefono.setForeground(new java.awt.Color(0, 102, 102));
        lbl_telefono.setText("Telefono:");
        getContentPane().add(lbl_telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, -1, -1));

        lbl_direccion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_direccion.setForeground(new java.awt.Color(0, 102, 102));
        lbl_direccion.setText("Dirección:");
        getContentPane().add(lbl_direccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, -1, -1));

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
        getContentPane().add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 340, -1));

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
        getContentPane().add(txtdireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 150, 330, -1));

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
        getContentPane().add(txttelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 100, -1));

        btn_cancelar.setBackground(new java.awt.Color(0, 102, 102));
        btn_cancelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_cancelar.setForeground(new java.awt.Color(255, 255, 255));
        btn_cancelar.setText("Cancelar");
        btn_cancelar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btn_cancelar.addActionListener(this::btn_cancelarActionPerformed);
        getContentPane().add(btn_cancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 290, 120, 60));

        btn_insertar.setBackground(new java.awt.Color(0, 102, 102));
        btn_insertar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_insertar.setForeground(new java.awt.Color(255, 255, 255));
        btn_insertar.setText("Insertar");
        btn_insertar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btn_insertar.addActionListener(this::btn_insertarActionPerformed);
        getContentPane().add(btn_insertar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 290, 120, 60));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_insertClientes.jpg"))); // NOI18N
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 490, 380));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtnombreKeyTyped
        char letra = evt.getKeyChar(); 
        if (!Character.isLetter(letra) && letra != ' ') evt.consume();
            
    }//GEN-LAST:event_txtnombreKeyTyped

    private void txtnombreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtnombreKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) 
        {
            if (txtnombre.getText().trim().isEmpty()) 
            {
                JOptionPane.showMessageDialog(this, "Por favor inserte un nombre", "Error de escritura", JOptionPane.INFORMATION_MESSAGE); txtnombre.requestFocus();
            }
            else  txtdireccion.requestFocus();
                
        }
            
           
    }//GEN-LAST:event_txtnombreKeyPressed

    private void txtdireccionKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtdireccionKeyTyped
          /*  char letra = evt.getKeyChar(); 
            if (!Character.isLetter(letra) && letra != ' ')evt.consume();*/
    }//GEN-LAST:event_txtdireccionKeyTyped

    private void txttelefonoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txttelefonoKeyPressed
       String numero = txttelefono.getText().replace("-","");
       
        if (evt.getKeyCode() == KeyEvent.VK_ENTER)
        {
           // if (txttelefono.getText().length() != 9 && txttelefono.getText().trim().isEmpty())
            if (numero.matches("\\d{8}"))  btn_insertar.requestFocus();
            else 
            {
                JOptionPane.showMessageDialog(this, "Error el telefono está incompleto", "Texto Incompleto", JOptionPane.INFORMATION_MESSAGE);
                txttelefono.requestFocus();
            }
               
        }
    }//GEN-LAST:event_txttelefonoKeyPressed

    private void txtdireccionKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtdireccionKeyPressed
      if (evt.getKeyCode() == KeyEvent.VK_ENTER)
      {
          if (txtdireccion.getText().trim().isEmpty())
          {
              JOptionPane.showMessageDialog(this, "La dirección es obligatoria. Por favor ingrésala para continuar.","Campo requerido",JOptionPane.WARNING_MESSAGE);
              txtdireccion.requestFocus();
          }else txttelefono.requestFocus();
      }
    }//GEN-LAST:event_txtdireccionKeyPressed

    private void btn_insertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_insertarActionPerformed
            String vnombre = txtnombre.getText().trim(); 
            String vdireccion = txtdireccion.getText().trim(); 
            String vtelefono = txttelefono.getText().trim(); 
            
            String vntelefono = txttelefono.getText().trim().replace("-",""); 
            
           
            
            
            if (vnombre.isEmpty() || vdireccion.isEmpty() || !vntelefono.matches("\\d{8}"))
            {
                JOptionPane.showMessageDialog(this, "Por favor rellene los campos vacios", "Escritura", JOptionPane.WARNING_MESSAGE);
            }else
            {
                try {
                    String sql = "insert into clientes (nombre, direccion, telefono) values (?,?,?)"; 
                    
                    Connection bd = conexiones.Conexiones.conectar(); 
                    PreparedStatement declaracion = bd.prepareStatement(sql); 
                    declaracion.setString(1, vnombre);
                    declaracion.setString(2, vdireccion);
                    declaracion.setString(3, vtelefono);
                    int resultado = declaracion.executeUpdate(); 
                    if (resultado >0)
                    {
                        JOptionPane.showMessageDialog(this,"Se ha guardado los registros exitosamente","Guardar", JOptionPane.INFORMATION_MESSAGE);
                        txtnombre.setText("");
                        txtdireccion.setText("");
                        txttelefono.setText("");
                        txtnombre.requestFocus();
                    }
                    
                } catch (SQLException e) {
                      JOptionPane.showMessageDialog(this, "Ha sucedido un error al momento de guardar\n"+ e.getMessage(),"Error de guardado", JOptionPane.ERROR_MESSAGE);
                }
            
            }
            
    }//GEN-LAST:event_btn_insertarActionPerformed

    private void btn_cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancelarActionPerformed
        dispose();
        new VentaClientes().setVisible(true);
    }//GEN-LAST:event_btn_cancelarActionPerformed

    
    public static void main(String args[]) {
      java.awt.EventQueue.invokeLater(() -> new Insertar_Clientes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cancelar;
    private javax.swing.JButton btn_insertar;
    private javax.swing.JLabel l_fondo;
    private javax.swing.JLabel l_titulo;
    private javax.swing.JLabel lbl_direccion;
    private javax.swing.JLabel lbl_nombre;
    private javax.swing.JLabel lbl_telefono;
    private javax.swing.JTextField txtdireccion;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JFormattedTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
