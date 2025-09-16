package com.boticascfarma.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "sede")
public class Sede implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sedeId;
	@Column
	private String nombre;
	@Column
	private String direccion;
	@Column
	private String referencia;
	@Column
	private Boolean estado;
	@Column
	private Boolean recepcionPedido;
	@ManyToOne
	@JoinColumn(name = "distrito_id", nullable = false)
	private Distrito distrito;
	@OneToMany(mappedBy = "sede")
	private Collection<ProductoStock> itemsProductoStock = new ArrayList<>();
	
	public Sede() {
		
	}

	public Integer getSedeId() {
		return sedeId;
	}

	public void setSedeId(Integer sedeId) {
		this.sedeId = sedeId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public Boolean getEstado() {
		return estado;
	}

	public void setEstado(Boolean estado) {
		this.estado = estado;
	}

	public Boolean getRecepcionPedido() {
		return recepcionPedido;
	}

	public void setRecepcionPedido(Boolean recepcionPedido) {
		this.recepcionPedido = recepcionPedido;
	}

	public Distrito getDistrito() {
		return distrito;
	}

	public void setDistrito(Distrito distrito) {
		this.distrito = distrito;
	}

	public Collection<ProductoStock> getItemsProductoStock() {
		return itemsProductoStock;
	}

	public void setItemsProductoStock(Collection<ProductoStock> itemsProductoStock) {
		this.itemsProductoStock = itemsProductoStock;
	}
}
