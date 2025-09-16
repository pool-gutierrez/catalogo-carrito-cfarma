package com.boticascfarma.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "rol")
public class Rol implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer rolId;
	@Column
	private String nombre;
	@Column
	private String descripcion;
	@ManyToMany(mappedBy = "itemsRol")
	private Set<Cargo> itemsCargo = new HashSet<>();
	
	public Rol() {
		
	}

	public Rol(Integer rolId, String nombre, String descripcion) {
		this.rolId = rolId;
		this.nombre = nombre;
		this.descripcion = descripcion;
	}

	public Integer getRolId() {
		return rolId;
	}

	public void setRolId(Integer rolId) {
		this.rolId = rolId;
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

	public Set<Cargo> getItemsCargo() {
		return itemsCargo;
	}

	public void setItemsCargo(Set<Cargo> itemsCargo) {
		this.itemsCargo = itemsCargo;
	}
}
