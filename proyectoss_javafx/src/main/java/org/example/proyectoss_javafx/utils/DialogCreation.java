package org.example.proyectoss_javafx.utils;

import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class DialogCreation {

    public Optional<String> crearDialogo(String header, String content){
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText(header);
        dialog.setContentText(content);
        return dialog.showAndWait();
    }

    public DialogCreation() {
    }
}
