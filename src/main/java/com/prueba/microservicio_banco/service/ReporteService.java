// Paquete donde se encuentra la capa de servicio para Reportes
package com.prueba.microservicio_banco.service;

// Se importa DTOs para manejar datos de movimientos y reportes
import com.prueba.microservicio_banco.dto.MovimientoDTO;
import com.prueba.microservicio_banco.dto.ReporteCuenta;

// Se importa entidad Cliente
import com.prueba.microservicio_banco.model.Cliente;

// Se importa repository para acceder a la base de datos
import com.prueba.microservicio_banco.repository.ClienteRepository;

// Servicio de Spring
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

// Servicio de negocio de Spring
@Service
public class ReporteService {

    // Cliente Repository para acceder a los datos del cliente y sus cuentas
    private final ClienteRepository clienteRepository;


    public ReporteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Método para generar reporte de un cliente en un rango de fechas
    public List<ReporteCuenta> generarReporte(Long clienteId, LocalDate fechaInicio, LocalDate fechaFin) throws Exception {
        // Buscar cliente por ID
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new Exception("Cliente no encontrado"));

        // Para cada cuenta del cliente
        return cliente.getCuentas().stream().map(cuenta -> {
            // Crear DTO de reporte de cuenta
            ReporteCuenta dto = new ReporteCuenta();
            dto.setCuentaId(cuenta.getId()); // ID de la cuenta
            dto.setTipoCuenta(cuenta.getTipoCuenta()); // Tipo de cuenta (Ahorros, Corriente, etc.)
            dto.setSaldoInicial(cuenta.getSaldoInicial()); // Saldo inicial de la cuenta
            dto.setEstado(cuenta.getEstado()); // Estado de la cuenta (activa/inactiva)

            // Filtrar movimientos de la cuenta dentro del rango de fechas
            List<MovimientoDTO> movimientos = cuenta.getMovimientos().stream()
                    .filter(mov -> !mov.getFecha().isBefore(fechaInicio.atStartOfDay()) &&
                                   !mov.getFecha().isAfter(fechaFin.atTime(LocalTime.MAX)))
                    .map(mov -> {
                        // Convertir cada movimiento a MovimientoDTO
                        MovimientoDTO mDto = new MovimientoDTO();
                        mDto.setFecha(mov.getFecha()); // Fecha y hora del movimiento
                        mDto.setTipoMovimiento(mov.getTipoMovimiento()); // Tipo: Depósito o Retiro
                        mDto.setValor(mov.getValor()); // Valor del movimiento
                        mDto.setSaldoDisponible(mov.getSaldoDisponible()); // Saldo luego del movimiento
                        return mDto;
                    })
                    .collect(Collectors.toList());

            // Asignar lista de movimientos al DTO de la cuenta
            dto.setMovimientos(movimientos);

            // Retornar DTO de la cuenta
            return dto;
        }).collect(Collectors.toList()); // Retornar lista de DTOs de cuentas
    }
}
