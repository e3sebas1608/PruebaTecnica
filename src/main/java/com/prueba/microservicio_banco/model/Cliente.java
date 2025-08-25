package com.prueba.microservicio_banco.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import lombok.EqualsAndHashCode;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Data
@Entity
@Table(name = "clientes") // Nombre de la tabla en la BD
@EqualsAndHashCode(callSuper = false)
public class Cliente extends Persona {

    // Identificador Unico, No Nulo
    @Column(nullable = false, unique = true)
    private String clienteId;

    //Contraseña No Nula
    @Column(nullable = false)
    private String contrasena;

    //Estado No Nula
    @Column(nullable = false)
    private boolean estado;

    // Relación con cuentas Uno a Muchos
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Cuenta> cuentas = new ArrayList<>();

    //Constructores Vacio
    public Cliente() {
    }

    //Constructor
    public Cliente(String nombre, String genero, int edad, String identificacion, String direccion, String telefono,
                   String clienteId, String contrasena, boolean estado) {

        super(nombre, genero, edad, identificacion, direccion, telefono); 

        this.clienteId = clienteId;
        this.contrasena = contrasena;
        this.estado = estado;
    }

    
    // Métodos para Relacion Con Cuentas
    public void addCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
        cuenta.setCliente(this);
    }

    public void removeCuenta(Cuenta cuenta) {
        cuentas.remove(cuenta);
        cuenta.setCliente(null);
    }
}
