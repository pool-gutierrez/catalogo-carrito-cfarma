<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>

<div class="offcanvas offcanvas-end" tabindex="-1" id="offcanvasRight"
	aria-labelledby="offcanvasRightLabel">
	<div class="offcanvas-header border-bottom">
		<h5 class="offcanvas-title" id="offcanvasRightLabel">Tu carrito</h5>
		<button type="button" class="btn-close" data-bs-dismiss="offcanvas"
			aria-label="Close"></button>
	</div>
	<div class="offcanvas-body">
		<c:if test="${empty carrito}">
			<div class="text-center">
				<i class="fa-solid fa-cart-arrow-down text-custom-high"></i>
			</div>
			<p class="text-center fs-5 text mt-3">¡Tu carrito está vacío!</p>
			<c:if test="${carrito == null}">
				<p class="text-center fs-5 text">
					<a href="/cfarma/login" class="text-decoration-none">Inicie
						sesión</a> para guardar su carrito.
				</p>
			</c:if>
		</c:if>
		<c:if test="${!empty carrito}">
			<c:forEach var="card" items="${carrito}">
                <div class="col-md-12">
	                <div class="row g-0 overflow-hidden flex-md-row my-2 mx-2 h-md-250 position-relative">
	                    <div class="col-auto d-none d-lg-block">
                        	<a href="/cfarma/producto/${card.producto.productoId}">
                        		<img class="rounded float-start" alt="${card.producto.nombre}" 
                        			src="${card.producto.imagen}" height="80" />
                        	</a>
	                    </div>
	                    <div class="col p-2 d-flex flex-column position-static">
	                    	<div class="row">
	                    		<div class="col-8">
	                    			<a href="/cfarma/producto/${card.producto.productoId}">
	                    				<strong class="d-inline-block">${card.producto.nombre}</strong>
	                    			</a>
	                    		</div>
	                    		<div class="col-4 text-end">
	                    			<a href="/cfarma/carrito/eliminar/${card.producto.productoId}" 
	                    				class="btn btn-outline-danger tbn-sm">
	                    				<i class="fa-solid fa-trash"></i>
                        			</a>
	                    		</div>
	                    	</div>
	                    	<div>
	                    		<span class="card-text">S/ ${card.producto.precioVenta}</span>
	                    		<span class="text-secondary mb-3">x ${card.cantidad}</span>
	                    	</div>
	                    </div>
	                </div>
	                <hr>
	            </div>
			</c:forEach>
		</c:if>
	</div>
	<hr class="mb-3">
	<c:if test="${!empty carrito}">
		<div class="offcanvas-footer">
			<div class="row m-2">
				<div class="col-md-6 text-start fs-5">Subtotal</div>
				<div class="col-md-6 text-end fs-5 fw-bold">S/ ${monto}</div>
			</div>
			<div class="d-grid gap-2 m-2">
				<a href="/cfarma/carrito/detalle" class="btn btn-outline-secondary">Ver
					detalle del carrito</a>
				<a href="/cfarma/pedido/realizar"
					class="btn btn-primary">Finalizar compra</a>
			</div>
		</div>
	</c:if>
</div>