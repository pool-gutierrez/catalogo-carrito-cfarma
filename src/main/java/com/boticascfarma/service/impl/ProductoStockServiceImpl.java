package com.boticascfarma.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.repository.ProductoStockRepository;
import com.boticascfarma.service.ProductoStockService;

@Service
public class ProductoStockServiceImpl implements ProductoStockService {

	@Autowired
	private ProductoStockRepository productoStockRepository;
	
	@Override
	@Transactional(readOnly = true)
	public ProductoStock findByProductoAndSede(Producto producto, Sede sede) {
		return productoStockRepository.findByProductoAndSede(producto, sede);
	}
	
	@Override
	@Transactional
	public void update(ProductoStock productoStock) {
		productoStockRepository.save(productoStock);	
	}
}
