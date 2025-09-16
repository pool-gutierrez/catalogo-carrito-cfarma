package com.boticascfarma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Carrito;
import com.boticascfarma.entity.Cliente;

public interface CarritoRepository extends JpaRepository<Carrito, Integer> {

	public abstract Carrito findByCliente(Cliente cliente);
}
