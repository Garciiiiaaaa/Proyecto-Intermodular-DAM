package es.elpajaroverde.services.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.elpajaroverde.enums.EstadoReserva;
import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.services.IMailService;
import es.elpajaroverde.services.IReservaService;

@Service
public class ValoracionSchedulerService {
	private final IReservaService reservaService;
    private final IMailService mailService;

    public ValoracionSchedulerService(IReservaService reservaService, IMailService mailService) {
        this.reservaService = reservaService;
        this.mailService = mailService;
    }

    // Se ejecuta cada día a las 10:00
    @Scheduled(cron = "0 0 10 * * *")
    @Transactional
    public void enviarEmailsValoracion() {
        LocalDate ayer = LocalDate.now().minusDays(1);

        List<Reserva> confirmadas = reservaService.listarReservasPorEstado(EstadoReserva.CONFIRMADA);

        long enviados = 0;
        for (Reserva reserva : confirmadas) {
            if (reserva.getFechaFin() != null && reserva.getFechaFin().equals(ayer)) {
                mailService.enviarSolicitudValoracion(reserva);
                enviados++;
            }
        }

        System.out.println("[Scheduler] Emails de valoración enviados: " + enviados);
    }
}
