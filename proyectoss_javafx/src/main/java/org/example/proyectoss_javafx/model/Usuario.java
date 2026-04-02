package org.example.proyectoss_javafx.model;

import javafx.scene.control.RadioButton;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class Usuario {

    private String nombre, apellidos, dni, email, sexo, password;
    private int edad;

    public Usuario(String nombre, String apellidos, String dni, String email, String sexo, String password, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.email = email;
        this.sexo = sexo;
        this.password = password;
        this.edad = edad;
    }
}
