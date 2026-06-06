package es.elpajaroverde.services;

import java.util.List;

import es.elpajaroverde.models.Cliente;

public interface IClienteService {
		
	Cliente crearCliente(Cliente cliente);
    
    Cliente buscarPorEmail(String email);
    
    Cliente buscarPorId(Long id);

    Cliente obtenerOCrearCliente(Cliente cliente);
    
    List<Cliente> listarClientes();
}
