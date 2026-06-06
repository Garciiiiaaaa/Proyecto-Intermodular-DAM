package es.elpajaroverde.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.elpajaroverde.services.IMensajeService;
import es.elpajaroverde.services.IReservaService;

@Controller
@RequestMapping("/private/reservas")
public class AdminReservasController {
    private final IReservaService reservaService;
    private final IMensajeService mensajeService;

    public AdminReservasController(IReservaService reservaService, IMensajeService mensajeService) {
        this.reservaService = reservaService;
        this.mensajeService = mensajeService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaService.listarTodasLasReservas());
        model.addAttribute("mensajesNoLeidos", mensajeService.contarMensajesNoLeidos());
        model.addAttribute("activePage", "reservas");
        return "/private/reservas";
    }
}

