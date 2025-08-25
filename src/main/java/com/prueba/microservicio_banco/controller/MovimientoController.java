// Paquete donde se encuentra el controlador de movimientos
package com.prueba.microservicio_banco.controller;

import com.prueba.microservicio_banco.model.Movimiento;

import com.prueba.microservicio_banco.service.MovimientoService;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

// controlador REST
@RestController

// URL base
@RequestMapping("/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;


    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    //  POST: registrar un nuevo movimiento
    @PostMapping
    public ResponseEntity<?> crearMovimiento(@RequestBody Movimiento movimiento) {
        try {
            return ResponseEntity.ok(movimientoService.registrarMovimiento(movimiento));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //  GET: devolver todos los movimientos por Id Cuenta
    @GetMapping("/cuenta/{cuentaId}")
    public ResponseEntity<List<Movimiento>> listarMovimientos(@PathVariable Long cuentaId) {
        return ResponseEntity.ok(movimientoService.listarMovimientosPorCuenta(cuentaId));
    }
}
