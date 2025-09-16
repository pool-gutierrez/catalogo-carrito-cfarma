package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.TipoPago;
import com.boticascfarma.repository.TipoPagoRepository;
import com.boticascfarma.service.TipoPagoService;

@Service
public class TipoPagoServiceImpl implements TipoPagoService {

	@Autowired
	private TipoPagoRepository tipoPagoRepository;
	
	@Override
	public List<TipoPago> findAll() {
		return tipoPagoRepository.findAll();
	}
}
