package com.boticascfarma.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.entity.Sintoma;
import com.boticascfarma.entity.Subcategoria;
import com.boticascfarma.repository.ProductoRepository;
import com.boticascfarma.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {

	@Autowired
	private ProductoRepository productoRepository;
	@Autowired
	private EntityManager entityManager;

	@Override
	@Transactional(readOnly = true)
	public List<Producto> findAll() {
		return productoRepository.findByEstado(true);
	}

	@Override
	@Transactional(readOnly = true)
	public Producto findById(Integer productoId) {
		return productoRepository.findById(productoId).orElse(null);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Producto> findBySubcategoria(Subcategoria subcategoria) {
		return productoRepository.findBySubcategoria(subcategoria);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Producto> filterBySubcategoria(Subcategoria subcategoria) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Producto> query = builder.createQuery(Producto.class);
		Root<Producto> rootProducto = query.from(Producto.class);
		Join<Producto, ProductoStock> rootStock = rootProducto.join("itemsProductoStock");
		Predicate filtroEstado = builder.equal(rootProducto.get("estado"), true);
		Predicate filtroStock = builder.greaterThan(rootStock.get("stock"), 0);
		Predicate filtroSubcategoria = builder.equal(rootProducto.get("subcategoria"), subcategoria);
		Predicate consultaFinal = builder.and(filtroEstado, filtroStock, filtroSubcategoria);
		query.where(consultaFinal);
		query.select(rootProducto).distinct(true);
		return entityManager.createQuery(query).getResultList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<Producto> filterByCategoria(Categoria categoria) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Producto> query = builder.createQuery(Producto.class);
		Root<Producto> rootProducto = query.from(Producto.class);
		Join<Producto, Subcategoria> rootSubcategoria = rootProducto.join("subcategoria");
		Join<Producto, ProductoStock> rootStock = rootProducto.join("itemsProductoStock");
		Predicate filtroEstado = builder.equal(rootProducto.get("estado"), true);
		Predicate filtroStock = builder.greaterThan(rootStock.get("stock"), 0);
		Predicate filtroCategoria = builder.equal(rootSubcategoria.get("categoria"), categoria);
		Predicate consultaFinal = builder.and(filtroEstado, filtroStock, filtroCategoria);
		query.where(consultaFinal);
		query.select(rootProducto).distinct(true);
		return entityManager.createQuery(query).getResultList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<Producto> findBySintoma() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Producto> query = builder.createQuery(Producto.class);
		Root<Producto> rootProducto = query.from(Producto.class);
		Join<Producto, Sintoma> rootSintoma = rootProducto.join("sintoma");
		Join<Producto, ProductoStock> rootStock = rootProducto.join("itemsProductoStock");
		Predicate filtroEstado = builder.equal(rootProducto.get("estado"), true);
		Predicate filtroStock = builder.greaterThan(rootStock.get("stock"), 0);
		Predicate filtroSintoma = builder.notEqual(rootSintoma.get("sintomaId"), 1);
		Predicate consultaFinal = builder.and(filtroEstado, filtroStock, filtroSintoma);
		query.where(consultaFinal);
		query.select(rootProducto).distinct(true);
		return entityManager.createQuery(query).getResultList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<Producto> filterBySintoma(Integer sintomaId) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Producto> query = builder.createQuery(Producto.class);
		Root<Producto> rootProducto = query.from(Producto.class);
		Join<Producto, Sintoma> rootSintoma = rootProducto.join("sintoma");
		Join<Producto, ProductoStock> rootStock = rootProducto.join("itemsProductoStock");
		Predicate filtroEstado = builder.equal(rootProducto.get("estado"), true);
		Predicate filtroStock = builder.greaterThan(rootStock.get("stock"), 0);
		Predicate filtroSintoma = builder.equal(rootSintoma.get("sintomaId"), sintomaId);
		Predicate consultaFinal = builder.and(filtroEstado, filtroStock, filtroSintoma);

		query.where(consultaFinal);
		query.select(rootProducto).distinct(true);
		return entityManager.createQuery(query).getResultList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Producto> findByNoSintoma() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Producto> query = builder.createQuery(Producto.class);
		Root<Producto> rootProducto = query.from(Producto.class);
		Join<Producto, Sintoma> rootSintoma = rootProducto.join("sintoma");
		Join<Producto, ProductoStock> rootStock = rootProducto.join("itemsProductoStock");
		Predicate filtroEstado = builder.equal(rootProducto.get("estado"), true);
		Predicate filtroStock = builder.greaterThan(rootStock.get("stock"), 0);
		Predicate filtroSintoma = builder.equal(rootSintoma.get("sintomaId"), 1);
		Predicate consultaFinal = builder.and(filtroEstado, filtroStock, filtroSintoma);
		query.where(consultaFinal);
		query.orderBy(builder.desc(rootProducto.get("productoId")));
		query.select(rootProducto).distinct(true);
		return entityManager.createQuery(query).getResultList();
	}

	@Override
	public Integer findByLessStock(Producto producto) {
		List<Integer> listStock = new ArrayList<>();
		for (ProductoStock stock : producto.getItemsProductoStock()) {
			listStock.add(stock.getStock());
		}
		return Collections.min(listStock);
	}
}
