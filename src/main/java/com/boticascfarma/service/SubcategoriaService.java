package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.entity.Subcategoria;

public interface SubcategoriaService {

	List<Subcategoria> findByCategoria(Categoria categoria);
	Subcategoria findById(Integer subcategoriaId);
}
