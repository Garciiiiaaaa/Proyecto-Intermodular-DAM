package es.elpajaroverde.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.elpajaroverde.services.IClienteService;
import es.elpajaroverde.services.IMensajeService;

@Controller
@RequestMapping("/private/clientes")
public class AdminClientesController {

	private final IClienteService clienteService;
	private final IMensajeService mensajeService;

	public AdminClientesController(IClienteService clienteService, IMensajeService mensajeService) {
		this.clienteService = clienteService;
		this.mensajeService = mensajeService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("clientes", clienteService.listarClientes());
		model.addAttribute("mensajesNoLeidos", mensajeService.contarMensajesNoLeidos());
		model.addAttribute("activePage", "clientes");
		return "/private/clientes";
	}
}
