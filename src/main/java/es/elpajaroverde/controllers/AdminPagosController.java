package es.elpajaroverde.controllers;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.elpajaroverde.enums.EstadoPago;
import es.elpajaroverde.models.Pago;
import es.elpajaroverde.services.IMensajeService;
import es.elpajaroverde.services.IPagoService;

@Controller
@RequestMapping("/private/pagos")
public class AdminPagosController {

	private final IPagoService pagoService;
	private final IMensajeService mensajeService;

	public AdminPagosController(IPagoService pagoService, IMensajeService mensajeService) {
		this.pagoService = pagoService;
		this.mensajeService = mensajeService;
	}

	@GetMapping
	public String listar(Model model) {
		List<Pago> pagos = pagoService.listarTodosLosPagos();

		BigDecimal totalIngresos = pagos.stream().filter(p -> p.getEstado() == EstadoPago.COMPLETADO)
				.map(Pago::getImporte).reduce(BigDecimal.ZERO, BigDecimal::add);

		model.addAttribute("pagos", pagos);
		model.addAttribute("totalIngresos", totalIngresos);
		model.addAttribute("mensajesNoLeidos", mensajeService.contarMensajesNoLeidos());
		model.addAttribute("activePage", "pagos");
		return "/private/pagos";
	}
}
