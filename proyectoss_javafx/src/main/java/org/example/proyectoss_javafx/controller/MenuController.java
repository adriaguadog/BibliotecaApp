package org.example.proyectoss_javafx.controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.proyectoss_javafx.HelloApplication;
import java.io.IOException;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import org.example.proyectoss_javafx.model.Biblioteca;
import org.example.proyectoss_javafx.model.Libro;
import org.example.proyectoss_javafx.utils.AlertCreation;
import org.example.proyectoss_javafx.utils.DialogCreation;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class MenuController implements Initializable {
    private BibliotecaController bibliotecaController;
    private FileController fileController;
    private APIController apiController;
    private Biblioteca biblioteca;
    private DialogCreation dialogCreation;
    private AlertCreation alertCreation;

    @FXML
    private BorderPane borderGeneral;

    @FXML
    private Hyperlink linkCerrarSesion;

    @FXML
    private Button btnBuscar;

    @FXML
    private Button btnExportarFav;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnImportarCat;

    @FXML
    private Button btnImportarFav;

    @FXML
    private VBox vBoxFavs;

    @FXML
    private Button btnEliminar;

    @FXML
    private CheckBox checkVerFav;

    @FXML
    private GridPane grid;

    @FXML
    private ListView<Libro> listViewFav;

    @FXML
    private Text titulo;

    DropShadow shadow;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        instances();
        initGUI();
        actions();

    }

    private void initGUI() {
        //inicializar la parte grafica
        if (checkVerFav.isSelected()){
            borderGeneral.setRight(vBoxFavs);
        }else {
            borderGeneral.setRight(null);
        }

        //inicializo la lista de usuarios
        listViewFav.setItems(biblioteca.getFavoritos());
    }

    private void instances() {
        shadow=new DropShadow();
        bibliotecaController=new BibliotecaController();
        apiController=new APIController();
        biblioteca=new Biblioteca();
        dialogCreation=new DialogCreation();
        alertCreation=new AlertCreation();
        fileController=new FileController();
    }

    private void actions() {

        btnBuscar.setOnAction(event -> {
            Optional<String>idLibro=dialogCreation.crearDialogo("Búsqueda por ID","Introduce el ID del libro:");
            //parseo a long
            if (idLibro.isPresent()) {
                try {
                    //parseo a long
                    long id = Long.parseLong(idLibro.get());
                    String result=apiController.buscarId(id);
                    alertCreation.crearInformation("Busqueda completada",result);
                } catch (NumberFormatException e) {
                    //si el parseo a long falla
                    alertCreation.crearWarning("ID no válido","Debes introducir un número entero válido");
                }
            }else {
                alertCreation.crearWarning("ID no válido","Introduce un id en formato numerico");
            }
        });

        btnGuardar.setOnAction(event -> {
            Optional<String>idLibro=dialogCreation.crearDialogo("Búsqueda por ID","Introduce el ID del libro:");

            //parseo a long
            if (idLibro.isPresent()) {
                try {
                    //parseo a long
                    long id = Long.parseLong(idLibro.get());
                    String result= bibliotecaController.anhadirFavorito(id, biblioteca);
                    alertCreation.crearInformation("Accion completada",result);
                } catch (NumberFormatException e) {
                    //si falla el parseo
                    alertCreation.crearError("ID no válido","Debes introducir un número entero válido");

                }
            }else {
                alertCreation.crearError("Error","Introduce un id");
            }
        });

        btnExportarFav.setOnAction(event -> {
            String result=fileController.exportarFavoritos(biblioteca);
            alertCreation.crearInformation("Accion completada",result);
        });

        btnImportarCat.setOnAction(event -> {
            String result=apiController.importarCatalogo(biblioteca);
            alertCreation.crearInformation("Accion completada",result);
        });

        btnImportarFav.setOnAction(event -> {
            String result=fileController.importarFavoritos(biblioteca);
            alertCreation.crearInformation("Accion completada",result);
        });

        btnEliminar.setOnAction(event->{
            Libro libro=listViewFav.getSelectionModel().getSelectedItem();
            if (libro==null){
                alertCreation.crearError("error","no hay nada seleccionado");
            }else {
                biblioteca.getFavoritos().remove(libro);
                listViewFav.getSelectionModel().select(null);
            }
        });

        linkCerrarSesion.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                stage.show();
                ((Stage) linkCerrarSesion.getScene().getWindow()).close();
            } catch (IOException e) {
                alertCreation.crearError("Error", "Error en la carga de la escena");
            }
        });

        //sombras
        btnBuscar.setOnMouseEntered(new ManejoRaton());
        btnGuardar.setOnMouseEntered(new ManejoRaton());
        btnImportarFav.setOnMouseEntered(new ManejoRaton());
        btnExportarFav.setOnMouseEntered(new ManejoRaton());
        btnImportarCat.setOnMouseEntered(new ManejoRaton());
        btnBuscar.setOnMouseExited(new ManejoRaton());
        btnGuardar.setOnMouseExited(new ManejoRaton());
        btnImportarFav.setOnMouseExited(new ManejoRaton());
        btnExportarFav.setOnMouseExited(new ManejoRaton());
        btnImportarCat.setOnMouseExited(new ManejoRaton());

        //mostrar lista favoritos
        checkVerFav.selectedProperty().addListener((observable, oldValue, newValue)->{
            if (newValue){
                borderGeneral.setRight(vBoxFavs);
            }else {
                borderGeneral.setRight(null);
            }
        });


    }
    class ManejoRaton implements EventHandler<MouseEvent> {

        @Override
        public void handle(MouseEvent mouseEvent) {
            if (mouseEvent.getEventType()==MouseEvent.MOUSE_ENTERED){
                ((Button)mouseEvent.getSource()).setEffect(shadow);
            }else {
                ((Button)mouseEvent.getSource()).setEffect(null);
            }
        }
    }
}
