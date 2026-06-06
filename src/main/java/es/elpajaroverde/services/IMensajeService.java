package es.elpajaroverde.services;

import java.util.List;

import es.elpajaroverde.models.Mensaje;

public interface IMensajeService {
	
	Mensaje enviarMensaje(Mensaje mensaje);
    
    List<Mensaje> listarMensajesNoLeidos();
    
    List<Mensaje> listarTodosLosMensajes();
    
    Mensaje buscarPorId(Long idMensaje);
    
    void marcarComoLeido(Long idMensaje);
    
    long contarMensajesNoLeidos();
}
