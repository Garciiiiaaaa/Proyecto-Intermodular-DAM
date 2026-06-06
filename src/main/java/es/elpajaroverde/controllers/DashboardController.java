package es.elpajaroverde.controllers;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.elpajaroverde.enums.EstadoPago;
import es.elpajaroverde.enums.EstadoReserva;
import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.services.IClienteService;
import es.elpajaroverde.services.IMensajeService;
import es.elpajaroverde.services.IPagoService;
import es.elpajaroverde.services.IReservaService;

@Controller
@RequestMapping("/private")
public class DashboardController {

	private final IReservaService reservaService;
	private final IPagoService pagoService;
	private final IClienteService clienteService;
	private final IMensajeService mensajeService;

	public DashboardController(IReservaService reservaService, IPagoService pagoService,
			IClienteService clienteService, IMensajeService mensajeService) {
		this.reservaService = reservaService;
		this.pagoService = pagoService;
		this.clienteService = clienteService;
		this.mensajeService = mensajeService;
	}

	@GetMapping("/dashboard")
	public String getDasboard(Model model) {
		List<Reserva> todas = reservaService.listarTodasLasReservas();
		long pendientes = reservaService.listarReservasPorEstado(EstadoReserva.PENDIENTE).size();
		long confirmadas = reservaService.listarReservasPorEstado(EstadoReserva.CONFIRMADA).size();
		long canceladas = reservaService.listarReservasPorEstado(EstadoReserva.CANCELADA).size();

		BigDecimal ingresos = pagoService.listarPagosPorEstado(EstadoPago.COMPLETADO)
				.stream()
				.map(p -> p.getImporte())
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		List<Reserva> ultimas = todas.stream()
				.sorted((a, b) -> {
					if (a.getFechaReserva() == null)
						return 1;
					if (b.getFechaReserva() == null)
						return -1;
					return b.getFechaReserva().compareTo(a.getFechaReserva());
				})
				.limit(8)
				.toList();

		model.addAttribute("reservasTotal", todas.size());
		model.addAttribute("reservasPendientes", pendientes);
		model.addAttribute("reservasConfirmadas", confirmadas);
		model.addAttribute("reservasCanceladas", canceladas);
		model.addAttribute("ingresos", ingresos);
		model.addAttribute("totalClientes", clienteService.listarClientes().size());
		model.addAttribute("mensajesNoLeidos", mensajeService.contarMensajesNoLeidos());
		model.addAttribute("ultimasReservas", ultimas);
		model.addAttribute("activePage", "dashboard");

		return "/private/dashboard";
	}
}
