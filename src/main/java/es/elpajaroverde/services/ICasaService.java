package es.elpajaroverde.services;

import java.util.List;

import es.elpajaroverde.models.Casa;

public interface ICasaService {
	
	List<Casa> listarTodasLasCasas();
    
    Casa buscarPorId(Long idCasa);
    
    Casa guardarCasa(Casa casa);           // Para el administrador
    
    void eliminarCasa(Long idCasa);        // Para el administrador
    
    boolean existeCasa(Long idCasa);
}
