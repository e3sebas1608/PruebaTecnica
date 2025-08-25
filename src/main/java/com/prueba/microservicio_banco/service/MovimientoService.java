// Paquete donde se encuentra la capa de servicio para Movimiento
package com.prueba.microservicio_banco.service;

// Se importa las entidades Cuenta y Movimiento
import com.prueba.microservicio_banco.model.Cuenta;
import com.prueba.microservicio_banco.model.Movimiento;

// Se importa los repositories para acceder a la BD
import com.prueba.microservicio_banco.repository.MovimientoRepository;
import com.prueba.microservicio_banco.repository.CuentaRepository;

// Servicio de Spring
import org.springframework.stereotype.Service;

// Manejar la integridad de las operaciones
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// Servicio de negocio de Spring
@Service
public class MovimientoService {

    // Operaciones CRUD
    private final MovimientoRepository movimientoRepository;

    // Validar y actualizar saldo
    private final CuentaRepository cuentaRepository;


    public MovimientoService(MovimientoRepository movimientoRepository, CuentaRepository cuentaRepository) {
        this.movimientoRepository = movimientoRepository;
        this.cuentaRepository = cuentaRepository;
    }

    // Método para registrar un movimiento (depósito o retiro)
    @Transactional
    public Movimiento registrarMovimiento(Movimiento movimiento) throws Exception {
        // Obtener la cuenta asociada al movimiento
        Optional<Cuenta> optionalCuenta = cuentaRepository.findById(movimiento.getCuenta().getId());

        // Validar que la cuenta exista
        if (!optionalCuenta.isPresent()) {
            throw new Exception("Cuenta no encontrada");
        }
        Cuenta cuenta = optionalCuenta.get();

        double saldoActual = cuenta.getSaldoInicial();
        double valor = movimiento.getValor();

        if (movimiento.getTipoMovimiento().equalsIgnoreCase("Deposito")) {
            saldoActual += valor;
        } else if (movimiento.getTipoMovimiento().equalsIgnoreCase("Retiro")) {
            // Validar que haya suficiente saldo
            if (valor > saldoActual) {
                throw new Exception("Saldo no disponible");
            }
            saldoActual -= valor; // Restar del saldo actual
        } else {
            // Tipo de movimiento inválido
            throw new Exception("Tipo de movimiento inválido");
        }

        // Actualizar el saldo 
        cuenta.setSaldoInicial(saldoActual);
        cuentaRepository.save(cuenta);

        // Guardar movimiento
        movimiento.setFecha(LocalDateTime.now()); 
        movimiento.setSaldoDisponible(saldoActual); 

        // Guardar movimiento en la BD
        return movimientoRepository.save(movimiento);
    }

    // Método para listar todos los movimientos de una cuenta específica
    public List<Movimiento> listarMovimientosPorCuenta(Long cuentaId) {
        return movimientoRepository.findByCuentaId(cuentaId);
    }
}
