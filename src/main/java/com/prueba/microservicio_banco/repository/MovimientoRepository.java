// Paquete donde se ubica el repository de Movimientos
package com.prueba.microservicio_banco.repository;

import com.prueba.microservicio_banco.model.Movimiento;

// Importamos JpaRepository para heredar métodos CRUD
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Indicamos que esta interfaz es un bean de Spring encargado del acceso a datos
@Repository
public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    // Metodo Personalizado
    // Buscar movimientos de una cuenta
    List<Movimiento> findByCuentaId(Long cuentaId);
}
