package com.prueba.microservicio_banco.model; 
// Paquete donde se encuentra la clase Movimiento

import jakarta.persistence.*; 
// Anotaciones de JPA para mapear esta clase como entidad de BD

import lombok.Data;               
// Lombok: genera getters, setters, toString, equals, hashCode automáticamente

import java.time.LocalDateTime;  
// Clase para manejar fecha y hora exacta del movimiento

import com.fasterxml.jackson.annotation.JsonBackReference; 
// Evita ciclos infinitos en relaciones bidireccionales (lado hijo en la relación con Cuenta)

@Entity 
// Marca la clase como entidad JPA
@Table(name = "movimientos") 
// Nombre de la tabla en la BD
@Data   
// Lombok: getters, setters, toString, equals, hashCode
public class Movimiento {

    // Identificador o Clave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    // Autoincremental en la BD
    private Long id; // Identificador único del movimiento

    // Fecha y hora en que se realizó el movimiento - No Nulo
    @Column(nullable = false)
    private LocalDateTime fecha; 

    // Tipo de movimiento - No Nulo
    @Column(nullable = false)
    private String tipoMovimiento; 

    // Cantidad de dinero que se movió - No Nulo
    @Column(nullable = false)
    private Double valor; 

    // Saldo de la cuenta después del movimiento
    @Column(nullable = false)
    private Double saldoDisponible; 

    // Relación Muchos a Uno con Cuenta
    @ManyToOne 
    @JoinColumn(name = "cuenta_id", nullable = false) 

    // Evita recursión infinita en la serialización JSON
    @JsonBackReference 
    
    private Cuenta cuenta; 
}
