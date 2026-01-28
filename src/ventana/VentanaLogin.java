package ventana;
import java.awt.Image; 
import java.awt.Toolkit; 
import java.sql.DriverManager; 
import java.sql.Connection; 
import java.sql.SQLException; 
import conexiones.Conexiones; 
import java.sql.PreparedStatement; 
import java.sql.ResultSet; 
import javax.swing.JOptionPane;

public class VentanaLogin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaLogin.class.getName());

    public VentanaLogin() {
        initComponents();
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/icono.png")); 
        setIconImage(icono);
        setLocationRelativeTo(null);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_logo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtusuario = new javax.swing.JTextField();
        txtpassword = new javax.swing.JPasswordField();
        btnsalir = new javax.swing.JButton();
        btnacceder1 = new javax.swing.JButton();
        l_fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login de usuario");
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo.png"))); // NOI18N
        getContentPane().add(l_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 220, 240));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Contraseña:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Usuario:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, -1, -1));

        txtusuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtusuario.setForeground(new java.awt.Color(0, 102, 102));
        getContentPane().add(txtusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 250, -1));

        txtpassword.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtpassword.setForeground(new java.awt.Color(0, 102, 102));
        getContentPane().add(txtpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 340, 230, -1));

        btnsalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsalir.setText("Salir");
        btnsalir.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnsalir.addActionListener(this::btnsalirActionPerformed);
        getContentPane().add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 420, 110, 70));

        btnacceder1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnacceder1.setText("Acceder");
        btnacceder1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnacceder1.addActionListener(this::btnacceder1ActionPerformed);
        getContentPane().add(btnacceder1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 420, 110, 70));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_login.jpg"))); // NOI18N
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 590));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    int intentos = 0; 
    private void btnacceder1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnacceder1ActionPerformed
        Connection bd = Conexiones.conectar(); 
        String vusuario = txtusuario.getText(); 
        String vpass = new String(txtpassword.getPassword()); 
        
        PreparedStatement consulta; 
        ResultSet resultado; 
        int control = 0; 
        try {
            String sql= "select * from usuarios where nombre_usuario= ? and clave= ?"; 
            consulta = bd.prepareStatement(sql); 
            consulta.setString(1, vusuario);
            consulta.setString(2, vpass);
            resultado = consulta.executeQuery(); 
            
            if ((txtusuario.getText().isEmpty()) || (new String(txtpassword.getPassword()).isEmpty()))
            {
                JOptionPane.showMessageDialog(null,"Por favor ingrese su usuario y contraseña","Login",JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            if (resultado.next()){
                JOptionPane.showMessageDialog(null, "Login Correcto", "LOGIN", JOptionPane.INFORMATION_MESSAGE);
                dispose();
                new VentaPrincipal().setVisible(true);
                
            }else{
                JOptionPane.showMessageDialog(null, "Usuario y/o clave incorrectos","LOGIN", JOptionPane.ERROR_MESSAGE);
                intentos++; 
                txtusuario.setText("");
                txtpassword.setText("");
                txtusuario.requestFocus();
            }
            
            if (intentos==3){
                JOptionPane.showMessageDialog(null, "Su cuenta ha sido bloqueada","Login", JOptionPane.WARNING_MESSAGE);
                
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error inesperado", "LOGIN", JOptionPane.ERROR_MESSAGE); 
        }
                
        
        
        
    }//GEN-LAST:event_btnacceder1ActionPerformed

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        int resp = JOptionPane.showConfirmDialog(null, "¿Desea salir de la app?", "Login", JOptionPane.YES_NO_OPTION , JOptionPane.QUESTION_MESSAGE); 
        if (resp == JOptionPane.YES_OPTION )
        {
        System.exit(0);
        }else txtusuario.requestFocus();
    }//GEN-LAST:event_btnsalirActionPerformed

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new VentanaLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnacceder1;
    private javax.swing.JButton btnsalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel l_fondo;
    private javax.swing.JLabel l_logo;
    private javax.swing.JPasswordField txtpassword;
    private javax.swing.JTextField txtusuario;
    // End of variables declaration//GEN-END:variables
}
