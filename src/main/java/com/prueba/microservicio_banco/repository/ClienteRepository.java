// Paquete donde se ubica el repository de Cliente
package com.prueba.microservicio_banco.repository;

import com.prueba.microservicio_banco.model.Cliente;

// Importamos JpaRepository para heredar métodos CRUD
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

// Indicamos que esta interfaz es un bean de Spring encargado del acceso a datos
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {


    // Método personalizado:
    // Busca un Cliente por su clienteId 
    Cliente findByClienteId(String clienteId);
}
