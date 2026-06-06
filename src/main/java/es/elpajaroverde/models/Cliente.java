package es.elpajaroverde.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "clientes")
public class Cliente {

	@Id
	@Column(name = "id_cliente")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idCliente;

	@NotBlank
	@Column
	private String nombre;

	@NotBlank
	@Column
	private String apellidos;

	@Email
	@NotBlank
	@Column
	private String email;

	@Pattern(regexp = "^[0-9]{9}$", message = "El teléfono debe tener 9 dígitos")
	@NotBlank
	@Column
	private String telefono;

	@Column(name = "fecha_alta")
	private LocalDateTime fechaAlta = LocalDateTime.now();

	public Cliente(@NotBlank String nombre, @NotBlank String apellidos, @Email @NotBlank String email,
			@Pattern(regexp = "^[0-9]{9}$", message = "El teléfono debe tener 9 dígitos") @NotBlank String telefono,
			LocalDateTime fechaAlta) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.email = email;
		this.telefono = telefono;
		this.fechaAlta = fechaAlta;
	}
	
	public Cliente() {

	}

	public Long getIdCliente() {
		return idCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public LocalDateTime getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDateTime fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	
	
}