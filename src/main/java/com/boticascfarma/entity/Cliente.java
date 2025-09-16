package com.boticascfarma.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
@Table(name = "cliente")
public class Cliente implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer clienteId;
	@Column(nullable = false)
	@NotBlank
	@Size(min = 3, max = 50)
	private String nombres;
	@Column(nullable = false)
	@NotBlank
	@Size(min = 3, max = 50)
	private String apellidos;
	@Column(nullable = false)
	@NotBlank
	@Size(min = 8, max = 8)
	private String dni;
	@Column(nullable = false)
	@NotBlank
	@Size(min = 9, max = 9)
	private String celular;
	@Column
	@Size(max = 9)
	private String telefono;
	@Column(nullable = false)
	@NotBlank
	@Email
	@Size(min = 10, max = 100)
	private String correo;
	@Column(nullable = false)
	@NotBlank
	@Size(min = 8, max = 100)
	private String contrasena;
	@Column(nullable = false)
	@Size(min = 11, max = 11)
	private String ruc;
	@Column(nullable = false)
	@Size(min = 3, max = 50)
	private String razonSocial;
	@Column(nullable = false)
	@Size(min = 3, max = 100)
	private String domicilioLegal;
	@Column(nullable = false)
	private Boolean estado;
	@OneToMany(mappedBy = "cliente")
	private Collection<Pedido> itemsPedido = new ArrayList<>();
	@OneToMany(mappedBy = "cliente")
	private Collection<Carrito> itemsCarrito = new ArrayList<>();
	
	public Cliente() {
		
	}
	
	public Cliente(String dato) {
		
	}

	public Integer getClienteId() {
		return clienteId;
	}

	public void setClienteId(Integer clienteId) {
		this.clienteId = clienteId;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getDomicilioLegal() {
		return domicilioLegal;
	}

	public void setDomicilioLegal(String domicilioLegal) {
		this.domicilioLegal = domicilioLegal;
	}

	public Boolean getEstado() {
		return estado;
	}

	public void setEstado(Boolean estado) {
		this.estado = estado;
	}

	public Collection<Pedido> getItemsPedido() {
		return itemsPedido;
	}

	public void setItemsPedido(Collection<Pedido> itemsPedido) {
		this.itemsPedido = itemsPedido;
	}

	public Collection<Carrito> getItemsCarrito() {
		return itemsCarrito;
	}

	public void setItemsCarrito(Collection<Carrito> itemsCarrito) {
		this.itemsCarrito = itemsCarrito;
	}
}
