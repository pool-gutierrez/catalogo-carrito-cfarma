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

	<section class="py-5">
		<div class="container">
			<div class="row">
				<div class="col-md-3 mb-5">
					<%@include file="includes/nav_filter_sintoma.jsp"%>
				</div>
				<div class="col-md-9 mb-5">
					<div
						class="p-3 border border-secondary border-opacity-10 rounded mb-3">
						<div class="row">
							<div class="col"></div>
							<div class="col"></div>
							<div class="col text-end">
								<select class="form-select" id="order-products">
									<option value="" hidden="true" selected>Ordenar por...</option>
									<option>Por nombre de la A - Z</option>
									<option>Por nombre de la Z - A</option>
									<option>Por precio menor a mayor</option>
									<option>Por precio mayor a menor</option>
								</select>
							</div>
						</div>
					</div>
					<div id="container-loader" style="display: none;">
						<div class="text-center">
							<div class="spinner-grow text-secondary" role="status"
								style="width: 4rem; height: 4rem;" role="status">
								<span class="visually-hidden">Cargando...</span>
							</div>
						</div>
					</div>
					<div class="row" id="product-section">
						<c:forEach var="prod" items="${medicamentos}">
							<div class="col-sm-6 col-md-6 col-lg-4 mb-4 product-1">
								<span class="visually-hidden">${prod.nombre}</span>
								<%@include file="includes/producto_card.jsp"%>
							</div>

							<div class="col-sm-6 col-md-6 col-lg-4 mb-4 product-2"
								style="display: none;">
								<span class="visually-hidden">${prod.precioVenta}</span>
								<%@include file="includes/producto_card.jsp"%>
							</div>
						</c:forEach>
					</div>
				</div>
			</div>
		</div>
	</section>

	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>