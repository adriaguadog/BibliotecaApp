package org.example.proyectoss_javafx.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.proyectoss_javafx.model.Usuario;

public class DataSet {

    static public ObservableList<Usuario> listaUsuarios= FXCollections.observableArrayList(
            new Usuario("admin", "admin", "111", "admin", "masculino", "admin", 99)
            //usuario por defectoue
    );
    //accesible sin crear objeto
}
