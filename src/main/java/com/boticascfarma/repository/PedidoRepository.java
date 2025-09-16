package com.boticascfarma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
	
}
