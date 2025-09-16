package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Sintoma;

public interface SintomaService {

	List<Sintoma> findAll();
	Sintoma findById(Integer sintomaId);
}
