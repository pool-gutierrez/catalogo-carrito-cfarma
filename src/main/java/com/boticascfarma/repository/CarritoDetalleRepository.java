package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Carrito;
import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Producto;

public interface CarritoDetalleRepository extends JpaRepository<CarritoDetalle, Integer> {

	List<CarritoDetalle> findByCarrito(Carrito carrito);
	CarritoDetalle findByCarritoAndProducto(Carrito carrito, Producto producto);
}
