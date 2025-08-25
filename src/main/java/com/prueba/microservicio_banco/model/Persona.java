package com.prueba.microservicio_banco.model;

import jakarta.persistence.*;
import lombok.Data;

// Clase Base Persona
// Servira de Herencia para Cliente
@Entity
// Subclases tendran su propia tabla, unidas a Persona.
@Inheritance(strategy = InheritanceType.JOINED) 
@Data
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Identificador o Primary Key
    private Long id;

    //Nombre No Nulo - Maximo 100 Caracteres
    @Column(nullable = false, length = 100)
    private String nombre;

    //Genero No Nulo - Maximo 20 Caracteres
    @Column(nullable = false, length = 20)
    private String genero;

    //Edad No Nulo - Entero
    @Column(nullable = false)
    private int edad;

    //Identificacion No Nulo - Unico- Maximo 10 Caracteres
    @Column(nullable = false, unique = true, length = 10)
    private String identificacion;

    //Direccion No Nulo - Maximo 200 Caracteres
    @Column(nullable = false, length = 200)
    private String direccion;

    //Telefono No Nulo - Maximo 15 Caracteres
    @Column(nullable = false, length = 15)
    private String telefono;

    // Constructor Vacio
    public Persona() {
    }

    public Persona(String nombre, String genero, int edad, String identificacion, String direccion, String telefono) {
        this.nombre = nombre;
        this.genero = genero;
        this.edad = edad;
        this.identificacion = identificacion;
        this.direccion = direccion;
        this.telefono = telefono;
    }

}
