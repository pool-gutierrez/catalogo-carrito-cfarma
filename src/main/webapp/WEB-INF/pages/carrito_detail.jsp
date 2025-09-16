<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>

<!DOCTYPE html>
<html>
<head>
	<title>Boticas C Farma</title>
	<%@include file="includes/head.jsp"%>
</head>
<body>
	<%@include file="includes/menu.jsp"%>
	
	<section class="bg-secondary bg-opacity-10 py-5">
		<div class="container my-5">
	        <main class="my-5">
				<div class="bg-white row p-2 rounded underlined">
					<c:if test="${mensaje != null}">
						<div class="alert alert-warning d-flex align-items-center"
							role="alert">
							<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-circle-exclamation"></i></span>
							<div class="alert-dismissible fade show">
								${mensaje}
								<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
							</div>
						</div>
					</c:if>
					<div class="p-4 col-sm-12 col-md-12 col-lg-9">
	                    <h4 class="d-flex justify-content-between align-items-center mb-3">
	                        <span>Mi carrito</span>
	                    </h4>
	                    <div class="table-responsive-lg mb-3">
							<table id="tblCarrito" class="table table-hover align-middle">
								<thead>
									<tr>
										<th class="text-center">Producto</th>
										<th class="text-center">Precio</th>
										<th class="text-center">Cantidad</th>
										<th class="text-center">Subtotal</th>
										<th class="text-center">Quitar</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${carrito}">
										<tr>
											<td><img alt="${list.producto.nombre}"
												src="${list.producto.imagen}" width="80">
												${list.producto.nombre}</td>
											<td class="text-center">S/ ${list.producto.precioVenta}</td>
											<td class="text-center"><a href="/cfarma/carrito/quitar/${list.producto.productoId}"
													class="btn btn-outline-secondary rounded-circle btn-sm
													<c:if test="${list.cantidad == 1}">disabled</c:if>">
													<i class="fa-solid fa-minus"></i>
												</a>
												<span class="mx-1">${list.cantidad}</span>
												<a href="/cfarma/carrito/aumentar/${list.producto.productoId}"
													class="btn btn-outline-success rounded-circle btn-sm">
													<i class="fa-solid fa-plus"></i>
												</a>
											</td>
											<td class="text-center">S/ ${Math.round((list.producto.precioVenta * list.cantidad)*100.0)/100.0}</td>
											<td class="text-center">
												<a href="/cfarma/carrito/detalle/eliminar/${list.producto.productoId}"
													class="btn btn-outline-danger rounded-circle btn-sm">
													<i class="fa-solid fa-trash"></i>
												</a>
											</td>
										</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>
	                </div>
					
	                <div class="p-4 col-sm-6 col-md-6 col-lg-3">
	                    <h4 class="d-flex justify-content-between align-items-center mb-3">
	                        <span>Total de productos</span>
	                        <span class="badge bg-primary rounded-pill">${contador}</span>
	                    </h4>
	                    <ul class="list-group list-group-flush mb-3">
	                        <li class="list-group-item d-flex justify-content-between lh-sm">
	                            <div>
	                            	<span>Subtotal del carrito</span>
	                            </div>
	                            <span class="text-muted">S/ ${monto}</span>
	                        </li>
	                        <li class="list-group-item d-flex justify-content-between">
	                            <h6>Total (Soles)</h6>
	                            <strong>S/ ${monto}</strong>
	                        </li>
	                        <li class="list-group-item d-flex justify-content-center text-center">
	                            <span>El costo de envío no está incluído en el total</span>
	                        </li>
	                    </ul>
	                    <div class="d-grid gap-2 mb-3">
							<A class="btn btn-primary" href="/cfarma/pedido/realizar">Comprar ahora</A>
							<A class="btn btn-outline-secondary" href="/cfarma/">Seguir comprando</A>
						</div>
	                </div>
				</div>
	        </main>
	    </div>
	</section>

	<%@include file="includes/footer.jsp"%>
</body>
</html>