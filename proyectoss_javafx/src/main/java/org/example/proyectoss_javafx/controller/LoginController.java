package org.example.proyectoss_javafx.controller;

import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.proyectoss_javafx.HelloApplication;
import org.example.proyectoss_javafx.data.DataSet;
import org.example.proyectoss_javafx.model.Biblioteca;
import org.example.proyectoss_javafx.model.Usuario;
import org.example.proyectoss_javafx.utils.AlertCreation;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    AlertCreation alertCreation;
    Biblioteca biblioteca;

    @FXML
    private BorderPane border;

    @FXML
    private Button botonRegistro;

    @FXML
    private Button botonLogin;

    @FXML
    private GridPane grid2;

    @FXML
    private GridPane gridLogin;

    @FXML
    private Text textoRegistro;

    @FXML
    private TextField txtMail;

    @FXML
    private TextField txtPassword;

    @FXML
    private Text txtTituloLogin;
    private DropShadow shadow;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        instances();
        actions();
    }

    private void instances() {
        shadow=new DropShadow();
        alertCreation=new AlertCreation();
        biblioteca=new Biblioteca();
    }

    public void actions(){
        botonLogin.setOnMouseEntered(new ManejoRaton());

        botonLogin.setOnMouseExited(new ManejoRaton());

        botonRegistro.setOnMouseExited(new ManejoRaton());

        botonRegistro.setOnMouseEntered(new ManejoRaton());

        botonRegistro.setOnAction(event -> {
            //quiero cerrar esta ventana y abrir el formulario de registro
            Stage stage=new Stage();
            try {
                FXMLLoader loader=new FXMLLoader(HelloApplication.class.getResource("form-view.fxml"));
                Scene scene=new Scene(loader.load());
                stage.setScene(scene);
                stage.show();
                ((Stage)botonLogin.getScene().getWindow()).close();
            } catch (IOException e) {
                alertCreation.crearError("Error","Error en la carga de la escena");
            }

        });

        botonLogin.setOnAction(event -> {
            boolean encontrado=false;
            if (txtMail.getText().isEmpty()||txtPassword.getText().isEmpty()){
                alertCreation.crearError("Datos incompletos","Rellene todos los campos");

            }else {
                String mail = txtMail.getText();
                String password = txtPassword.getText();

                //buscar usuario con ese mail y contrasenha
                for (Usuario usuario : DataSet.listaUsuarios) {
                    encontrado = false;

                    //si existe un usuario con ese mail y password
                    if (usuario.getEmail().equals(mail) && usuario.getPassword().equals(password)) {
                        encontrado = true;
                        //creo una ventana
                        Stage stage = new Stage();
                        //creo la escena
                        try {
                            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("menu-view.fxml"));
                            Scene scene = new Scene(loader.load());
                            stage.setScene(scene);
                            stage.show();
                            ((Stage) botonLogin.getScene().getWindow()).close();
                            break;
                        } catch (IOException e) {
                            alertCreation.crearError("Error", "Error en la carga de la escena");
                        }
                    }
                }
                if (!encontrado){
                    alertCreation.crearError("Error", "usuario o contrasenha incorrectos");
                }
            }
        });
    }

    class ManejoRaton implements EventHandler<MouseEvent> {

        @Override
        public void handle(MouseEvent mouseEvent) {
            if (mouseEvent.getEventType()==MouseEvent.MOUSE_ENTERED){
                ((Button)mouseEvent.getSource()).setEffect(shadow);
            } else {
                ((Button)mouseEvent.getSource()).setEffect(null);
            }
        }
    }

}
