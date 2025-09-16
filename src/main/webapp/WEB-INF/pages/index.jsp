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
    
    <div id="carrusel" class="carousel slide" data-bs-ride="true">
	    <div class="carousel-indicators">
	        <button type="button" data-bs-target="#carrusel" data-bs-slide-to="0" class="active" aria-current="true" aria-label="Slide 1"></button>
	        <button type="button" data-bs-target="#carrusel" data-bs-slide-to="1" aria-label="Slide 2"></button>
	    </div>
	    <div class="carousel-inner">
	        <div class="carousel-item active">
	            <img src="<c:url value='/img/banner-logo.jpg'/>" class="d-block w-100" alt="banner-logo">
	        </div>
	        <div class="carousel-item">
	            <img src="<c:url value='/img/banner-info.jpg'/>" class="d-block w-100" alt="banner">
	        </div>
	    </div>
	    <button class="carousel-control-prev" type="button" data-bs-target="#carrusel" data-bs-slide="prev">
	        <span class="carousel-control-prev-icon" aria-hidden="true"></span>
	        <span class="visually-hidden">Previo</span>
	    </button>
	    <button class="carousel-control-next" type="button" data-bs-target="#carrusel" data-bs-slide="next">
	        <span class="carousel-control-next-icon" aria-hidden="true"></span>
	        <span class="visually-hidden">Siguiente</span>
	    </button>
	</div>
	
	<c:if test="${!empty otrosProductos}">
		<section class="bg-secondary bg-opacity-10 pt-5">
			<div class="container px-4 px-lg-5 mt-5">
				<c:if test="${mensaje != null}">
					<div class="alert alert-warning d-flex align-items-center mb-4"
						role="alert">
						<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-circle-exclamation"></i></span>
						<div class="alert-dismissible fade show">
							${mensaje}
							<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
						</div>
					</div>
				</c:if>
				<c:if test="${param.stock != null}">
					<div class="alert alert-warning d-flex align-items-center mb-4"
						role="alert">
						<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-circle-exclamation"></i></span>
						<div class="alert-dismissible fade show">
							No puede agregar más unidades del producto porque ya no se cuenta con suficiente stock.
							<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
						</div>
					</div>
				</c:if>
				<h2 class="fw-bolder mb-4">Productos recientes</h2>
				<div id="carouselProd"
					class="carousel slide carousel-dark" data-bs-ride="carousel">
					<div class="carousel-inner">
						<div class="carousel-item active">
							<div
								class="row gx-4 row-cols-2 row-cols-md-3 row-cols-xl-4 justify-content-center">
								<c:forEach begin="0" end="3" var="prod"
									items="${otrosProductos}">
									<div class="col mb-4">
										<%@include file="includes/producto_card.jsp"%>
									</div>
								</c:forEach>
							</div>
						</div>
						<c:if test="${otrosProductos.size()>4}">
							<div class="carousel-item">
								<div
									class="row gx-4 row-cols-2 row-cols-md-3 row-cols-xl-4 justify-content-center">
									<c:forEach begin="4" end="7" var="prod"
										items="${otrosProductos}">
										<div class="col mb-4">
											<%@include file="includes/producto_card.jsp"%>
										</div>
									</c:forEach>
								</div>
							</div>
						</c:if>
						<c:if test="${otrosProductos.size()>8}">
							<div class="carousel-item">
								<div
									class="row gx-4 row-cols-2 row-cols-md-3 row-cols-xl-4 justify-content-center">
									<c:forEach begin="4" end="7" var="prod"
										items="${otrosProductos}">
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
	
	<section class="bg-secondary bg-opacity-10 py-5">
		<div class="container px-4 px-lg-5 pb-5">
			<h2 class="fw-bolder mb-4">Todos nuestros productos</h2>
			<div class="row gx-4 row-cols-2 row-cols-md-3 row-cols-xl-4 justify-content-center">
				<c:forEach var="prod" items="${productos}">
					<div class="col mb-4">
						<%@include file="includes/producto_card.jsp"%>
					</div>
				</c:forEach>

			</div>
		</div>
	</section>
	
	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>