package com.boticascfarma.service.impl;

import java.util.ArrayList;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.repository.ClienteRepository;
import com.boticascfarma.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService, UserDetailsService {

	@Autowired
	private ClienteRepository repository;
	
	@Override
	@Transactional
	public void insert(Cliente cliente) {
		repository.save(cliente);
	}

	@Override
	@Transactional(readOnly = true)
	public Cliente findByCorreo(String correo) {
		return repository.findByCorreo(correo);
	}

	@Override
	@Transactional(readOnly = true)
	public Cliente findById(Integer clienteId) {
		return repository.findById(clienteId).orElse(null);
	}

	@Override
	@Transactional
	public void update(Cliente cliente) {
		repository.save(cliente);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Cliente findByDni(String dni) {
		return repository.findByDni(dni);
	}
	
	@Override
	public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
		Cliente cliente = findByCorreo(correo);
		
		Collection<GrantedAuthority> authorities = new ArrayList<>();
		GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_CLIENTE");
		authorities.add(authority);
		
		if (cliente != null) {
			return new User(cliente.getCorreo(), cliente.getContrasena(), true, true, true,true, authorities);
		}

		throw new UsernameNotFoundException("Correo " + correo + " no existe en la BD.");
	}
}
