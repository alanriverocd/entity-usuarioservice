package com.excursion.usuarios.entity;

public class Usuario {
	private Long idUsuario;
	private String nombre;
	private String email;
	private String contraseña;
	private String telefono;
	private String fotoUrl;
	private String tipoRegistro;
	private String googleId;
	private String facebookId;
	private java.sql.Date fechaRegistro;
	private java.sql.Date ultimoAcceso;
	private String estado;

	public Long getIdUsuario() { return idUsuario; }
	public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getContraseña() { return contraseña; }
	public void setContraseña(String contraseña) { this.contraseña = contraseña; }

	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }

	public String getFotoUrl() { return fotoUrl; }
	public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }

	public String getTipoRegistro() { return tipoRegistro; }
	public void setTipoRegistro(String tipoRegistro) { this.tipoRegistro = tipoRegistro; }

	public String getGoogleId() { return googleId; }
	public void setGoogleId(String googleId) { this.googleId = googleId; }

	public String getFacebookId() { return facebookId; }
	public void setFacebookId(String facebookId) { this.facebookId = facebookId; }

	public java.sql.Date getFechaRegistro() { return fechaRegistro; }
	public void setFechaRegistro(java.sql.Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

	public java.sql.Date getUltimoAcceso() { return ultimoAcceso; }
	public void setUltimoAcceso(java.sql.Date ultimoAcceso) { this.ultimoAcceso = ultimoAcceso; }

	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }
}