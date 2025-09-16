package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.TipoComprobante;
import com.boticascfarma.repository.TipoComprobanteRepository;
import com.boticascfarma.service.TipoComprobanteService;

@Service
public class TipoComprobanteServiceImpl implements TipoComprobanteService {

	@Autowired
	private TipoComprobanteRepository tipoComprobanteRepository;
	
	@Override
	public List<TipoComprobante> findAll() {
		return tipoComprobanteRepository.findAll();
	}
}
