package com.boticascfarma.service;

import com.boticascfarma.entity.Calificacion;
import com.boticascfarma.entity.Pedido;

public interface CalificacionService {

	void insert(Calificacion calificacion);
	Calificacion findByPedido(Pedido pedido);
}
