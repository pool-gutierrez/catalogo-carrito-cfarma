package com.boticascfarma.entity;

import java.io.Serializable;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "horario_entrega")
public class HorarioEntrega implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer horarioEntregaId;
	@Column
	private LocalTime horaInicial;
	@Column
	private LocalTime horaFinal;
	@Column
	private String descripcion;
	@ManyToOne
	@JoinColumn(name = "tipo_entrega_id", nullable = false)
	private TipoEntrega tipoEntrega;
	
	public HorarioEntrega() {
		
	}

	public HorarioEntrega(Integer horarioEntregaId, LocalTime horaInicial, LocalTime horaFinal, String descripcion) {
		this.horarioEntregaId = horarioEntregaId;
		this.horaInicial = horaInicial;
		this.horaFinal = horaFinal;
		this.descripcion = descripcion;
	}

	public Integer getHorarioEntregaId() {
		return horarioEntregaId;
	}

	public void setHorarioEntregaId(Integer horarioEntregaId) {
		this.horarioEntregaId = horarioEntregaId;
	}

	public LocalTime getHoraInicial() {
		return horaInicial;
	}

	public void setHoraInicial(LocalTime horaInicial) {
		this.horaInicial = horaInicial;
	}

	public LocalTime getHoraFinal() {
		return horaFinal;
	}

	public void setHoraFinal(LocalTime horaFinal) {
		this.horaFinal = horaFinal;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public TipoEntrega getTipoEntrega() {
		return tipoEntrega;
	}

	public void setTipoEntrega(TipoEntrega tipoEntrega) {
		this.tipoEntrega = tipoEntrega;
	}
}
