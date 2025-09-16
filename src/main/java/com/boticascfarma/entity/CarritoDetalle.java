package com.boticascfarma.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "carrito_detalle")
public class CarritoDetalle implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer carritoDetalleId;
	@Column
	private Integer cantidad;
	@ManyToOne
	@JoinColumn(name = "carrito_id", nullable = false)
	private Carrito carrito;
	@ManyToOne
	@JoinColumn(name = "producto_id", nullable = false)
	private Producto producto;
	
	public CarritoDetalle() {
		
	}

	public CarritoDetalle(Integer carritoDetalleId, Integer cantidad) {
		this.carritoDetalleId = carritoDetalleId;
		this.cantidad = cantidad;
	}

	public Integer getCarritoDetalleId() {
		return carritoDetalleId;
	}

	public void setCarritoDetalleId(Integer carritoDetalleId) {
		this.carritoDetalleId = carritoDetalleId;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}	

	public Carrito getCarrito() {
		return carrito;
	}

	public void setCarrito(Carrito carrito) {
		this.carrito = carrito;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}
}
