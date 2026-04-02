package org.example.proyectoss_javafx.controller;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.proyectoss_javafx.HelloApplication;
import org.example.proyectoss_javafx.data.DataSet;
import org.example.proyectoss_javafx.model.Usuario;
import org.example.proyectoss_javafx.utils.AlertCreation;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FormController implements Initializable {
    @FXML
    private BorderPane border;

    @FXML
    private Button btnEnviar;

    @FXML
    private Button btnRes;

    @FXML
    private GridPane grid;

    @FXML
    private GridPane grid2;

    @FXML
    private RadioButton radioHombre;

    @FXML
    private RadioButton radioMujer;

    @FXML
    private Spinner<Integer> spinnerEdad;
    private SpinnerValueFactory modelEdad; //spinner necesita un modelo

    @FXML
    private TextField txtApellidos;

    @FXML
    private TextField txtDni;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPassword;

    @FXML
    private Text txtTitulo;

    private DropShadow shadow;

    private ToggleGroup toggle;//para controlar que cuando se seleccione un radio se deseleccione
    //el otro

    private AlertCreation alertCreation;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        instances();
        initGUI();
        actions();

    }

    private void initGUI() {
        //configuraciones presentes de primeras
        toggle.getToggles().addAll(radioHombre, radioMujer);
        radioHombre.setSelected(true);//seleccionado por defecto
        spinnerEdad.setValueFactory(modelEdad);
    }

    public void actions(){
        btnRes.setOnAction(event -> {
            txtNombre.clear();
            txtApellidos.clear();
            txtDni.clear();
            txtEmail.clear();
            txtPassword.clear();
            spinnerEdad.getValueFactory().setValue(1);
            radioHombre.setSelected(true);
        });
        btnEnviar.setOnAction(event -> {
            if (txtNombre.getText().isEmpty()||txtApellidos.getText().isEmpty()||
                    txtDni.getText().isEmpty()||txtEmail.getText().isEmpty()||
                    txtPassword.getText().isEmpty()||toggle.getSelectedToggle()==null||spinnerEdad.getValue()==null){
                alertCreation.crearWarning("Faltan datos","Comprueba todos los datos");

            }else {
                String nombre=txtNombre.getText();
                String apellidos=txtApellidos.getText();
                String dni=txtDni.getText();
                String email=txtEmail.getText();
                int edad=spinnerEdad.getValue();
                String sexo=((RadioButton)toggle.getSelectedToggle()).getText();
                String password= txtPassword.getText();

                Usuario usuario=new Usuario(nombre, apellidos, dni, email, sexo, password, edad);
                DataSet.listaUsuarios.add(usuario);


               alertCreation.crearInformation("Usuario registrado","Registro completado");

               //redirijo al login
                Stage stage=new Stage();
                try {
                    FXMLLoader loader=new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
                    Scene scene = new Scene(loader.load());
                    stage.setScene(scene);
                    stage.show();
                    ((Stage)btnEnviar.getScene().getWindow()).close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }


        });
        btnEnviar.setOnMouseEntered(new ManejoRaton()); //se ejecutara el metodo handle de esta clase
        btnRes.setOnMouseEntered(new ManejoRaton());
        btnEnviar.setOnMouseExited(new ManejoRaton());
        btnRes.setOnMouseExited(new ManejoRaton());

    }

    private void instances(){
        //para inicializar todos los elementos que no sean graficos
        alertCreation=new AlertCreation();
        shadow=new DropShadow();
        toggle=new ToggleGroup();
        modelEdad=new SpinnerValueFactory.IntegerSpinnerValueFactory(0,110,1);//minimo maximo e incremento
    }

    //voy a crear una clase anidada que maneje los eventos de raton

    class ManejoRaton implements EventHandler<MouseEvent> {

        @Override
        public void handle(MouseEvent mouseEvent) {
            //poner hover sombra
            if (mouseEvent.getEventType()==MouseEvent.MOUSE_ENTERED){
                ((Button)mouseEvent.getSource()).setEffect(shadow);
            }else {
                //quitar sombra
                ((Button)mouseEvent.getSource()).setEffect(null);
            }
        }
    }
}

