package org.example.proyectoss_javafx.controller;

import org.example.proyectoss_javafx.model.Biblioteca;
import org.example.proyectoss_javafx.model.Libro;

import java.io.*;
import java.util.List;


public class BibliotecaController {

    public String anhadirFavorito(long id, Biblioteca biblioteca) {
        //importarCatalogo(biblioteca);
        List<Libro> catalogo = biblioteca.getCatalogo();
        if (catalogo.isEmpty()) {
            return ("el catalogo esta vacio");
        }
        //cojo el catalogo de la biblioteca y
        for (Libro libro : catalogo) {
            if (libro.getId() == id) {
                System.out.println(libro);
                if (biblioteca.getFavoritos().contains(libro)) {
                    return ("libro ya existente en lista favoritos");
                } else {
                    biblioteca.getFavoritos().add(libro);
                    return ("agregado correctamente a favoritos");
                }
            }
        }
        return ("no se ha encontrado el libro");
    }
    }

