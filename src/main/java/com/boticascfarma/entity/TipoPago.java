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
@Table(name = "tipo_pago")
public class TipoPago implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer tipoPagoId;
	@Column
	private String nombre;
	@Column
	private String descripcion;
	@OneToMany(mappedBy = "tipoPago")
	private Collection<Pedido> itemsPedido = new ArrayList<>();
	
	public TipoPago() {
		
	}

	public Integer getTipoPagoId() {
		return tipoPagoId;
	}

	public void setTipoPagoId(Integer tipoPagoId) {
		this.tipoPagoId = tipoPagoId;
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

	public Collection<Pedido> getItemsPedido() {
		return itemsPedido;
	}

	public void setItemsPedido(Collection<Pedido> itemsPedido) {
		this.itemsPedido = itemsPedido;
	}
}
