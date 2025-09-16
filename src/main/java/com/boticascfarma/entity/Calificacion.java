package com.boticascfarma.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
@Table(name = "calificacion")
public class Calificacion implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer calificacionId;
	@Column(nullable = false)
	@NotNull
	private Integer calificacionProductos;
	@Column(nullable = false)
	@NotNull
	private Integer calificacionServicio;
	@Column(nullable = false)
	@NotNull
	private Integer calificacionEmpleado;
	@Column
	@Size(max = 500)
	private String comentario;
	@OneToOne
	@JoinColumn(name = "pedido_id", nullable = false)
	private Pedido pedido;

	public Calificacion() {

	}

	public Integer getCalificacionId() {
		return calificacionId;
	}

	public void setCalificacionId(Integer calificacionId) {
		this.calificacionId = calificacionId;
	}

	public Integer getCalificacionProductos() {
		return calificacionProductos;
	}

	public void setCalificacionProductos(Integer calificacionProductos) {
		this.calificacionProductos = calificacionProductos;
	}

	public Integer getCalificacionServicio() {
		return calificacionServicio;
	}

	public void setCalificacionServicio(Integer calificacionServicio) {
		this.calificacionServicio = calificacionServicio;
	}

	public Integer getCalificacionEmpleado() {
		return calificacionEmpleado;
	}

	public void setCalificacionEmpleado(Integer calificacionEmpleado) {
		this.calificacionEmpleado = calificacionEmpleado;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public void setPedido(Pedido pedido) {
		this.pedido = pedido;
	}
}
