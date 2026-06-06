package es.elpajaroverde.dtos.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ReservaRequestDTO {
    @NotNull(message = "La fecha de inicio es obligatoria")
    @Future(message = "La fecha de inicio debe ser futura")
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    @Future(message = "La fecha de fin debe ser futura")
    private LocalDate fechaFin;

    @NotNull
    @Min(value = 1, message = "Debe haber al menos 1 persona")
    @Max(value = 8, message = "Debe haber maximo 8 personas")
    private Integer numPersonas;

    private String observaciones;

    // Datos del cliente
    @NotBlank(message = "El nombre es obligatorio")
    private String nombreCliente;

    @NotBlank(message = "Los apellidos son obligatorios")
    private String apellidosCliente;

    @Email(message = "El email no es válido")
    @NotBlank
    private String emailCliente;

    @Pattern(regexp = "^[0-9]{9}$", message = "El teléfono debe tener 9 dígitos")
    @NotBlank
    private String telefonoCliente;

	public ReservaRequestDTO(
			@NotNull(message = "La fecha de inicio es obligatoria") @Future(message = "La fecha de inicio debe ser futura") LocalDate fechaInicio,
			@NotNull(message = "La fecha de fin es obligatoria") @Future(message = "La fecha de fin debe ser futura") LocalDate fechaFin,
			@NotNull @Min(value = 1, message = "Debe haber al menos 1 persona") @Max(value = 8, message = "Debe haber maximo 8 personas") Integer numPersonas,
			String observaciones, @NotBlank(message = "El nombre es obligatorio") String nombreCliente,
			@NotBlank(message = "Los apellidos son obligatorios") String apellidosCliente,
			@Email(message = "El email no es válido") @NotBlank String emailCliente,
			@Pattern(regexp = "^[0-9]{9}$", message = "El teléfono debe tener 9 dígitos") @NotBlank String telefonoCliente) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.numPersonas = numPersonas;
		this.observaciones = observaciones;
		this.nombreCliente = nombreCliente;
		this.apellidosCliente = apellidosCliente;
		this.emailCliente = emailCliente;
		this.telefonoCliente = telefonoCliente;
	}

	public ReservaRequestDTO() {

	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Integer getNumPersonas() {
		return numPersonas;
	}

	public void setNumPersonas(Integer numPersonas) {
		this.numPersonas = numPersonas;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getApellidosCliente() {
		return apellidosCliente;
	}

	public void setApellidosCliente(String apellidosCliente) {
		this.apellidosCliente = apellidosCliente;
	}

	public String getEmailCliente() {
		return emailCliente;
	}

	public void setEmailCliente(String emailCliente) {
		this.emailCliente = emailCliente;
	}

	public String getTelefonoCliente() {
		return telefonoCliente;
	}

	public void setTelefonoCliente(String telefonoCliente) {
		this.telefonoCliente = telefonoCliente;
	}

}
