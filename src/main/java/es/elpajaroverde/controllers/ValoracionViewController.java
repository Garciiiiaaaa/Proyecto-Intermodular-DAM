package es.elpajaroverde.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.elpajaroverde.dtos.request.ValoracionRequestDTO;
import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.models.Valoracion;
import es.elpajaroverde.services.IReservaService;
import es.elpajaroverde.services.IValoracionService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/valoracion")
public class ValoracionViewController {
	private final IReservaService reservaService;
    private final IValoracionService valoracionService;

    public ValoracionViewController(IReservaService reservaService,
                                     IValoracionService valoracionService) {
        this.reservaService = reservaService;
        this.valoracionService = valoracionService;
    }

    @GetMapping("/{token}")
    public String mostrarFormulario(@PathVariable String token, Model model) {

        Reserva reserva = reservaService.buscarPorReviewToken(token);

        // Si ya valoró, redirigir a página de valoración ya enviada
        if (valoracionService.existeValoracionParaReserva(reserva.getIdReserva())) {
            return "redirect:/valoracion/ya-enviada";
        }

        model.addAttribute("valoracionForm", new ValoracionRequestDTO());
        model.addAttribute("reserva", reserva);  // para mostrar fechas, casa, etc.
        return "valoracion/formulario";
    }

    @PostMapping("/{token}")
    public String procesarFormulario(
            @PathVariable String token,
            @Valid @ModelAttribute("valoracionForm") ValoracionRequestDTO dto,
            BindingResult errors,
            Model model) {

        Reserva reserva = reservaService.buscarPorReviewToken(token);

        if (errors.hasErrors()) {
            model.addAttribute("reserva", reserva);
            return "valoracion/formulario";
        }

        Valoracion valoracion = new Valoracion();
        valoracion.setReserva(reserva);
        valoracion.setPuntuacion(dto.getPuntuacion());
        valoracion.setComentario(dto.getComentario());
        valoracionService.crearValoracion(valoracion);

        return "redirect:/valoracion/gracias";
    }

    @GetMapping("/gracias")
    public String gracias() {
        return "valoracion/gracias";
    }

    @GetMapping("/ya-enviada")
    public String yaEnviada() {
        return "valoracion/ya-enviada";
    }
}
