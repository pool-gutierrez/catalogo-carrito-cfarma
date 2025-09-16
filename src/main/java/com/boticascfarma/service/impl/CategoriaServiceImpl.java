package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.repository.CategoriaRepository;
import com.boticascfarma.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

	@Autowired
	private CategoriaRepository categoriaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Categoria> findAll() {
		return categoriaRepository.findByEstado(true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Categoria findById(Integer categoriaId) {
		return categoriaRepository.findById(categoriaId).orElse(null);
	}
}
