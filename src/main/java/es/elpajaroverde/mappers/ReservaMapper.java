package es.elpajaroverde.mappers;

import org.springframework.stereotype.Component;

import es.elpajaroverde.dtos.request.ReservaRequestDTO;
import es.elpajaroverde.dtos.response.CasaResumenDTO;
import es.elpajaroverde.dtos.response.ClienteResumenDTO;
import es.elpajaroverde.dtos.response.ReservaResponseDTO;
import es.elpajaroverde.models.Casa;
import es.elpajaroverde.models.Cliente;
import es.elpajaroverde.models.Reserva;

@Component
public class ReservaMapper {

    // Reserva -> DTO de respuesta (para la API REST)
    public ReservaResponseDTO toResponseDTO(Reserva reserva) {
        return new ReservaResponseDTO(
            reserva.getIdReserva(),
            reserva.getEstado().name(),
            reserva.getFechaInicio(),
            reserva.getFechaFin(),
            reserva.getNumPersonas(),
            reserva.getPrecioTotal(),
            reserva.getObservaciones(),
            reserva.getFechaReserva(),
            toClienteResumenDTO(reserva.getCliente()),
            toCasaResumenDTO(reserva.getCasa())
        );
    }

    // Casa -> CasaResumenDTO 
    public CasaResumenDTO toCasaResumenDTO(Casa casa) {
        return new CasaResumenDTO(
            casa.getIdCasa(),
            casa.getNombre(),
            casa.getCapacidad(),
            casa.getMinimoNoches(),
            casa.getPrecioEntreSemana(),
            casa.getPrecioFinDeSemana()        
        );
    }
    // Cliente -> ClienteResumenDTO
    public ClienteResumenDTO toClienteResumenDTO(Cliente cliente) {
        return new ClienteResumenDTO(
            cliente.getIdCliente(),
            cliente.getNombre(),
            cliente.getApellidos(),
            cliente.getEmail(),
            cliente.getTelefono()
        );
    }

    // RequestDTO -> entidad Cliente
    public Cliente toCliente(ReservaRequestDTO dto) {
        Cliente c = new Cliente();
        c.setNombre(dto.getNombreCliente());
        c.setApellidos(dto.getApellidosCliente());
        c.setEmail(dto.getEmailCliente());
        c.setTelefono(dto.getTelefonoCliente());
        return c;
    }

    // RequestDTO + Cliente + Casa -> entidad Reserva
    public Reserva toReserva(ReservaRequestDTO dto, Cliente cliente, Casa casa) {
        Reserva r = new Reserva();
        r.setCliente(cliente);
        r.setCasa(casa);
        r.setFechaInicio(dto.getFechaInicio());
        r.setFechaFin(dto.getFechaFin());
        r.setNumPersonas(dto.getNumPersonas());
        r.setObservaciones(dto.getObservaciones());
        //r.setPrecioTotal(calcularPrecio(dto, casa));
        r.generarReviewToken();
        return r;
    }

    // Cálculo de precio: noches entre semana a un precio, fin de semana a otro
    /*private BigDecimal calcularPrecio(ReservaRequestDTO dto, Casa casa) {
        BigDecimal total = BigDecimal.ZERO;
        LocalDate dia = dto.getFechaInicio();
        while (dia.isBefore(dto.getFechaFin())) {
            DayOfWeek dow = dia.getDayOfWeek();
            boolean esFinDeSemana = dow == DayOfWeek.FRIDAY
                                 || dow == DayOfWeek.SATURDAY;
            total = total.add(esFinDeSemana
                ? casa.getPrecioFinDeSemana()
                : casa.getPrecioEntreSemana());
            dia = dia.plusDays(1);
        }
        return total;
    }*/
	
}
