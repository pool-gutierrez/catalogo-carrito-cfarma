package com.boticascfarma.service;

import com.boticascfarma.entity.Cliente;

public interface ClienteService {

	void insert(Cliente cliente);
	Cliente findByCorreo(String correo);
	Cliente findById(Integer clienteId);
	void update(Cliente cliente);
	Cliente findByDni(String dni);
}
