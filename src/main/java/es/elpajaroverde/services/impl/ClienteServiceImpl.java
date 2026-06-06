package es.elpajaroverde.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.models.Cliente;
import es.elpajaroverde.repositories.ClienteRepository;
import es.elpajaroverde.services.IClienteService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ClienteServiceImpl implements IClienteService {

	private ClienteRepository rep;
	
	public ClienteServiceImpl(ClienteRepository rep) {
		super();
		this.rep = rep;
	}

	@Transactional
	@Override
	public Cliente crearCliente(Cliente cliente) {
		return rep.save(cliente);
	}

	@Transactional(readOnly = true)
	@Override
	public Cliente buscarPorEmail(String email) {
		return rep.findClienteByEmail(email).orElseThrow(()-> new EntityNotFoundException("No existe ningun cliente con el email "+ email));
	}

	@Transactional(readOnly = true)
	@Override
	public Cliente buscarPorId(Long id) {
		return rep.findById(id)
				.orElseThrow(()-> new EntityNotFoundException("No existe ningun cliente con el id "+ id));
	}

	@Transactional
	@Override
	public Cliente obtenerOCrearCliente(Cliente cliente) {
		
		return rep.findClienteByEmail(cliente.getEmail())
		          .orElseGet(() -> rep.save(cliente));
		
	}

	@Transactional(readOnly = true)
	@Override
	public List<Cliente> listarClientes() {
		return rep.findAll();
	}

}
