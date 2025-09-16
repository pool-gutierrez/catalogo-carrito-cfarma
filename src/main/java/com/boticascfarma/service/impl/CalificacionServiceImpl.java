package com.boticascfarma.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Calificacion;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.repository.CalificacionRepository;
import com.boticascfarma.service.CalificacionService;

@Service
public class CalificacionServiceImpl implements CalificacionService {

	@Autowired
	private CalificacionRepository calificacionRepository;
	
	@Override
	@Transactional
	public void insert(Calificacion calificacion) {
		calificacionRepository.save(calificacion);	
	}
	
	@Override
	public Calificacion findByPedido(Pedido pedido) {
		return calificacionRepository.findByPedido(pedido);
	}
}
