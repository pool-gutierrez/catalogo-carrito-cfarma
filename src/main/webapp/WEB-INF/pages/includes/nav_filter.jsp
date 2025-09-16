<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<nav id="navbar-example3"
	class="navbar bg-light flex-column align-items-stretch p-3">
	<a class="navbar-brand"><span class="fs-3">Categorías</span></a>
	<hr>
	<nav class="nav nav-pills flex-column">
		<c:forEach var="categoria" items="${categorias}">
			<c:if test="${categoria.categoriaId == categoriaId}">
				<a class="nav-link active item-efect"
					href="/cfarma/producto/categoria/${categoria.categoriaId}">${categoria.nombre}</a>
				<nav class="nav nav-pills flex-column">
					<c:forEach var="subcategoria" items="${subcategorias}">
						<c:if test="${subcategoria.subcategoriaId == subcategoriaId}">
							<a class="nav-link ms-3 my-1 bg-secondary bg-opacity-10 item-efect"
								href="/cfarma/producto/categoria/${categoria.categoriaId}/${subcategoria.subcategoriaId}">
								<i class="fa-solid fa-circle-check"></i> ${subcategoria.nombre}
							</a>
						</c:if>
						<c:if test="${subcategoria.subcategoriaId != subcategoriaId}">
							<a class="nav-link ms-3 my-1 item-efect"
								href="/cfarma/producto/categoria/${categoria.categoriaId}/${subcategoria.subcategoriaId}">
								<i class="fa-solid fa-check"></i> ${subcategoria.nombre}</a>
						</c:if>
					</c:forEach>
				</nav>
			</c:if>
			<c:if test="${categoria.categoriaId != categoriaId}">
				<a class="nav-link item-efect"
					href="/cfarma/producto/categoria/${categoria.categoriaId}">${categoria.nombre}</a>
			</c:if>
		</c:forEach>
	</nav>
	<c:if test="${subcategoria.subcategoriaId != subcategoriaId}">
		<hr>
		<a class="btn btn-outline-secondary" href="/cfarma/producto/categoria/${categoriaId}">Mostrar
			todo</a>
	</c:if>
</nav>