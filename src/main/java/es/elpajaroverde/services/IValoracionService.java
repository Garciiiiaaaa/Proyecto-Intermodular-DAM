package es.elpajaroverde.services;

import java.util.List;

import es.elpajaroverde.models.Valoracion;

public interface IValoracionService {

	Valoracion crearValoracion(Valoracion valoracion);
    
	Valoracion buscarPorReserva(Long idReserva);
    
    List<Valoracion> listarValoracionesPorCasa(Long idCasa);
    
    List<Valoracion> listarTodasLasValoraciones();   // Para admin
    
    Double obtenerPuntuacionMediaPorCasa(Long idCasa);
    
    boolean existeValoracionParaReserva(Long idReserva);
    
    List<Valoracion> listarUltimas(Integer num);
}
