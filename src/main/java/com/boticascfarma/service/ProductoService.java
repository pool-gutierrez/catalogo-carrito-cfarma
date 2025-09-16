package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.Subcategoria;

public interface ProductoService {

	List<Producto> findAll();
	Producto findById(Integer productoId);
	List<Producto> findBySubcategoria(Subcategoria subcategoria);
	List<Producto> filterBySubcategoria(Subcategoria subcategoria);
	List<Producto> filterByCategoria(Categoria categoria);
	List<Producto> findBySintoma();
	List<Producto> filterBySintoma(Integer sintomaId);
	List<Producto> findByNoSintoma();
	Integer findByLessStock(Producto producto);
}
