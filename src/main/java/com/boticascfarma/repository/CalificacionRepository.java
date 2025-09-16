package com.boticascfarma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Calificacion;
import com.boticascfarma.entity.Pedido;

public interface CalificacionRepository extends JpaRepository<Calificacion, Integer> {

	Calificacion findByPedido(Pedido pedido);
}
