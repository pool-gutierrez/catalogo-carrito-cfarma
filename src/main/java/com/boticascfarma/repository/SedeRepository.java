package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Distrito;
import com.boticascfarma.entity.Sede;

public interface SedeRepository extends JpaRepository<Sede, Integer> {
	List<Sede> findByRecepcionPedido(Boolean recepcionPedido);
	List<Sede> findByDistritoAndRecepcionPedido(Distrito distrio, Boolean recepcionPedido);
	List<Sede> findByEstado(Boolean estado);
}
