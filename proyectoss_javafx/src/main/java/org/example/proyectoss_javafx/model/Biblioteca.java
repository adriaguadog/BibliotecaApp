package org.example.proyectoss_javafx.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter

public class Biblioteca {


    private List<Libro> catalogo;
    private ObservableList <Libro> favoritos;


    public Biblioteca() {
        catalogo=new ArrayList<>();
        favoritos= FXCollections.observableArrayList();
    }
}
