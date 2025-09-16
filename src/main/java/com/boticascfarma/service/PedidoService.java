package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Pedido;

public interface PedidoService {
	void insert(Pedido pedido);
	List<Pedido> findByCliente(String correo);
	Pedido findById(Integer pedidoId);
	void update(Pedido pedido);
}
