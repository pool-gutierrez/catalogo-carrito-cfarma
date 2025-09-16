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
@Table(name = "marca")
public class Marca implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer marcaId;
	@Column
	private String nombre;
	@Column
	private String descripcion;
	@Column
	private Boolean estado;
	@OneToMany(mappedBy = "marca")
	private Collection<Producto> itemsProducto = new ArrayList<>();
	
	public Marca() {
		
	}

	public Marca(Integer marcaId, String nombre, String descripcion, Boolean estado,
			Collection<Producto> itemsProducto) {
		this.marcaId = marcaId;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.estado = estado;
		this.itemsProducto = itemsProducto;
	}

	public Integer getMarcaId() {
		return marcaId;
	}

	public void setMarcaId(Integer marcaId) {
		this.marcaId = marcaId;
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

	public Collection<Producto> getItemsProducto() {
		return itemsProducto;
	}

	public void setItemsProducto(Collection<Producto> itemsProducto) {
		this.itemsProducto = itemsProducto;
	}
}
