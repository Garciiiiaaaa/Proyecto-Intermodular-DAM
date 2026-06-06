package es.elpajaroverde.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import es.elpajaroverde.dtos.request.MensajeRequestDTO;
import es.elpajaroverde.models.Mensaje;
import es.elpajaroverde.services.IMensajeService;
import es.elpajaroverde.services.IValoracionService;
import jakarta.validation.Valid;

@Controller
public class WebController {

	private final IValoracionService valoracionService;
	private final IMensajeService mensajeService;

	public WebController(IValoracionService valoracionService, IMensajeService mensajeService) {
		this.valoracionService = valoracionService;
		this.mensajeService = mensajeService;
	}

	@GetMapping({ "/", "/inicio" })
	public String index(Model model) {
		model.addAttribute("valoraciones", valoracionService.listarUltimas(3));
		return "inicio";
	}

	// /casa y /entorno redirigen a /descubre para no romper URLs existentes ni el
	// footer
	@GetMapping("/casa")
	public String casa() {
		return "redirect:/descubre";
	}

	@GetMapping("/entorno")
	public String entorno() {
		return "redirect:/descubre";
	}

	@GetMapping("/descubre")
	public String descubre() {
		return "descubre";
	}

	@GetMapping("/fotos")
	public String fotos() {
		return "fotos";
	}

	@GetMapping("/contacto")
	public String contacto(Model model) {
		model.addAttribute("mensajeForm", new MensajeRequestDTO());
		return "contacto";
	}

	@PostMapping("/contacto")
	public String procesarContacto(
			@Valid @ModelAttribute("mensajeForm") MensajeRequestDTO dto,
			BindingResult errors,
			Model model) {

		if (errors.hasErrors()) {
			return "contacto"; // mensajeForm ya está en el model via @ModelAttribute
		}

		Mensaje mensaje = new Mensaje();
		mensaje.setNombre(dto.getNombre());
		mensaje.setEmail(dto.getEmail());
		mensaje.setContenido(dto.getContenido());
		mensajeService.enviarMensaje(mensaje);

		return "redirect:/contacto?enviado=true";
	}
}
