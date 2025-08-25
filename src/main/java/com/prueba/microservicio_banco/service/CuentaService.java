// Paquete donde se encuentra la capa de servicio para Cuenta
package com.prueba.microservicio_banco.service;

// Se importa la entidad Cuenta
import com.prueba.microservicio_banco.model.Cuenta;

// Se importa el repository de Cuenta para acceder a la BD
import com.prueba.microservicio_banco.repository.CuentaRepository;

// Servicio de Spring
import org.springframework.stereotype.Service;

// Se importa List y Optional para los métodos de retorno
import java.util.List;
import java.util.Optional;

// Servicio de negocio de Spring
@Service
public class CuentaService {

    // Operaciones CRUD
    private final CuentaRepository cuentaRepository;


    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    // Método para crear o actualizar una cuenta
    public Cuenta guardarCuenta(Cuenta cuenta) {
        return cuentaRepository.save(cuenta);
    }

    // Método para listar todas las cuentas
    public List<Cuenta> listarCuentas() {
        return cuentaRepository.findAll();
    }

    // Método para buscar una cuenta por su ID
    public Optional<Cuenta> buscarPorId(Long id) {
        return cuentaRepository.findById(id);
    }

    // Método para buscar todas las cuentas de un cliente específico
    public List<Cuenta> buscarPorCliente(Long clienteId) {
        return cuentaRepository.findByClienteId(clienteId);
    }

    // Método para eliminar una cuenta por su ID
    public void eliminarCuenta(Long id) {
        cuentaRepository.deleteById(id);
    }
}
