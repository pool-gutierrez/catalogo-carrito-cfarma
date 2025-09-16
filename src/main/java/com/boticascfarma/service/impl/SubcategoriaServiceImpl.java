package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.entity.Subcategoria;
import com.boticascfarma.repository.SubcategoriaRepository;
import com.boticascfarma.service.SubcategoriaService;

@Service
public class SubcategoriaServiceImpl implements SubcategoriaService {

	@Autowired
	private SubcategoriaRepository subcategoriaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Subcategoria> findByCategoria(Categoria categoria) {
		return subcategoriaRepository.findByCategoriaAndEstado(categoria, true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Subcategoria findById(Integer subcategoriaId) {
		return subcategoriaRepository.findById(subcategoriaId).orElse(null);
	}
}
