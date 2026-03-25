package modelo;

public class Grupo {
    private String numero;
    
    public Grupo(String numero){
        this.numero = numero;
    }
    
    public String getNumero(){
        return numero;
    }
    
    @Override
    public String toString(){
        return numero;
    }
}
