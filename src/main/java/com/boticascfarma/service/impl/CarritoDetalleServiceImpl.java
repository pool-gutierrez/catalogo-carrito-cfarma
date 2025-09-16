package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.Carrito;
import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.repository.CarritoDetalleRepository;
import com.boticascfarma.service.CarritoDetalleService;
import com.boticascfarma.service.ProductoService;

@Service
public class CarritoDetalleServiceImpl implements CarritoDetalleService {

	@Autowired
	private CarritoDetalleRepository repository;
	@Autowired
	private ProductoService productoService;

	@Override
	public List<CarritoDetalle> findByCarrito(Carrito carrito) {
		List<CarritoDetalle> carritoDetalle = repository.findByCarrito(carrito);
		for (CarritoDetalle detalle :  carritoDetalle) {
			if (productoService.findByLessStock(detalle.getProducto()) < detalle.getCantidad()) {
				delete(detalle);
			}
		}
		return carritoDetalle;
	}

	@Override
	public void insert(CarritoDetalle carritoDetalle) {
		repository.save(carritoDetalle);
	}

	@Override
	public void update(CarritoDetalle carritoDetalle) {
		repository.save(carritoDetalle);
	}

	@Override
	public CarritoDetalle findByCarritoAndProducto(Carrito carrito, Producto producto) {
		return repository.findByCarritoAndProducto(carrito, producto);
	}

	@Override
	public void delete(CarritoDetalle carritoDetalle) {
		repository.delete(carritoDetalle);
	}
	
	@Override
	public void deleteAllByCarrito(List<CarritoDetalle> carritoDetalle) {
		repository.deleteAllInBatch(carritoDetalle);
	}
}
