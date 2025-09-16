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
							<span class="bi flex-shrink-0 me-3"><i
								class="fa-solid fa-circle-exclamation"></i></span>
							<div class="alert-dismissible fade show">
								${mensaje}
								<button type="button" class="btn-close" data-bs-dismiss="alert"
									aria-label="Close"></button>
							</div>
						</div>
					</c:if>
					<div class="p-4 col-sm-12 col-md-12 col-lg-6">
						<h4 class="d-flex justify-content-between align-items-center mb-3">
							<span>Distritos con cobertura</span>
						</h4>
						<span class="fs-5 text-secondary">LLegamos solo a los
							siguientes distritos de Lima</span>

						<ol class="list-group list-group-flush list-group-numbered mb-3">
							<c:forEach var="distrito" items="${distritos}">
								<li
									class="list-group-item list-group-item-action d-flex justify-content-between">
									<div class="ms-2 me-auto fs-3">
										<i
											class="fa-solid fa-building-circle-arrow-right text-secondary"></i>
										${distrito.nombre}
									</div>
								</li>

							</c:forEach>
						</ol>
					</div>

					<div class="p-4 col-sm-6 col-md-6 col-lg-6">
						<h4 class="d-flex justify-content-between align-items-center mb-3">
							<span>Horario de atención</span>
						</h4>
						<ul class="list-group list-group-flush mb-3">
							<li
								class="list-group-item list-group-item-action justify-content-between">
								<h5 class="my-0">
									<i class="fa-solid fa-business-time text-secondary"></i>
									Horario en general
								</h5> <span class="fs-5 text-secondary mt-4">7:00 am a 9:00 pm</span>
							</li>
							<c:forEach var="horario" items="${horarios}">
								<c:if test="${horario.horarioEntregaId==0}">
									<li
										class="list-group-item list-group-item-action justify-content-between">
										<h5 class="my-0">
											<i class="fa-solid fa-clock text-secondary"></i>
											${horario.tipoEntrega.nombre}
										</h5> <span class="fs-5 text-secondary mt-4">
											${horario.descripcion}</span>
									</li>
								</c:if>
								<c:if test="${horario.tipoEntrega.tipoEntregaId==2}">
									<li
										class="list-group-item list-group-item-action justify-content-between">
										<h5 class="my-0">
											<i class="fa-solid fa-clock text-secondary"></i>
											${horario.tipoEntrega.nombre}
										</h5> <span class="fs-5 text-secondary mt-4">
											${horario.descripcion}</span>
									</li>
								</c:if>
							</c:forEach>
						</ul>
					</div>
				</div>
			</main>
		</div>
	</section>

	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>