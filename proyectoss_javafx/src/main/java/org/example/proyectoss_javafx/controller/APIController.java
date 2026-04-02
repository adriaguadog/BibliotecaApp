package org.example.proyectoss_javafx.controller;

import com.google.gson.Gson;
import javafx.scene.control.Alert;
import org.example.proyectoss_javafx.model.Biblioteca;
import org.example.proyectoss_javafx.model.Libro;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

public class APIController {
    private String urlBase= "https://stephen-king-api.onrender.com/api/";

    public String importarCatalogo(Biblioteca biblioteca){
        String url= urlBase+"books";
        try {
            //creo el cliente
            HttpClient client=HttpClient.newHttpClient();
            //creo la request
            HttpRequest request= HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
            //creo la respuesta
            HttpResponse<String> response= client.send(request, HttpResponse.BodyHandlers.ofString());
            //System.out.println(response.body());
            //creo el JSONObject
            JSONObject objectLibros=new JSONObject(response.body());
            //cojo el JSONArray dentro de JSONObject
            JSONArray arrayLibros=objectLibros.getJSONArray("data");
            Gson gson=new Gson();
            //recorro y convierto cada JSONObject dentro del array en un java object con gson
            for (int i = 0; i < arrayLibros.length(); i++) {
                JSONObject JSONlibro=arrayLibros.getJSONObject(i);
                Libro libro=gson.fromJson(JSONlibro.toString(), Libro.class);
                biblioteca.getCatalogo().add(libro);
            }
            return ("Catalogo importado correctamente");
        } catch (IOException e) {
            return ("Problema de conexion");
        } catch (InterruptedException e) {
            return ("Hilo interrumpido");
        }
    }

    public String buscarId(long id){
        //he interpretado por el enunciado que no debo buscar en mi biblioteca el libro por id
        //sino que debo de hacer otra peticion api
        String url= String.format(urlBase+"/book/%d", id);
        Libro libro=new Libro();
        try {
            //creo el cliente
            HttpClient client=HttpClient.newHttpClient();
            //creo la request
            HttpRequest request= HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
            //creo la respuesta
            HttpResponse<String> response= client.send(request, HttpResponse.BodyHandlers.ofString());
            //System.out.println(response.body());
            //creo jsonobject de la respuesta
            JSONObject JSONdata=new JSONObject(response.body());
            if (JSONdata.isNull("data")) {
                //si no obtengo ningun objeto con esta key
                return "No se ha encontrado ningún libro con ese ID";
            }
            //obtengo el JSONObject de clave data
            JSONObject JSONlibro=JSONdata.getJSONObject("data");
            Gson gson=new Gson();
            libro=gson.fromJson(JSONlibro.toString(), Libro.class);
            //System.out.println(libro.toString());
        } catch (IOException e) {
            return ("Problema de conexion");
        } catch (InterruptedException e) {
            return ("Hilo interrumpido");
        }
       return libro.toString();
    }
}
