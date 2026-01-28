
package otras;

public class Categorias {
    private int idcategoria; 
    private String nombrecategoria; 
    
    public Categorias(int id, String nombre){
        this.idcategoria = id; 
        this.nombrecategoria = nombre; 
    }
    
    public int getId(){
        return idcategoria; 
    }
    
    public String getCategoria(){
        return nombrecategoria; 
    }
    
    @Override
    public String toString(){
        return nombrecategoria; 
    }
    
    
}
