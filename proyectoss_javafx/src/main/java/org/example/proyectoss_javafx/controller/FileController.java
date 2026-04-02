package org.example.proyectoss_javafx.controller;

import org.example.proyectoss_javafx.model.Biblioteca;
import org.example.proyectoss_javafx.model.Libro;

import java.io.*;

public class FileController {
    public String exportarFavoritos(Biblioteca biblioteca) {
        String path = "src/main/resources/favoritos.obj";
        //creo el archivo
        File file = new File(path);
        //creo el objectoutputstream
        ObjectOutputStream objectOutputStream = null;
        if (biblioteca.getFavoritos().isEmpty()) {
            return ("no hay libros favoritos todavia");
        }
        try {
            objectOutputStream = new ObjectOutputStream(new FileOutputStream(file));
            for (Libro libro : biblioteca.getFavoritos()) {
                objectOutputStream.writeObject(libro);
            }
            return ("lista de favoritos exportada correctamente");
        } catch (IOException e) {
            return ("error en la escritura del fichero");
        } finally {
            try {
                objectOutputStream.close();
            } catch (IOException | NullPointerException e) {
                return ("error en el cerrado");
            }
        }
    }

    public String importarFavoritos(Biblioteca biblioteca) {
        String path = "src/main/resources/favoritos.obj";
        File file = new File(path);
        ObjectInputStream objectInputStream = null;
//si no hay fichero le digo que no haga nada
        if (!file.exists()) {
            return ("fichero no creado");
        }
//dejo en blanco favoritos
        biblioteca.getFavoritos().clear();
        try {
            objectInputStream = new ObjectInputStream(new FileInputStream(file));

            while (true) { // bucle
                try {
                    //creo un libro de cada objeto en el fichero
                    Libro libro = (Libro) objectInputStream.readObject();
                    biblioteca.getFavoritos().add(libro);
                } catch (EOFException e) {
                    // ya no quedan más libros en el fichero
                    break;
                }
            }
            return ("favoritos importados correctamente");
            //biblioteca.getFavoritos().forEach(System.out::println);

        } catch (IOException e) {
            return ("error de lectura del fichero");
        } catch (ClassNotFoundException e) {
            return ("clase Libro no encontrada");
        } finally {
            try {
                objectInputStream.close();
            } catch (IOException |NullPointerException e) {
                return ("error en el cerrado");
            }
        }
    }
}
