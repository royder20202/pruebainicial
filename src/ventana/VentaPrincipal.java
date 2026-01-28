package ventana;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;


public class VentaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentaPrincipal.class.getName());

  
    public VentaPrincipal() {
        initComponents();
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/icono.png")); 
        setIconImage(icono);
        setLocationRelativeTo(null);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_logo = new javax.swing.JLabel();
        l_nombremodulo = new javax.swing.JLabel();
        b_clientes = new javax.swing.JButton();
        b_almacen = new javax.swing.JButton();
        b_productos = new javax.swing.JButton();
        b_ventas = new javax.swing.JButton();
        b_volver = new javax.swing.JButton();
        b_salir = new javax.swing.JButton();
        b_email = new javax.swing.JButton();
        l_fondo = new javax.swing.JLabel();
        menubar = new javax.swing.JMenuBar();
        mopciones = new javax.swing.JMenu();
        menopcionabrir = new javax.swing.JMenuItem();
        opmenuguardar = new javax.swing.JMenuItem();
        menusalir = new javax.swing.JMenuItem();
        mayuda = new javax.swing.JMenu();
        menuacercade = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Venta Principal");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo_principal.png"))); // NOI18N
        getContentPane().add(l_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 100, 120));

        l_nombremodulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        l_nombremodulo.setForeground(new java.awt.Color(0, 102, 102));
        l_nombremodulo.setText("Modulo de Administración");
        getContentPane().add(l_nombremodulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 70, 360, 60));

        b_clientes.setBackground(new java.awt.Color(51, 153, 0));
        b_clientes.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        b_clientes.setForeground(new java.awt.Color(255, 255, 255));
        b_clientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/clientes.png"))); // NOI18N
        b_clientes.setText("Clientes");
        b_clientes.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_clientes.addActionListener(this::b_clientesActionPerformed);
        getContentPane().add(b_clientes, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 190, 100));

        b_almacen.setBackground(new java.awt.Color(53, 153, 0));
        b_almacen.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        b_almacen.setForeground(new java.awt.Color(255, 255, 255));
        b_almacen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/almacen.png"))); // NOI18N
        b_almacen.setText("Almacen");
        b_almacen.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(b_almacen, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 160, 190, 100));

        b_productos.setBackground(new java.awt.Color(51, 153, 0));
        b_productos.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        b_productos.setForeground(new java.awt.Color(255, 255, 255));
        b_productos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/productos.png"))); // NOI18N
        b_productos.setText("Productos");
        b_productos.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(b_productos, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 160, 190, 100));

        b_ventas.setBackground(new java.awt.Color(53, 153, 0));
        b_ventas.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        b_ventas.setForeground(new java.awt.Color(255, 255, 255));
        b_ventas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/ventas.png"))); // NOI18N
        b_ventas.setText("Ventas");
        b_ventas.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(b_ventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 160, 190, 100));

        b_volver.setBackground(new java.awt.Color(53, 153, 0));
        b_volver.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        b_volver.setForeground(new java.awt.Color(255, 255, 255));
        b_volver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/volver.png"))); // NOI18N
        b_volver.setText("Volver");
        b_volver.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(b_volver, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 150, -1));

        b_salir.setBackground(new java.awt.Color(53, 153, 0));
        b_salir.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        b_salir.setForeground(new java.awt.Color(255, 255, 255));
        b_salir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/salir.png"))); // NOI18N
        b_salir.setText("Salir");
        b_salir.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_salir.addActionListener(this::b_salirActionPerformed);
        getContentPane().add(b_salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 330, 150, 40));

        b_email.setBackground(new java.awt.Color(53, 153, 0));
        b_email.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        b_email.setForeground(new java.awt.Color(255, 255, 255));
        b_email.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/email.png"))); // NOI18N
        b_email.setText("Email");
        b_email.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(b_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 30, 100, -1));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_principal.jpg"))); // NOI18N
        l_fondo.setText("jLabel1");
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1006, 400));

        menubar.setBackground(new java.awt.Color(53, 153, 0));
        menubar.setBorder(null);

        mopciones.setBackground(new java.awt.Color(53, 153, 0));
        mopciones.setBorder(null);
        mopciones.setForeground(new java.awt.Color(255, 255, 255));
        mopciones.setText("Opciones");
        mopciones.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        menopcionabrir.setBackground(new java.awt.Color(53, 153, 0));
        menopcionabrir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        menopcionabrir.setForeground(new java.awt.Color(255, 255, 255));
        menopcionabrir.setText("Abrir");
        mopciones.add(menopcionabrir);

        opmenuguardar.setBackground(new java.awt.Color(53, 153, 0));
        opmenuguardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        opmenuguardar.setForeground(new java.awt.Color(255, 255, 255));
        opmenuguardar.setText("Guardar");
        mopciones.add(opmenuguardar);

        menusalir.setBackground(new java.awt.Color(53, 153, 0));
        menusalir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        menusalir.setForeground(new java.awt.Color(255, 255, 255));
        menusalir.setText("Salir");
        mopciones.add(menusalir);

        menubar.add(mopciones);

        mayuda.setBackground(new java.awt.Color(53, 153, 0));
        mayuda.setBorder(null);
        mayuda.setForeground(new java.awt.Color(255, 255, 255));
        mayuda.setText("Ayuda");
        mayuda.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        menuacercade.setBackground(new java.awt.Color(53, 153, 0));
        menuacercade.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        menuacercade.setForeground(new java.awt.Color(255, 255, 255));
        menuacercade.setText("Acerca de...");
        mayuda.add(menuacercade);

        menubar.add(mayuda);

        setJMenuBar(menubar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void b_salirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_salirActionPerformed
        int resp = JOptionPane.showConfirmDialog(null, "¿Desea salir de la app?", "Login", JOptionPane.YES_NO_OPTION , JOptionPane.QUESTION_MESSAGE); 
        if (resp == JOptionPane.YES_OPTION ) 
        System.exit(0);
    }//GEN-LAST:event_b_salirActionPerformed

    private void b_clientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_clientesActionPerformed
       dispose();
       new VentaClientes().setVisible(true);
    }//GEN-LAST:event_b_clientesActionPerformed

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new VentaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_almacen;
    private javax.swing.JButton b_clientes;
    private javax.swing.JButton b_email;
    private javax.swing.JButton b_productos;
    private javax.swing.JButton b_salir;
    private javax.swing.JButton b_ventas;
    private javax.swing.JButton b_volver;
    private javax.swing.JLabel l_fondo;
    private javax.swing.JLabel l_logo;
    private javax.swing.JLabel l_nombremodulo;
    private javax.swing.JMenu mayuda;
    private javax.swing.JMenuItem menopcionabrir;
    private javax.swing.JMenuItem menuacercade;
    private javax.swing.JMenuBar menubar;
    private javax.swing.JMenuItem menusalir;
    private javax.swing.JMenu mopciones;
    private javax.swing.JMenuItem opmenuguardar;
    // End of variables declaration//GEN-END:variables
}
