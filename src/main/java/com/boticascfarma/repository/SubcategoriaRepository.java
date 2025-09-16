package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.entity.Subcategoria;

public interface SubcategoriaRepository extends JpaRepository<Subcategoria, Integer> {

	List<Subcategoria> findByEstado(Boolean estado);
	List<Subcategoria> findByCategoriaAndEstado(Categoria categoria, Boolean estado);
}
