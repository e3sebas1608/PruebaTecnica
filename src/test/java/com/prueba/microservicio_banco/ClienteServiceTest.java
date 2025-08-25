package com.prueba.microservicio_banco;

import com.prueba.microservicio_banco.model.Cliente;
import com.prueba.microservicio_banco.repository.ClienteRepository;
import com.prueba.microservicio_banco.service.ClienteService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository; // Simula la base de datos para pruebas

    @InjectMocks
    private ClienteService clienteService; // Servicio real que vamos a probar

    @BeforeEach
    void setUp() {
        // Inicializa los mocks antes de cada prueba
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testObtenerClientePorIdExistente() throws Exception {
        // Creacion de Cliente
        Cliente cliente = new Cliente();
        cliente.setClienteId("C001");
        cliente.setNombre("Jose Lema");
        cliente.setGenero("Masculino");
        cliente.setEdad(30);
        cliente.setIdentificacion("1234567890");
        cliente.setDireccion("Otavalo sn y principal");
        cliente.setTelefono("098254785");
        cliente.setContrasena("1234");
        cliente.setEstado(true);

        // Devuelve Cliente
        when(clienteRepository.findByClienteId("C001")).thenReturn(cliente);

        Cliente resultado = clienteService.buscarPorClienteId("C001");

        // Validar datos
        assertNotNull(resultado);
        assertEquals("Jose Lema", resultado.getNombre());
        assertEquals("Masculino", resultado.getGenero());
        assertEquals(30, resultado.getEdad());
        assertEquals("1234567890", resultado.getIdentificacion());
        assertEquals("Otavalo sn y principal", resultado.getDireccion());
        assertEquals("098254785", resultado.getTelefono());
        assertEquals("1234", resultado.getContrasena());
        assertTrue(resultado.isEstado());

        verify(clienteRepository, times(1)).findByClienteId("C001");
    }

}
