// Paquete donde se encuentran los DTOs (Data Transfer Objects) del microservicio
package com.prueba.microservicio_banco.dto;

// Lombok para generar automáticamente getters, setters, toString, equals y hashCode
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class MovimientoDTO {

    // Fecha y hora del movimiento
    private LocalDateTime fecha;

    // Tipo de movimiento
    private String tipoMovimiento;

    // Valor del movimiento
    private Double valor;

    // Saldo disponible en la cuenta después del movimiento
    private Double saldoDisponible;
}
