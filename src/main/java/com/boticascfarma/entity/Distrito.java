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

@Entity
@Table(name = "distrito")
public class Distrito implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer distritoId;
	@Column
	private String nombre;
	@OneToMany(mappedBy = "distrito")
	private Collection<Sede> itemsSede = new ArrayList<>();
	
	public Distrito() {
		
	}
	
	public Distrito(String nombre) {
		this.nombre=nombre;
	}

	public Integer getDistritoId() {
		return distritoId;
	}

	public void setDistritoId(Integer distritoId) {
		this.distritoId = distritoId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Collection<Sede> getItemsSede() {
		return itemsSede;
	}

	public void setItemsSede(Collection<Sede> itemsSede) {
		this.itemsSede = itemsSede;
	}
}
