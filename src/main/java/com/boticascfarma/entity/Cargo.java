package com.boticascfarma.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "cargo")
public class Cargo implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer cargoId;
	@Column
	private String nombre;
	@Column
	private String descripcion;
	@Column
	private Boolean estado;
	@OneToMany(mappedBy = "cargo")
	private Collection<Empleado> itemsEmpleado = new ArrayList<>();
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "cargo_rol",
		joinColumns = {@JoinColumn(name = "cargo_id")},
		inverseJoinColumns = {@JoinColumn(name = "rol_id")})
	private Set<Rol> itemsRol = new HashSet<>();
	
	public Cargo() {
		
	}

	public Integer getCargoId() {
		return cargoId;
	}

	public void setCargoId(Integer cargoId) {
		this.cargoId = cargoId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Boolean getEstado() {
		return estado;
	}

	public void setEstado(Boolean estado) {
		this.estado = estado;
	}

	public Collection<Empleado> getItemsEmpleado() {
		return itemsEmpleado;
	}

	public void setItemsEmpleado(Collection<Empleado> itemsEmpleado) {
		this.itemsEmpleado = itemsEmpleado;
	}

	public Set<Rol> getItemsRol() {
		return itemsRol;
	}

	public void setItemsRol(Set<Rol> itemsRol) {
		this.itemsRol = itemsRol;
	}
}
