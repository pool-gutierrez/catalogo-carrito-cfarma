package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.Subcategoria;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

	List<Producto> findByEstado(Boolean estado);
	List<Producto> findBySubcategoria(Subcategoria subcategoria);
}
