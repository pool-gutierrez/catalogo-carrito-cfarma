package com.boticascfarma.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.repository.PedidoDetalleRepository;
import com.boticascfarma.service.PedidoDetalleService;

@Service
public class PedidoDetalleServiceImpl implements PedidoDetalleService {

	@Autowired
	private PedidoDetalleRepository pedidoDetalleRepository;
	
	@Override
	@Transactional
	public void insert(PedidoDetalle pedidoDetalle) {
		pedidoDetalleRepository.save(pedidoDetalle);
	}
}
