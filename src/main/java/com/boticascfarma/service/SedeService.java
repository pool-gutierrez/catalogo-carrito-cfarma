package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Distrito;
import com.boticascfarma.entity.Sede;

public interface SedeService {
	List<Sede> findByRecepcionPedido(Boolean recepcionPedido);
	List<Sede> findAll();
	List<Sede> findByDistritoAndRecepcionPedido(Distrito distrio, Boolean recepcionPedido);
}
