// Paquete donde se encuentra el controlador de reportes
package com.prueba.microservicio_banco.controller;

import com.prueba.microservicio_banco.dto.ReporteCuenta;

import com.prueba.microservicio_banco.service.ReporteService;

import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

import java.util.List;

// Controlador REST
@RestController

//URL base 
@RequestMapping("/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    //  GET: obtener un reporte de cuentas filtrado por cliente y rango de fechas
    @GetMapping
    public ResponseEntity<?> obtenerReporte(
            // Parámetro obligatorio: ID del cliente
            @RequestParam Long clienteId,
            
            // Parámetro obligatorio: fecha de inicio del rango (con formato: yyyy-MM-dd)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            
            // Parámetro obligatorio: fecha de fin del rango (con formato: yyyy-MM-dd)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        try {
            // Llamamos al servicio para generar el reporte con los parámetros dados
            List<ReporteCuenta> reporte = reporteService.generarReporte(clienteId, fechaInicio, fechaFin);
            
            return ResponseEntity.ok(reporte);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
