// Paquete donde se encuentra el controlador de las cuentas
package com.prueba.microservicio_banco.controller;

import com.prueba.microservicio_banco.model.Cuenta;

import com.prueba.microservicio_banco.service.CuentaService;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

// controlador REST 
@RestController

// URL base 
@RequestMapping("/cuentas")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    //  POST: crear una nueva cuenta
    @PostMapping
    public ResponseEntity<Cuenta> crearCuenta(@RequestBody Cuenta cuenta) {
        return ResponseEntity.ok(cuentaService.guardarCuenta(cuenta));
    }

    //  GET: devuelve todas las cuentas
    @GetMapping
    public ResponseEntity<List<Cuenta>> listarCuentas() {
        return ResponseEntity.ok(cuentaService.listarCuentas());
    }

    //  GET: buscar cuenta por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> buscarPorId(@PathVariable Long id) {
        // Si existe la cuenta la devuelve, caso contrario retorna 404 Not Found
        return cuentaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  GET: buscar todas las cuentas de un cliente específico
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Cuenta>> buscarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(cuentaService.buscarPorCliente(clienteId));
    }

    //  PUT: actualizar cuenta existente
    @PutMapping("/{id}")
    public ResponseEntity<Cuenta> actualizarCuenta(@PathVariable Long id, @RequestBody Cuenta cuenta) {
        // se verifica si existe la cuenta
        return cuentaService.buscarPorId(id)
                .map(c -> {
                    cuenta.setId(c.getId());
                    return ResponseEntity.ok(cuentaService.guardarCuenta(cuenta));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    //  DELETE: eliminar cuenta por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCuenta(@PathVariable Long id) {
        cuentaService.eliminarCuenta(id);
        return ResponseEntity.noContent().build();
    }
}
