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
@Table(name = "tipo_comprobante")
public class TipoComprobante implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer tipoComprobanteId;
	@Column
	private String nombre;
	@Column
	private String serie;
	@OneToMany(mappedBy = "tipoComprobante")
	private Collection<Pedido> itemsPedido = new ArrayList<>();
	
	public TipoComprobante() {
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public Collection<Pedido> getItemsPedido() {
		return itemsPedido;
	}

	public void setItemsPedido(Collection<Pedido> itemsPedido) {
		this.itemsPedido = itemsPedido;
	}

	public Integer getTipoComprobanteId() {
		return tipoComprobanteId;
	}

	public void setTipoComprobanteId(Integer tipoComprobanteId) {
		this.tipoComprobanteId = tipoComprobanteId;
	}
}
