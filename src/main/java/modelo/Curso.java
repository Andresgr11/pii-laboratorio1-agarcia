package modelo;

public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor; // Asociación
    private Grupo grupo;
    private Estudiantes estudiantes;

    public Curso(String codigo, String nombre, Profesor profesor, Grupo grupo, Estudiantes estudiantes) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = profesor;
        this.grupo = grupo;
        this.estudiantes = estudiantes;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }
    
    public Grupo getGrupo(){
        return grupo;
    }
    
    public Estudiantes getEstudiantes(){
        return estudiantes;
    }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + profesor.getNombre() + " | Estudiantes: " +
               estudiantes.getEstudiantes() + " | Grupo: " + grupo.getNumero();
    }
}