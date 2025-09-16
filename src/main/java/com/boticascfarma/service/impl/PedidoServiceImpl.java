package com.boticascfarma.service.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.repository.PedidoRepository;
import com.boticascfarma.service.PedidoService;

@Service
public class PedidoServiceImpl implements PedidoService {

	@Autowired
	private PedidoRepository pedidoRepository;
	@Autowired
	private EntityManager entityManager;
	
	@Override
	@Transactional
	public void insert(Pedido pedido) {
		pedidoRepository.save(pedido);	
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findByCliente(String correo) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		Join<Pedido, Cliente> rootCliente = rootPedido.join("cliente");
		query.where(builder.equal(rootCliente.get("correo"), correo));
		query.orderBy(builder.desc(rootPedido.get("fechaRegistro")));
		query.select(rootPedido);
		
		return entityManager.createQuery(query).getResultList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public Pedido findById(Integer pedidoId) {
		return pedidoRepository.findById(pedidoId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(Pedido pedido) {
		pedidoRepository.save(pedido);
	}
}
