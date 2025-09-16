package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Carrito;
import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Producto;

public interface CarritoDetalleService {

	List<CarritoDetalle> findByCarrito(Carrito carrito);
	void insert(CarritoDetalle carritoDetalle);
	void update(CarritoDetalle carritoDetalle);
	CarritoDetalle findByCarritoAndProducto(Carrito carrito, Producto producto);
	void delete(CarritoDetalle carritoDetalle);
	void deleteAllByCarrito(List<CarritoDetalle> carritoDetalle);
}
