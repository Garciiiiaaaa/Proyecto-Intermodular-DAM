package es.elpajaroverde.dtos.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ValoracionRequestDTO {

    @NotNull(message = "La puntuación es obligatoria")
    @Min(value = 1, message = "La puntuación mínima es 1")
    @Max(value = 5, message = "La puntuación máxima es 5")
    private Integer puntuacion;

    @NotNull(message = "El comentario es obligatoria")
    private String comentario;

	public ValoracionRequestDTO(
			@NotNull(message = "La puntuación es obligatoria") @Min(value = 1, message = "La puntuación mínima es 1") @Max(value = 5, message = "La puntuación máxima es 5") Integer puntuacion,
			String comentario) {
		super();
		this.puntuacion = puntuacion;
		this.comentario = comentario;
	}
    
	public ValoracionRequestDTO() {

	}

	public Integer getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(Integer puntuacion) {
		this.puntuacion = puntuacion;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}
    
	
}
