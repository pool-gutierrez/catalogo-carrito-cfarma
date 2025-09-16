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
@Table(name = "producto")
public class Producto implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer productoId;
	@Column
	private String nombre;
	@Column
	private Double precioVenta;
	@Column
	private String sku;
	@Column
	private String imagen;
	@Column
	private String imagenId;
	@Column
	private String descripcionCorta;
	@Column
	private String descripcionLarga;
	@Column
	private String modoUso;
	@Column
	private String contraindicacion;
	@Column
	private String advertencia;
	@Column
	private Boolean estado;
	@ManyToOne
	@JoinColumn(name = "subcategoria_id", nullable = false)
	private Subcategoria subcategoria;
	@ManyToOne
	@JoinColumn(name = "marca_id", nullable = false)
	private Marca marca;
	@ManyToOne
	@JoinColumn(name = "sintoma_id", nullable = false)
	private Sintoma sintoma;
	@OneToMany(mappedBy = "producto")
	private Collection<ProductoStock> itemsProductoStock = new ArrayList<>();
	@OneToMany(mappedBy = "producto")
	private Collection<PedidoDetalle> itemsDetallePedido = new ArrayList<>();
	@OneToMany(mappedBy = "producto")
	private Collection<CarritoDetalle> itemsDetalleCarrito = new ArrayList<>();
	
	public Producto() {
		
	}

	public Integer getProductoId() {
		return productoId;
	}

	public void setProductoId(Integer productoId) {
		this.productoId = productoId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(Double precioVenta) {
		this.precioVenta = precioVenta;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public String getImagenId() {
		return imagenId;
	}

	public void setImagenId(String imagenId) {
		this.imagenId = imagenId;
	}

	public String getDescripcionCorta() {
		return descripcionCorta;
	}

	public void setDescripcionCorta(String descripcionCorta) {
		this.descripcionCorta = descripcionCorta;
	}

	public String getDescripcionLarga() {
		return descripcionLarga;
	}

	public void setDescripcionLarga(String descripcionLarga) {
		this.descripcionLarga = descripcionLarga;
	}

	public String getModoUso() {
		return modoUso;
	}

	public void setModoUso(String modoUso) {
		this.modoUso = modoUso;
	}

	public String getContraindicacion() {
		return contraindicacion;
	}

	public void setContraindicacion(String contraindicacion) {
		this.contraindicacion = contraindicacion;
	}

	public String getAdvertencia() {
		return advertencia;
	}

	public void setAdvertencia(String advertencia) {
		this.advertencia = advertencia;
	}

	public Boolean getEstado() {
		return estado;
	}

	public void setEstado(Boolean estado) {
		this.estado = estado;
	}

	public Subcategoria getSubcategoria() {
		return subcategoria;
	}

	public void setSubcategoria(Subcategoria subcategoria) {
		this.subcategoria = subcategoria;
	}

	public Marca getMarca() {
		return marca;
	}

	public void setMarca(Marca marca) {
		this.marca = marca;
	}

	public Sintoma getSintoma() {
		return sintoma;
	}

	public void setSintoma(Sintoma sintoma) {
		this.sintoma = sintoma;
	}

	public Collection<ProductoStock> getItemsProductoStock() {
		return itemsProductoStock;
	}

	public void setItemsProductoStock(Collection<ProductoStock> itemsProductoStock) {
		this.itemsProductoStock = itemsProductoStock;
	}

	public Collection<PedidoDetalle> getItemsDetallePedido() {
		return itemsDetallePedido;
	}

	public void setItemsDetallePedido(Collection<PedidoDetalle> itemsDetallePedido) {
		this.itemsDetallePedido = itemsDetallePedido;
	}

	public Collection<CarritoDetalle> getItemsDetalleCarrito() {
		return itemsDetalleCarrito;
	}

	public void setItemsDetalleCarrito(Collection<CarritoDetalle> itemsDetalleCarrito) {
		this.itemsDetalleCarrito = itemsDetalleCarrito;
	}
}
