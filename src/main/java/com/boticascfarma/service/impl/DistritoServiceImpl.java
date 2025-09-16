package com.boticascfarma.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.Distrito;
import com.boticascfarma.repository.DistritoRepository;
import com.boticascfarma.service.DistritoService;

@Service
public class DistritoServiceImpl implements DistritoService {

	@Autowired
	private DistritoRepository distritoRepository;
	
	@Override
	public Distrito findByNombre(String nombre) {
		return distritoRepository.findByNombre(nombre);
	}
}
