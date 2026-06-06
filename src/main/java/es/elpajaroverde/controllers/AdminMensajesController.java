package es.elpajaroverde.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.elpajaroverde.services.IMensajeService;

@Controller
@RequestMapping("/private/mensajes")
public class AdminMensajesController {
	
    private final IMensajeService mensajeService;

    public AdminMensajesController(IMensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("mensajes", mensajeService.listarTodosLosMensajes());
        model.addAttribute("mensajesNoLeidos", mensajeService.contarMensajesNoLeidos());
        model.addAttribute("activePage", "mensajes");
        return "/private/mensajes";
    }

    @PostMapping("/{id}/leer")
    public String marcarLeido(@PathVariable Long id) {
        mensajeService.marcarComoLeido(id);
        return "redirect:/private/mensajes";
    }
}
