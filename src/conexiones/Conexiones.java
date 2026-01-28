package conexiones;
import  java.sql.Connection; 
import  java.sql.SQLException; 
import  java.sql.DriverManager; 
import javax.swing.JOptionPane;

public  class Conexiones {
    private static final String url =  "jdbc:mysql://localhost:3306/produccion"; 
    private static  final String usuario = "root"; 
    private static final String pass = "Dios2016"; 
    
    public static Connection conectar(){
        Connection conexion = null; 
        try {
            conexion = DriverManager.getConnection(url,usuario,pass); 
           // System.out.println("Conexión satisfactoria");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error inesperado al conectar a la BD", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            //System.out.println("Error en la conexión: " + e);
        }
        return conexion; 
    }
    
    public static void main(String[] args) {
        Conexiones test = new Conexiones(); 
        test.conectar();
    }
}
