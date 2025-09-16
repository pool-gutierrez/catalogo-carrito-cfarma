package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Carrito;
import com.boticascfarma.entity.Cliente;
import com.boticascfarma.repository.CarritoRepository;
import com.boticascfarma.service.CarritoService;

@Service
public class CarritoServiceImpl implements CarritoService {

	@Autowired
	private CarritoRepository repository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Carrito> findAll() {
		return repository.findAll();
	}

	@Override
	@Transactional
	public void insert(Carrito carrito) {
		repository.save(carrito);
	}

	@Override
	@Transactional(readOnly = true)
	public Carrito findById(Integer carritoId) {
		return repository.findById(carritoId).orElse(null);
	}

	@Override
	@Transactional
	public void update(Carrito carrito) {
		repository.save(carrito);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Carrito findByCliente(Cliente cliente) {
		return repository.findByCliente(cliente);
	}
	
	@Override
	public void delete(Carrito carrito) {
		repository.delete(carrito);	
	}
}
