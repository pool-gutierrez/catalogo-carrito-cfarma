package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Carrito;
import com.boticascfarma.entity.Cliente;

public interface CarritoService {

	List<Carrito> findAll();
	void insert(Carrito carrito);
	Carrito findById(Integer carritoId);
	void update(Carrito carrito);
	Carrito findByCliente(Cliente cliente);
	void delete(Carrito carrito);
}
