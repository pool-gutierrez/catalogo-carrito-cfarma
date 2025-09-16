package com.boticascfarma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Distrito;

public interface DistritoRepository extends JpaRepository<Distrito, Integer> {
	Distrito findByNombre(String nombre);
}
