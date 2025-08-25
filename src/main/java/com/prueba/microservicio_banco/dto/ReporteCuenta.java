// Paquete donde se encuentran los DTOs (Data Transfer Objects) del microservicio
package com.prueba.microservicio_banco.dto;

// Lombok para generar automáticamente getters, setters, toString, equals y hashCode
import lombok.Data;

import java.util.List;


@Data
public class ReporteCuenta {

    // ID de la cuenta
    private Long cuentaId;

    // Tipo de cuenta
    private String tipoCuenta;

    // Saldo inicial de la cuenta
    private Double saldoInicial;

    // Estado de la cuenta 
    private Boolean estado;

    // Lista de movimientos asociados 
    private List<MovimientoDTO> movimientos;
}
