package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.TipoEntrega;
import com.boticascfarma.repository.TipoEntregaRepository;
import com.boticascfarma.service.TipoEntregaService;

@Service
public class TipoEntregaServiceImpl implements TipoEntregaService {

	@Autowired
	private TipoEntregaRepository tipoEntregaRepository;
	
	@Override
	public List<TipoEntrega> findAll() {
		return tipoEntregaRepository.findAll();
	}
}
