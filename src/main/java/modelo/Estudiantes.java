package modelo;

public class Estudiantes {
    private String cantidad;
    
    public Estudiantes(String cantidad){
        this.cantidad = cantidad;
    }
    
    public String getEstudiantes(){
        return cantidad;
    }
    
    @Override
    public String toString(){
        return cantidad;
    }
}
