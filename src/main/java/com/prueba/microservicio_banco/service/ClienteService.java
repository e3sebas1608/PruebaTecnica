// Paquete donde se encuentra la capa de servicio para Cliente
package com.prueba.microservicio_banco.service;

// Se importa la entidad Cliente
import com.prueba.microservicio_banco.model.Cliente;

// Se importa el repository de Cliente para acceder a la BD
import com.prueba.microservicio_banco.repository.ClienteRepository;

// Servicio de Spring
import org.springframework.stereotype.Service;

// Importamos List y Optional para los métodos de retorno
import java.util.List;
import java.util.Optional;

// Servicio de negocio de Spring
@Service
public class ClienteService {

    // Operaciones CRUD
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Método para crear o actualizar un cliente
    public Cliente guardarCliente(Cliente cliente) {
        // Guarda el cliente en la base de datos y retorna el objeto guardado
        return clienteRepository.save(cliente);
    }

    // Método para listar todos los clientes
    public List<Cliente> listarClientes() {
        // Retorna todos los clientes en la BD
        return clienteRepository.findAll();
    }

    // Método para buscar un cliente por su Id
    public Optional<Cliente> buscarPorId(Long id) {
        // Retorna un Optional, puede contener un Cliente o estar vacío si no existe
        return clienteRepository.findById(id);
    }

    // Método para buscar un cliente por su clienteId
    public Cliente buscarPorClienteId(String clienteId) {
        // Retorna el cliente que tenga ese clienteId
        return clienteRepository.findByClienteId(clienteId);
    }

    // Método para eliminar un cliente por su ID
    public void eliminarCliente(Long id) {
        // Borra el cliente de la base de datos
        clienteRepository.deleteById(id);
    }
}
