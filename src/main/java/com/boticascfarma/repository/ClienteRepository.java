package com.boticascfarma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

	Cliente findByCorreo(String correo);
	Cliente findByDni(String dni);
}
