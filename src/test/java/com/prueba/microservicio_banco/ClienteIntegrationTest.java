package com.prueba.microservicio_banco;

import com.prueba.microservicio_banco.model.Cliente;
import com.prueba.microservicio_banco.model.Cuenta;
import com.prueba.microservicio_banco.repository.ClienteRepository;
import com.prueba.microservicio_banco.repository.CuentaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ClienteIntegrationTest {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private CuentaRepository cuentaRepository;


    @Test
    void testFlujoCompletoBanco() {

        // =========================
        // Creación de clientes
        // =========================

        Cliente cliente1 = new Cliente();
        cliente1.setClienteId("C001");
        cliente1.setNombre("Jose Lema");
        cliente1.setDireccion("Otavalo sn y principal");
        cliente1.setTelefono("098254785");
        cliente1.setContrasena("1234"); 
        cliente1.setEstado(true);
        cliente1.setIdentificacion("1234567890");
        cliente1.setGenero("Masculino");

        Cliente cliente2 = new Cliente();
        cliente2.setClienteId("C002");
        cliente2.setNombre("Marianela Montalvo");
        cliente2.setDireccion("Amazonas y NNUU");
        cliente2.setTelefono("097548965");
        cliente2.setContrasena("5678"); 
        cliente2.setEstado(true);     
        cliente2.setIdentificacion("1234567892");  
        cliente2.setGenero("Femenino");

        Cliente cliente3 = new Cliente();
        cliente3.setClienteId("C003");
        cliente3.setNombre("Juan Osorio");
        cliente3.setDireccion("13 junio y Equinoccial");
        cliente3.setTelefono("098874587");
        cliente3.setContrasena("1245"); 
        cliente3.setEstado(true);   
        cliente3.setIdentificacion("1234567891");    
        cliente3.setGenero("Masculino");



        clienteRepository.saveAll(List.of(cliente1, cliente2, cliente3));

        // =========================
        // Creación de cuentas
        // =========================

        Cuenta cuenta1 = new Cuenta(null, "478758", "Ahorro", 2000.0, true, cliente1, null);
        Cuenta cuenta2 = new Cuenta(null, "225487", "Corriente", 100.0, true, cliente2, null);
        Cuenta cuenta3 = new Cuenta(null, "495878", "Ahorros", 0.0, true, cliente3, null);
        Cuenta cuenta4 = new Cuenta(null, "496825", "Ahorros", 540.0, true, cliente2, null);
        Cuenta cuenta5 = new Cuenta(null, "585545", "Corriente", 1000.0, true, cliente1, null); // nueva cuenta Jose Lema

        cuentaRepository.saveAll(List.of(cuenta1, cuenta2, cuenta3, cuenta4, cuenta5));



        // =========================
        // Validaciones finales
        // =========================

        // Validar que todos los clientes existen
        assertEquals(3, clienteRepository.count(), "Debe haber 3 clientes");

        // Validar cuentas
        assertEquals(5, cuentaRepository.count(), "Debe haber 5 cuentas");

    }
}
