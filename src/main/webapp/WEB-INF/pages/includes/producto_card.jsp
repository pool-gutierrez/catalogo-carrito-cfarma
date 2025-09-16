<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="card h-100 shadow p-2 rounded-3 single-product">
	<div class="product-image">
		<a href="/cfarma/producto/${prod.productoId}"> <img
			class="card-img-top img-fluid efect" alt="${prod.nombre}"
			src="${prod.imagen}" />
		</a>
	</div>
	<div class="card-body pb-0 product-info">
		<span class="category">${prod.subcategoria.nombre}</span>
		<h4 class="title">
			<a href="/cfarma/producto/${prod.productoId}">${prod.nombre}
			</a>
		</h4>
		<div class="price">
			<span>S/ ${prod.precioVenta}</span>
		</div>
	</div>
	
	<div class="card-footer pt-0 border-top-0 bg-transparent">
		<div class="d-grid">
			<a class="btn btn-outline-primary <c:forEach var="stock" items="${prod.itemsProductoStock}"><c:if test="${stock.stock == 0}">disabled</c:if></c:forEach>"
				href="/cfarma/carrito/ind/${prod.productoId}"
				<sec:authorize access="!isAuthenticated()">
						data-bs-toggle="modal" data-bs-target="#modal${prod.productoId}"
					</sec:authorize>><i
				class="fa-solid fa-cart-plus"></i> Añadir al carrito</a>
			<sec:authorize access="!isAuthenticated()">
				<div class="modal fade" tabindex="-1" role="dialog" id="modal${prod.productoId}">
		            <div class="modal-dialog" role="document">
		                <div class="modal-content rounded-4 shadow borde">
		                    <div class="modal-header border-bottom-0">
		                        <h5 class="modal-title">Inicie sesión</h5>
		                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
		                    </div>
		                    <div class="modal-body py-0">
		                        <p>Inicie sesión para poder realizar sus pedidos y guardar toda su información, si no tiene una cuenta puede registrarse, le tomará menos de 1 minuto.</p>
		                    </div>
		                    <div class="modal-footer flex-column border-top-0">
		                        <a href="/cfarma/login" class="btn btn-lg btn-primary w-100 mx-0 mb-2">Iniciar sesión</a>
		                        <a href="/cfarma/cuenta/registrar" class="btn btn-lg btn-light w-100 mx-0">Registrarme</a>
		                    </div>
		                </div>
		            </div>
		        </div>
			</sec:authorize>
		</div>
	</div>
</div>