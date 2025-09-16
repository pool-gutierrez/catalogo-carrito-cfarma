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
					<div class="p-4 col-sm-12 col-md-12 col-lg-9">
						<h4 class="text-secondary">Boticas C farma</h4>
						<h4 class="d-flex justify-content-between align-items-center mb-3">
							<span>Nosotros</span>
						</h4>
						<div class="mb-3">
							<span class="fs-4"> Somos una cadena de farmacias
								comercializadora de medicamentos y productos de higiene, de
								cuidado personal y de belleza brindando siempre una atención de
								calidad</span>
						</div>
						<hr class="text-secondary">
						<h4 class="d-flex justify-content-between align-items-center mb-3">
							<span>Misión</span>
						</h4>
						<div class="mb-3">
							<span class="fs-4"> Ofrecer a todos nuestros clientes
								medicamentos, productos de higiene y de cuidado personal de
								calidad garantizada, bajo la guía de excelentes profesionales en
								farmacia que velarán por su bienestar y salud, siempre con
								precios justos y una atención de calidad.</span>
						</div>
						<hr class="text-secondary">
						<h4 class="d-flex justify-content-between align-items-center mb-3">
							<span>Visión</span>
						</h4>
						<div class="mb-3">
							<span class="fs-4"> Expandirnos en toda Lima para llevar
								salud a muchas más personas y ser reconocidos como la cadena de
								boticas que vela por el bienestar de la salud y los bolsillos de
								nuestros clientes, brindando siempre una atención de calidad.</span>
						</div>
					</div>

					<div class="p-4 col-sm-6 col-md-6 col-lg-3">
						<img src="<c:url value='/img/logo-empresa.png'/>"
							class="d-block w-100" alt="banner-logo">
					</div>
				</div>
			</main>
		</div>
	</section>

	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>