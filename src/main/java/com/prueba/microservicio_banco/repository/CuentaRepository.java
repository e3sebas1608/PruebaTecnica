// Paquete donde se ubica el repository de Cuenta
package com.prueba.microservicio_banco.repository;

import com.prueba.microservicio_banco.model.Cuenta;

// Importamos JpaRepository para heredar métodos CRUD
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

// Indicamos que esta interfaz es un bean de Spring encargado del acceso a datos
@Repository
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    // Método personalizado
    // Se busca todas las cuentas asociadas a un cliente por su ID
    List<Cuenta> findByClienteId(Long clienteId);
}
