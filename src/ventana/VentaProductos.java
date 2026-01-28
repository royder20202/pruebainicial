package ventana;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;
import conexiones.Conexiones;
import java.awt.Component;
import java.awt.Font;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import java.sql.PreparedStatement;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

public class VentaProductos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentaProductos.class.getName());

    public VentaProductos() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/icono.png"));
        setIconImage(icono);
        mostrar();
       

    }
    Conexiones conexion = new Conexiones();

    public void mostrar() {
        String sql = "select p.id_producto, p.nombre, p.descripcion, p.precio, p.existencia, c.nombre_categoria, p.fecha_ingreso from productos p INNER JOIN categorias c on p.id_categoria=c.id_categoria";

        Connection con = Conexiones.conectar();

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Id", "Nombre", "Descripción", "Precio", "Existencia", "Categoria", "Fecha de Ingreso"}
        ) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla1.getTableHeader().setFont(new Font("Verdana", Font.BOLD, 14));

        tabla1.setModel(modelo);

       

        String[] datos = new String[7];

        try {
            Statement consulta = con.createStatement();
            ResultSet resultado = consulta.executeQuery(sql);
            while (resultado.next()) {
                datos[0] = resultado.getString(1);
                datos[1] = resultado.getString(2);
                datos[2] = resultado.getString(3);
                datos[3] = resultado.getString(4);
                datos[4] = resultado.getString(5);
                datos[5] = resultado.getString(6);
                datos[6] = resultado.getDate(7).toString();
                modelo.addRow(datos);

            }
                autoAjustarColumna(tabla1, 0);
             autoAjustarColumna(tabla1, 2);
             autoAjustarColumna(tabla1, 5);
              for (int f = 0; f < tabla1.getColumnCount(); f++) {
            tabla1.getColumnModel().getColumn(f).setResizable(false);
        }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void centraTexto(JTable tabla) {
        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }
    }
    
    
    
    private void autoAjustarColumna(JTable tabla, int columna) {
    TableColumn tableColumn = tabla.getColumnModel().getColumn(columna);

    int ancho = tableColumn.getMinWidth();

    // Ajustar según el encabezado
    TableCellRenderer headerRenderer = tabla.getTableHeader().getDefaultRenderer();
    Component headerComp = headerRenderer.getTableCellRendererComponent(
            tabla,
            tableColumn.getHeaderValue(),
            false, false, 0, 0);

    ancho = Math.max(ancho, headerComp.getPreferredSize().width);

    // Ajustar según el contenido
    for (int fila = 0; fila < tabla.getRowCount(); fila++) {
        TableCellRenderer cellRenderer = tabla.getCellRenderer(fila, columna);
        Component comp = tabla.prepareRenderer(cellRenderer, fila, columna);
        ancho = Math.max(ancho, comp.getPreferredSize().width);
    }

    tableColumn.setPreferredWidth(ancho + 10); // margen
}

    public void Buscar_IdProducto() {
        String vidproducto = txtid_productos.getText();
        if (vidproducto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el Id del Producto", "Error", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String sql = "select p.id_producto, p.nombre, p.descripcion, p.precio, p.existencia, c.nombre_categoria, p.fecha_ingreso from productos p INNER JOIN categorias c on p.id_categoria=c.id_categoria where id_producto=?";

        DefaultTableModel modelo = (DefaultTableModel) tabla1.getModel();
        modelo.setRowCount(0);

        try {
            Connection con = Conexiones.conectar();
            PreparedStatement consulta = con.prepareStatement(sql);
            consulta.setString(1, vidproducto);
            ResultSet resultado = consulta.executeQuery();

            if (resultado.next()) {
                String[] dato = {
                    resultado.getString("id_producto"),
                    resultado.getString("nombre"),
                    resultado.getString("descripcion"),
                    resultado.getString("precio"),
                    resultado.getString("existencia"),
                    resultado.getString("nombre_categoria"),
                    resultado.getString("fecha_ingreso"),};
                modelo.addRow(dato);
            } else {
                JOptionPane.showMessageDialog(this, "El ID del producto no existe", "Busqueda finalizada", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException e) {
            // System.out.println(e);
            JOptionPane.showMessageDialog(this, "Error inesperado vuelva a intentarlo", "Error en busqueda", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void BuscarNombre() {
        String vnombre = txtnombre.getText();
        if (vnombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre a buscar", "Información", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "select p.id_producto, p.nombre, p.descripcion, p.precio, p.existencia, c.nombre_categoria, p.fecha_ingreso from productos p INNER JOIN categorias c on p.id_categoria=c.id_categoria where nombre like ?";
        DefaultTableModel modelo = (DefaultTableModel) tabla1.getModel();
        modelo.setRowCount(0);

        try {
            Connection con = Conexiones.conectar();
            PreparedStatement declaracion = con.prepareStatement(sql);
            declaracion.setString(1, "%" + vnombre + "%");
            ResultSet resultado = declaracion.executeQuery();
            boolean encontrado = false;
            while (resultado.next()) {
                String[] dato = {
                    resultado.getString("id_producto"),
                    resultado.getString("nombre"),
                    resultado.getString("descripcion"),
                    resultado.getString("precio"),
                    resultado.getString("existencia"),
                    resultado.getString("nombre_categoria"),
                    resultado.getString("fecha_ingreso"),};
                modelo.addRow(dato);
                encontrado = true;
            }

            if (!encontrado) {
                JOptionPane.showMessageDialog(this, "El nombre buscado no existe", "Resultado de búsqueda", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error inesperado durante la busqueda", "Error - Busqueda", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        logoprincipal = new javax.swing.JLabel();
        btnadministrar = new javax.swing.JButton();
        txtid_productos = new javax.swing.JTextField();
        txtnombre = new javax.swing.JTextField();
        lidcliente = new javax.swing.JLabel();
        lidcliente1 = new javax.swing.JLabel();
        btnbuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla1 = new javax.swing.JTable();
        b_volver = new javax.swing.JButton();
        b_salir = new javax.swing.JButton();
        ltitulo = new javax.swing.JLabel();
        l_fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Modulo de Productos");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logoprincipal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo_principal.png"))); // NOI18N
        getContentPane().add(logoprincipal, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 110, 120));

        btnadministrar.setBackground(new java.awt.Color(51, 153, 0));
        btnadministrar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnadministrar.setForeground(new java.awt.Color(255, 255, 255));
        btnadministrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/admin.png"))); // NOI18N
        btnadministrar.setText("Administrar");
        btnadministrar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnadministrar.addActionListener(this::btnadministrarActionPerformed);
        getContentPane().add(btnadministrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 170, 180, 50));

        txtid_productos.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtid_productos.setForeground(new java.awt.Color(0, 102, 102));
        getContentPane().add(txtid_productos, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 70, 80, -1));

        txtnombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtnombre.setForeground(new java.awt.Color(0, 102, 102));
        getContentPane().add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 110, 250, -1));

        lidcliente.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lidcliente.setText("Id Producto:");
        getContentPane().add(lidcliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 70, -1, -1));

        lidcliente1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lidcliente1.setText("Nombre: ");
        getContentPane().add(lidcliente1, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 110, -1, -1));

        btnbuscar.setBackground(new java.awt.Color(51, 153, 0));
        btnbuscar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnbuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnbuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/buscar.png"))); // NOI18N
        btnbuscar.setText("Buscar");
        btnbuscar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnbuscar.addActionListener(this::btnbuscarActionPerformed);
        getContentPane().add(btnbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 70, 110, 80));

        tabla1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabla1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(22, 237, 1090, 300));

        b_volver.setBackground(new java.awt.Color(53, 153, 0));
        b_volver.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        b_volver.setForeground(new java.awt.Color(255, 255, 255));
        b_volver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/volver.png"))); // NOI18N
        b_volver.setText("Volver");
        b_volver.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_volver.addActionListener(this::b_volverActionPerformed);
        getContentPane().add(b_volver, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 560, 150, -1));

        b_salir.setBackground(new java.awt.Color(53, 153, 0));
        b_salir.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        b_salir.setForeground(new java.awt.Color(255, 255, 255));
        b_salir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/salir.png"))); // NOI18N
        b_salir.setText("Salir");
        b_salir.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_salir.addActionListener(this::b_salirActionPerformed);
        getContentPane().add(b_salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 550, 150, 40));

        ltitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        ltitulo.setText("Modulo de Productos");
        getContentPane().add(ltitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 40, -1, -1));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_clientes.jpg"))); // NOI18N
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1147, 619));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void b_salirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_salirActionPerformed
        int resp = JOptionPane.showConfirmDialog(null, "¿Desea salir de la app?", "Login", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (resp == JOptionPane.YES_OPTION)
            System.exit(0);
    }//GEN-LAST:event_b_salirActionPerformed

    private void b_volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_volverActionPerformed
        dispose();
        new VentaPrincipal().setVisible(true);
    }//GEN-LAST:event_b_volverActionPerformed

    private void btnbuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarActionPerformed
        if (!txtid_productos.getText().isEmpty() && !txtnombre.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese el Id del Cliente o el Nombre del cliente para realizar la busqueda", "Información en busqueda", JOptionPane.INFORMATION_MESSAGE);
            mostrar();
        } else if (!txtid_productos.getText().isEmpty())
            Buscar_IdProducto();
        else if (!txtnombre.getText().isEmpty())
            BuscarNombre();
        else {
            JOptionPane.showMessageDialog(this, "Debe de ingresar el Id del Cliente o el nombre para realizar la busqueda", "Información", JOptionPane.INFORMATION_MESSAGE);
            mostrar();
        }
    }//GEN-LAST:event_btnbuscarActionPerformed

    private void btnadministrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnadministrarActionPerformed
        dispose();
        new adminproductos().setVisible(true);
    }//GEN-LAST:event_btnadministrarActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new VentaProductos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_salir;
    private javax.swing.JButton b_volver;
    private javax.swing.JButton btnadministrar;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel l_fondo;
    private javax.swing.JLabel lidcliente;
    private javax.swing.JLabel lidcliente1;
    private javax.swing.JLabel logoprincipal;
    private javax.swing.JLabel ltitulo;
    private javax.swing.JTable tabla1;
    private javax.swing.JTextField txtid_productos;
    private javax.swing.JTextField txtnombre;
    // End of variables declaration//GEN-END:variables
}
