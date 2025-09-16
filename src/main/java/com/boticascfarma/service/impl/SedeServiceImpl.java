package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.Distrito;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.repository.SedeRepository;
import com.boticascfarma.service.SedeService;

@Service
public class SedeServiceImpl implements SedeService {

	@Autowired
	private SedeRepository sedeRepository;
	
	@Override
	public List<Sede> findByRecepcionPedido(Boolean recepcionPedido) {
		return sedeRepository.findByRecepcionPedido(recepcionPedido);
	}
	
	@Override
	public List<Sede> findAll() {
		return sedeRepository.findByEstado(true);
	}
	
	@Override
	public List<Sede> findByDistritoAndRecepcionPedido(Distrito distrio, Boolean recepcionPedido) {
		return sedeRepository.findByDistritoAndRecepcionPedido(distrio, recepcionPedido);
	}
}
