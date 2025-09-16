package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Sintoma;
import com.boticascfarma.repository.SintomaRepository;
import com.boticascfarma.service.SintomaService;

@Service
public class SintomaServiceImpl implements SintomaService {

	@Autowired
	private SintomaRepository sintomaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Sintoma> findAll() {
		return sintomaRepository.findBySintomaIdNotAndEstado(1, true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Sintoma findById(Integer sintomaId) {
		return sintomaRepository.findById(sintomaId).orElse(null);
	}
}
