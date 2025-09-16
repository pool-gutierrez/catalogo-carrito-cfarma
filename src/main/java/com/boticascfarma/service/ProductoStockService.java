package com.boticascfarma.service;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.entity.Sede;

public interface ProductoStockService {

	ProductoStock findByProductoAndSede(Producto producto, Sede sede);
	void update(ProductoStock productoStock);
}
