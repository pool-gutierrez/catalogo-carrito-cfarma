package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Sintoma;

public interface SintomaRepository extends JpaRepository<Sintoma, Integer> {

	List<Sintoma> findBySintomaIdNotAndEstado(Integer sintomaId, Boolean estado);
}
