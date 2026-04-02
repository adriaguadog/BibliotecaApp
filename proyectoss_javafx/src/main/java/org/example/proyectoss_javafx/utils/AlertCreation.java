package org.example.proyectoss_javafx.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class AlertCreation {

    public AlertCreation() {
    }

    public void crearWarning(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING); //ventana de dialogo
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public void crearInformation(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION); //ventana de dialogo
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public void crearError(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR); //ventana de dialogo
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    }

