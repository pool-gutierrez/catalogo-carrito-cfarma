package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Categoria;

public interface CategoriaService {

	List<Categoria> findAll();
	Categoria findById(Integer categoriaId);
}
