package com.prueba.microservicio_banco.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonBackReference; 
// Evita ciclos infinitos en relaciones bidireccionales (lado hijo)

import com.fasterxml.jackson.annotation.JsonManagedReference; 
// Evita ciclos infinitos (lado padre)

import jakarta.persistence.*; 
// Anotaciones JPA para mapear a la base de datos

import lombok.AllArgsConstructor; 
// Constructor con todos los atributos

import lombok.Data;               
// Genera getters, setters, toString, equals, hashCode

import lombok.NoArgsConstructor;  
// Constructor vacío (necesario para JPA)

@Entity 
// Marca la clase como entidad JPA
@Table(name = "cuentas")
@Data   
// Lombok: getters, setters, toString, equals, hashCode
@NoArgsConstructor 
// Constructor vacío
@AllArgsConstructor 
// Constructor con todos los atributos

public class Cuenta {

     // Identificador o Clave primaria

    @Id

    // Autoincremental en la BD
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; // Identificador único de la cuenta

    // Número único de la cuenta - Unico - No Nulo
    @Column(nullable = false, unique = true)
    private String numeroCuenta;  

    // Tipo de cuenta No Nulo
    @Column(nullable = false)
    private String tipoCuenta;

    // Saldo Inicial
    private Double saldoInicial;  // Saldo con el que se creó la cuenta

    // Estado de la cuenta No Nulo
    @Column(nullable = false)
    private Boolean estado;       

    // Muchas cuentas pertenecen a un cliente
    @ManyToOne 
    @JoinColumn(name = "cliente_id", nullable = false) 

    @JsonBackReference // Evita recursión infinita en la relación con Cliente
    
    private Cliente cliente; // Cliente al que pertenece la cuenta

    @OneToMany(mappedBy = "cuenta", cascade = CascadeType.ALL, orphanRemoval = true) // Una cuenta puede tener muchos movimientos
    @JsonManagedReference // Relación padre-hijo para JSON
    private List<Movimiento> movimientos; // Lista de movimientos asociados a la cuenta
}
