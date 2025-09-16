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
@Table(name = "tipo_entrega")
public class TipoEntrega implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer tipoEntregaId;
	@Column
	private String nombre;
	@Column
	private Double precio;
	@Column
	private String descripcion;
	@OneToMany(mappedBy = "tipoEntrega")
	private Collection<HorarioEntrega> itemsHorarioEntrega = new ArrayList<>();
	@OneToMany(mappedBy = "tipoEntrega")
	private Collection<Pedido> itemsPedido = new ArrayList<>();

	public TipoEntrega() {
		
	}

	public Integer getTipoEntregaId() {
		return tipoEntregaId;
	}

	public void setTipoEntregaId(Integer tipoEntregaId) {
		this.tipoEntregaId = tipoEntregaId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Collection<HorarioEntrega> getItemsHorarioEntrega() {
		return itemsHorarioEntrega;
	}

	public void setItemsHorarioEntrega(Collection<HorarioEntrega> itemsHorarioEntrega) {
		this.itemsHorarioEntrega = itemsHorarioEntrega;
	}

	public Collection<Pedido> getItemsPedido() {
		return itemsPedido;
	}

	public void setItemsPedido(Collection<Pedido> itemsPedido) {
		this.itemsPedido = itemsPedido;
	}
}
