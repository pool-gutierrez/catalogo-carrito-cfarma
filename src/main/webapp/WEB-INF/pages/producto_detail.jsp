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
				<div class="bg-white row p-4 rounded mb-5">
					<c:if test="${mensaje != null}">
						<div class="alert alert-warning d-flex align-items-center mb-4" role="alert">
							<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-circle-exclamation"></i></span>
							<div class="alert-dismissible fade show">
								${mensaje}
								<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
							</div>
						</div>
					</c:if>
					<c:if test="${param.stock != null}">
						<div class="alert alert-warning d-flex align-items-center mb-4" role="alert">
							<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-circle-exclamation"></i></span>
							<div class="alert-dismissible fade show">
								No puede agregar más unidades del producto porque ya no se cuenta con suficiente stock.
								<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
							</div>
						</div>
					</c:if>
					<c:if test="${param.error != null}">
						<div class="alert alert-warning d-flex align-items-center mb-4" role="alert">
							<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-circle-exclamation"></i></span>
							<div class="alert-dismissible fade show">
								A ocurrido un error al intentar modificar su carrito
								<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
							</div>
						</div>
					</c:if>
					<div class="col-md-6">
						<img class="card-img-top" src="${producto.imagen}"
							alt="${producto.nombre}" />
					</div>
					<div class="col-md-6">
						<div class="ms-3">
							<div class="text-secondary">${producto.marca.nombre}</div>
							<p class="fs-1 fw-bold text-primary">${producto.nombre}</p>
							<p class="text-secondary">${producto.subcategoria.nombre}</p>
							<div class="fs-2 mb-3">
								<span>S/ ${producto.precioVenta}</span>
							</div>
							<hr class="text-secondary mb-3">
							<p class="lead">${producto.descripcionCorta}</p>

							<form action="/cfarma/carrito/det" method="get">
								<div class="col-12">
									<input type="hidden" value="${producto.productoId}"
										name="productoId" /> <input type="hidden"
										name="inputCantidad" id="cantidad" value="1" /> <a
										id='disminuir' onclick="disminuir()"
										class="btn btn-outline-secondary rounded-circle"> <i
										class="fa-solid fa-minus"></i>
									</a> <span class="mx-2 fs-5" id="cant">1</span> <a id='aumentar'
										onclick="aumentar()"
										class="btn btn-outline-secondary rounded-circle"> <i
										class="fa-solid fa-plus"></i>
									</a>
									<sec:authorize access="isAuthenticated()">
										<button class="ms-3 btn btn-outline-primary btn-lg <c:forEach 
												var="stock" items="${producto.itemsProductoStock}">
												<c:if test="${stock.stock == 0}">disabled</c:if></c:forEach>"
											type="submit">
											<i class="fas fa-cart-plus"></i> Añadir al carrito
										</button>
									</sec:authorize>
									<sec:authorize access="!isAuthenticated()">
										<button class="ms-3 btn btn-outline-primary btn-lg <c:forEach 
												var="stock" items="${producto.itemsProductoStock}">
												<c:if test="${stock.stock == 0}">disabled</c:if></c:forEach>"
											type="button" data-bs-toggle="modal"
											data-bs-target="#modalDet">
											<i class="fas fa-cart-plus"></i> Añadir al carrito
										</button>
									</sec:authorize>
								</div>
							</form>
							<hr class="text-secondary mb-3">
							<button type="button" class="btn btn-link" data-bs-toggle="modal" data-bs-target="#stockModal">
					            <strong class="d-inline-block"><i class="fa-solid fa-cubes"></i> Consultar stock</strong>
					        </button>
					        <div class="modal fade" id="stockModal" tabindex="-1" aria-hidden="true">
					            <div class="modal-dialog modal-dialog-scrollable modal-dialog-centered">
					                <div class="modal-content rounded-4 shadow">
					                    <div class="modal-header">
					                        <h5 class="modal-title">Consultar stock</h5>
					                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
					                    </div>
					                    <div class="modal-body">
					                        <h6 class="fw-bold">${producto.nombre}</h6>
					                        <p class="text-muted fst-italic">La cantidad de stock es referencial y 
					                        	puede cambiar al momento de tu compra.</p><hr class="mb-2">
					                        <div class="row">
					                        	<div class="col-md-8"><h6>Sede</h6></div>
					                        	<div class="col-md-4 text-end"><h6>Unid.</h6></div>
						                        <c:forEach var="stock" items="${producto.itemsProductoStock}">
						                        	<div class="col-md-8 mb-2">${stock.sede.nombre}</div>
					                        		<div class="col-md-4 mb-2 text-end">
					                        			<span class="badge rounded-pill color-back">${stock.stock}</span></div>
						                        </c:forEach>
					                        </div>
					                    </div>
					                </div>
					            </div>
					        </div>
						</div>
					</div>
				</div>

				<div class="bg-white row p-4 rounded align-items-center">
					<ul class="nav nav-tabs nav-fill" id="myTab" role="tablist">
						<li class="nav-item" role="presentation">
							<button class="nav-link active fw-bold" id="home-tab"
								data-bs-toggle="tab" data-bs-target="#home-tab-pane"
								type="button" role="tab" aria-selected="true">Descripción
								larga</button>
						</li>
						<li class="nav-item" role="presentation">
							<button class="nav-link fw-bold" id="uso-tab"
								data-bs-toggle="tab" data-bs-target="#uso-tab-pane"
								type="button" role="tab" aria-selected="false">Modo de
								uso</button>
						</li>
						<li class="nav-item" role="presentation">
							<button class="nav-link fw-bold" id="contra-tab"
								data-bs-toggle="tab" data-bs-target="#contra-tab-pane"
								type="button" role="tab" aria-selected="false">Contraindicaciones</button>
						</li>
						<li class="nav-item" role="presentation">
							<button class="nav-link fw-bold" id="adver-tab"
								data-bs-toggle="tab" data-bs-target="#adver-tab-pane"
								type="button" role="tab" aria-selected="false">Advertencia</button>
						</li>
					</ul>
					<div class="tab-content border border-top-0 rounded-bottom"
						id="myTabContent">
						<div class="tab-pane fade show active p-4" id="home-tab-pane"
							role="tabpanel" tabindex="0">${producto.descripcionLarga}</div>
						<div class="tab-pane fade p-4" id="uso-tab-pane" role="tabpanel"
							tabindex="0">${producto.modoUso}</div>
						<div class="tab-pane fade p-4" id="contra-tab-pane"
							role="tabpanel" tabindex="0">${producto.contraindicacion}</div>
						<div class="tab-pane fade p-4" id="adver-tab-pane" role="tabpanel"
							tabindex="0">${producto.advertencia}</div>
					</div>
				</div>
			</main>
		</div>
	</section>

	<c:if test="${!empty productosRelacionados}">
		<section class="py-5 bg-light">
			<div class="container px-4 px-lg-5 mt-5">
				<h2 class="fw-bolder mb-4">Productos relacionados</h2>
				<div id="carouselProd"
					class="carousel slide carousel-dark" data-bs-ride="carousel">
					<div class="carousel-inner">
						<div class="carousel-item active">
							<div
								class="row gx-4 row-cols-2 row-cols-md-3 row-cols-xl-4 justify-content-center">
								<c:forEach begin="0" end="3" var="prod"
									items="${productosRelacionados}">
									<div class="col mb-4">
										<%@include file="includes/producto_card.jsp"%>
									</div>
								</c:forEach>
							</div>
						</div>
						<c:if test="${productosRelacionados.size()>4}">
							<div class="carousel-item">
								<div
									class="row gx-4 row-cols-2 row-cols-md-3 row-cols-xl-4 justify-content-center">
									<c:forEach begin="4" end="7" var="prod"
										items="${productosRelacionados}">
										<div class="col mb-4">
											<%@include file="includes/producto_card.jsp"%>
										</div>
									</c:forEach>
								</div>
							</div>
						</c:if>
					</div>
					<button class="carousel-control-prev" type="button"
						data-bs-target="#carouselProd" data-bs-slide="prev">
						<span class="carousel-control-prev-icon" aria-hidden="true"></span>
						<span class="visually-hidden">Previo</span>
					</button>
					<button class="carousel-control-next" type="button"
						data-bs-target="#carouselProd" data-bs-slide="next">
						<span class="carousel-control-next-icon" aria-hidden="true"></span>
						<span class="visually-hidden">Siguiente</span>
					</button>
				</div>
			</div>
		</section>
	</c:if>

	<sec:authorize access="!isAuthenticated()">
		<div class="modal fade" tabindex="-1" role="dialog" id="modalDet">
			<div class="modal-dialog" role="document">
				<div class="modal-content rounded-4 shadow borde">
					<div class="modal-header border-bottom-0">
						<h5 class="modal-title">Inicie sesión</h5>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Close"></button>
					</div>
					<div class="modal-body py-0">
						<p>Inicie sesión para poder realizar sus pedidos y guardar
							toda su información, si no tiene una cuenta puede registrarse, le
							tomará menos de 1 minuto.</p>
					</div>
					<div class="modal-footer flex-column border-top-0">
						<a href="/cfarma/login"
							class="btn btn-lg btn-primary w-100 mx-0 mb-2">Iniciar sesión</a>
						<a href="/cfarma/cuenta/registrar"
							class="btn btn-lg btn-light w-100 mx-0">Registrarme</a>
					</div>
				</div>
			</div>
		</div>
	</sec:authorize>

	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>