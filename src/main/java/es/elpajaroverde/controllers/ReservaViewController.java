package es.elpajaroverde.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;

import es.elpajaroverde.dtos.request.ReservaRequestDTO;
import es.elpajaroverde.enums.EstadoReserva;
import es.elpajaroverde.mappers.ReservaMapper;
import es.elpajaroverde.models.Casa;
import es.elpajaroverde.models.Cliente;
import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.services.ICasaService;
import es.elpajaroverde.services.IClienteService;
import es.elpajaroverde.services.IReservaService;
import es.elpajaroverde.services.IStripeService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/reservas")
public class ReservaViewController {

	private final IReservaService reservaService;
    private final IClienteService clienteService;
    private final ICasaService casaService;
    private final IStripeService stripeService;
    private final ReservaMapper mapper;

    @Value("${app.base.url}")
    private String baseUrl;

    public ReservaViewController(IReservaService reservaService,
                                  IClienteService clienteService,
                                  ICasaService casaService,
                                  IStripeService stripeService,
                                  ReservaMapper mapper) {
        this.reservaService = reservaService;
        this.clienteService = clienteService;
        this.casaService = casaService;
        this.stripeService = stripeService;
        this.mapper = mapper;
    }

    // Muestra el formulario de reserva con los datos de la casa
    @GetMapping
    public String mostrarReservas(Model model) {
    	
    	cargarDatosFormulario(model);
        model.addAttribute("reservaForm", new ReservaRequestDTO());
        return "reservas";
    }

    // Recibe el formulario, crea la reserva y redirige a Stripe
    @PostMapping
    public String procesarReserva(
            @Valid @ModelAttribute("reservaForm") ReservaRequestDTO dto,
            BindingResult errors,
            Model model) {

        // Comprueba errores de validación
        if (errors.hasErrors()) {
        	cargarDatosFormulario(model);
            return "reservas";
        }

        Casa casa = casaService.listarTodasLasCasas().get(0);

        // Obtener cliente existente o crear uno nuevo
        Cliente cliente = clienteService.obtenerOCrearCliente(mapper.toCliente(dto));
        
        Reserva reserva;
        try {
            reserva = reservaService.crearReserva(mapper.toReserva(dto, cliente, casa));
        } catch (IllegalStateException e) {
            // Casa no disponible para esas fechas
            model.addAttribute("errorDisponibilidad", e.getMessage());
            cargarDatosFormulario(model);
            return "reservas";
        } catch (IllegalArgumentException e) {
            // Mínimo de noches no cumplido
            model.addAttribute("errorNoches", e.getMessage());
            cargarDatosFormulario(model);
            return "reservas";
        }

        // Crear sesión de pago en Stripe y redirigir al usuario
        try {
            String successUrl = baseUrl + "/reservas/confirmada?session_id={CHECKOUT_SESSION_ID}";
            String cancelUrl  = baseUrl + "/reservas/cancelada?reserva_id=" + reserva.getIdReserva();
            Session session  = stripeService.crearCheckoutSession(reserva, successUrl, cancelUrl);
            
            reserva.setStripeCheckoutSessionId(session.getId());
            reservaService.guardarReserva(reserva);
            
            return "redirect:" + session.getUrl();
        } catch (StripeException e) {
            reservaService.cancelarReserva(reserva.getIdReserva());
            model.addAttribute("errorPago", "Error al conectar con el sistema de pago. Inténtalo de nuevo.");
            cargarDatosFormulario(model);
            return "reservas";
        }
    }

    // Stripe redirige aquí tras el pago. Solo muestra la página de éxito,
    // la confirmación real ya la hizo el webhook.
    @GetMapping("/confirmada")
    public String paginaConfirmada() {
        return "reservas/confirmada";
    }

    // El usuario ha cerrado Stripe sin pagar. Cancelamos la reserva PENDIENTE
    // que quedó guardada para no bloquear fechas indefinidamente.
    @GetMapping("/cancelada")
    public String paginaCancelada(@RequestParam Long reservaId, Model model) {
        try {
            reservaService.cancelarReserva(reservaId);
        } catch (IllegalStateException e) {

        }
        return "reservas/cancelada";
    }
    
    private void cargarDatosFormulario(Model model) {
        Casa casa = casaService.listarTodasLasCasas().get(0);

        List<Reserva> reservasActivas = reservaService.listarReservasPorEstado(EstadoReserva.PENDIENTE);
        reservasActivas.addAll(reservaService.listarReservasPorEstado(EstadoReserva.CONFIRMADA));

        List<Map<String, String>> fechasOcupadas = reservasActivas.stream()
                .map(r -> Map.of(
                    "inicio", r.getFechaInicio().toString(),
                    "fin",    r.getFechaFin().toString()
                ))
                .toList();

        model.addAttribute("casa", mapper.toCasaResumenDTO(casa));
        model.addAttribute("fechasOcupadas", fechasOcupadas);
    }
}
