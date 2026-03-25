package app;
// agrega validación de longitud mínima; incorpora más campos; mejora el diseño visual; crea una nueva clase relacionada
// adapta el ejemplo a otro contexto, como: estudiantes y grupos, productos y categorías, libros y autores.

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import modelo.Curso;
import modelo.Estudiantes;
import modelo.Grupo;
import modelo.Profesor;

public class CursoApp extends Application {

    private final ObservableList<Curso> cursos = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Gestor de Cursos UNA");
        lblTitulo.getStyleClass().add("titulo");

        TextField txtCodigo = new TextField();
        TextField txtNombreCurso = new TextField();
        TextField txtNombreProfesor = new TextField();
        TextField txtCorreoProfesor = new TextField();
        TextField txtCantidadEstudiantes = new TextField();
        TextField txtNumeroGrupo = new TextField();

        txtCodigo.setPromptText("Ej. EIF204");
        txtNombreCurso.setPromptText("Ej. Programación II");
        txtNombreProfesor.setPromptText("Nombre del profesor");
        txtCorreoProfesor.setPromptText("correo@ejemplo.com");
        txtCantidadEstudiantes.setPromptText("Ej. 30");
        txtNumeroGrupo.setPromptText("Ej. 95");

        Button btnAgregar = new Button("Agregar curso");
        Button btnBorrar = new Button("Borrar");

        ListView<Curso> lstCursos = new ListView<>(cursos);

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setPadding(new Insets(15));

        formulario.add(new Label("Código:"), 0, 0);
        formulario.add(txtCodigo, 1, 0);

        formulario.add(new Label("Nombre del curso:"), 0, 1);
        formulario.add(txtNombreCurso, 1, 1);

        formulario.add(new Label("Profesor:"), 0, 2);
        formulario.add(txtNombreProfesor, 1, 2);

        formulario.add(new Label("Correo:"), 0, 3);
        formulario.add(txtCorreoProfesor, 1, 3);
        
        formulario.add(new Label("Estudiantes:"), 0, 4);
        formulario.add(txtCantidadEstudiantes, 1, 4);
        
        formulario.add(new Label("Grupo:"), 0, 5);
        formulario.add(txtNumeroGrupo, 1, 5);

        formulario.add(btnAgregar, 1, 6);
        formulario.add(btnBorrar, 1, 7);

        VBox panelDerecho = new VBox(10, new Label("Cursos registrados"), lstCursos);
        panelDerecho.setPadding(new Insets(15));

        BorderPane root = new BorderPane();
        root.setTop(lblTitulo);
        BorderPane.setMargin(lblTitulo, new Insets(15, 15, 0, 15));
        root.setCenter(formulario);
        root.setRight(panelDerecho);

        btnAgregar.setOnAction(e -> {
            String codigo = txtCodigo.getText().trim();
            String nombreCurso = txtNombreCurso.getText().trim();
            String nombreProfesor = txtNombreProfesor.getText().trim();
            String correoProfesor = txtCorreoProfesor.getText().trim();
            String cantidadEstudiantes = txtCantidadEstudiantes.getText().trim();
            String numeroGrupo = txtNumeroGrupo.getText().trim();

            if (codigo.isEmpty() || nombreCurso.isEmpty() || nombreProfesor.isEmpty() ||
                correoProfesor.isEmpty() || numeroGrupo.isEmpty() || cantidadEstudiantes.isEmpty()){
                mostrarAlerta("Todos los campos son obligatorios.");
                return;
            }
            if (nombreCurso.length() < 10){
                mostrarAlerta("El nombre del curso debe ser mayor a 10 caracteres.");
                return;
            }
            if (nombreCurso.length() > 30){
                mostrarAlerta("El nombre del curso debe ser menor a 30 caracteres.");
                return;
            }
            if (nombreProfesor.length() < 3){
                mostrarAlerta("El nombre del profesor debe ser mayor a 3 caracteres.");
                return;
            }
            if (nombreProfesor.length() > 25){
                mostrarAlerta("El nombre del profesor debe ser menor a 25 caracteres.");
                return;
            }
            if (codigo.length() < 3){
                mostrarAlerta("El codigo del curso debe contener al menos 3 caracteres.");
                return;
            }
            if (codigo.length() > 6){
                mostrarAlerta("El codigo del curso no debe ser mayor a 6 caracteres.");
                return;
            }
            if (cantidadEstudiantes.length() > 2){
                mostrarAlerta("El numero de estudiantes no puede ser mayor a 3 digitos.");
                return;
            }
            if (numeroGrupo.length() != 2){
                mostrarAlerta("El numero de grupo debe contener 2 digitos.");
                return;
            }

            Profesor profesor = new Profesor(nombreProfesor, correoProfesor);
            Grupo grupo = new Grupo(numeroGrupo);
            Estudiantes estudiantes = new Estudiantes(cantidadEstudiantes);

            // Dependencia: se usa el objeto profesor temporalmente
            if (!dominioCorreo(profesor)) {
                mostrarAlerta("El correo del profesor debe contener el dominio @gmail.com o @una.cr");
                return;
            }
            else if (!correoValido(profesor)) {
                mostrarAlerta("El correo del profesor debe contener @");
                return;
            }          

            Curso curso = new Curso(codigo, nombreCurso, profesor, grupo, estudiantes);
            cursos.add(curso);

            txtCodigo.clear();
            txtNombreCurso.clear();
            txtNombreProfesor.clear();
            txtCorreoProfesor.clear();
            txtCantidadEstudiantes.clear();
            txtNumeroGrupo.clear();
        });
        
        btnBorrar.setOnAction(e -> {
            txtCodigo.clear();
            txtNombreCurso.clear();
            txtNombreProfesor.clear();
            txtCorreoProfesor.clear();
            txtCantidadEstudiantes.clear();
            txtNumeroGrupo.clear();
        });

        Scene scene = new Scene(root, 760, 420);
        scene.getStylesheets().add(getClass().getResource("/recursos/estilos.css").toExternalForm());

        stage.setTitle("Gestor de Cursos");
        stage.setScene(scene);
        stage.show();
    }

    // Dependencia: el método recibe un Profesor, lo usa y no lo almacena
    private boolean correoValido(Profesor profesor) {
        return profesor.getCorreo() != null && profesor.getCorreo().contains("@");
    }
    
    private boolean dominioCorreo(Profesor profesor){
        return profesor.getCorreo() != null && (profesor.getCorreo().contains("@gmail.com") || profesor.getCorreo().contains("@una.cr"));
    }

    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setHeaderText("Validación");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}