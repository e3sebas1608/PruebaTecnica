// Paquete donde se encuentra el controlador ClienteController
package com.prueba.microservicio_banco.controller;

import com.prueba.microservicio_banco.model.Cliente;

import com.prueba.microservicio_banco.service.ClienteService;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controlador REST
@RestController

// URL base
@RequestMapping("/clientes")  
public class ClienteController {

    private final ClienteService clienteService;

    // Constructor que recibe ClienteService
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // POST: crear un nuevo cliente
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente cliente) {
        // Guardamos el cliente recibido en la BD
        Cliente nuevoCliente = clienteService.guardarCliente(cliente);
        // Devolvemos respuesta con el cliente creado
        return ResponseEntity.ok(nuevoCliente);
    }

    // GET: listar todos los clientes
    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {
        // Devuelve la lista de clientes
        return ResponseEntity.ok(clienteService.listarClientes());
    }

    // GET: buscar cliente por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        // Busca cliente por ID si existe lo devuelve
        return clienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  PUT: actualizar cliente 
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
        // Se Verifica si existe el cliente con ese ID
        return clienteService.buscarPorId(id)
                .map(c -> {
                    // Mismo ID en la actualización
                    cliente.setClienteId(c.getClienteId());
                    // Se guarda los cambios
                    return ResponseEntity.ok(clienteService.guardarCliente(cliente));
                })
                // Error si no hay
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: eliminar cliente por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        // Se elimina el cliente por su ID
        clienteService.eliminarCliente(id);
        
        return ResponseEntity.noContent().build();
    }
}
