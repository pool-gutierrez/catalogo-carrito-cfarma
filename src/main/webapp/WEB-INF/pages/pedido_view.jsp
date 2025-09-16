<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.time.format.DateTimeFormatter" %>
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

	<section class="py-5 bg-secondary bg-opacity-10 py-5">
		<div class="container px-4 px-lg-5 mt-5">
			<c:if test="${mensaje != null}">
				<div class="alert alert-danger d-flex align-items-center mb-4"
					role="alert">
					<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
					<div class="alert-dismissible fade show">
						<span>${mensaje}</span>
						<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</div>
			</c:if>
			<c:if test="${param.success != null}">
				<div class="alert alert-success d-flex align-items-center mb-4"
					role="alert">
					<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
					<div class="alert-dismissible fade show">
						<span>Su pedido ha sido registrado con éxito, en breve será atendido por nuestros personal.</span>
						<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</div>
			</c:if>
			
			<h3>Mis pedidos</h3>
			<hr class="mb-4">
			<div class="row justify-content-center">
				<c:forEach var="list" items="${pedidos}">
					<div class="col-sm-6 mb-4">
						<div class="card shadow underlined efect">
							<div class="card-header">
								<div class="row">
									<div class="col-sm-6 text-start">
										<h5 class="card-title">Pedido N°${list.pedidoId}</h5>
									</div>
									<div class="col-sm-6 text-end">
										<c:if test="${list.estado == 'PENDIENTE'}">
											<span class="text-warning fw-bold">${list.estado}</span>
										</c:if>
										<c:if test="${list.estado == 'ATENDIDO'}">
											<span class="text-info fw-bold">${list.estado}</span>
										</c:if>
										<c:if test="${list.estado == 'ENVIADO'}">
											<span class="text-primary fw-bold">${list.estado}</span>
										</c:if>
										<c:if test="${list.estado == 'CERRADO'}">
											<span class="text-success fw-bold">${list.estado}</span>
										</c:if>
										<c:if test="${list.estado == 'CANCELADO'}">
											<span class="text-danger fw-bold">${list.estado}</span>
										</c:if>
									</div>
								</div>
							</div>
							<div class="card-body">
								<div class="row">
									<div class="col-sm-6 text-start">Fecha de registro:</div>
									<div class="col-sm-6 text-end fw-bold">
										<p class="card-text">
											${list.fechaRegistro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}
										</p>
									</div>
									<div class="col-sm-6 text-start">Monto total:</div>
									<div class="col-sm-6 text-end fw-bold">
										<p class="card-text">S/ ${list.montoTotal}</p>
									</div>
									<div class="col-sm-6 text-start">Tipo de entrega:</div>
									<div class="col-sm-6 text-end fw-bold">
										<p class="card-text">${list.tipoEntrega.nombre}</p>
									</div>
									<div class="col-sm-6 text-start">Comprobante:</div>
									<div class="col-sm-6 text-end fw-bold">
										<c:if test="${list.estado == 'PENDIENTE' || list.estado == 'CANCELADO'}">
											<p class="card-text">--</p>
										</c:if>
										<c:if test="${list.estado != 'PENDIENTE' && list.estado != 'CANCELADO'}">
											<p class="card-text">${list.tipoComprobante.nombre}</p>
										</c:if>
									</div>
									<div class="col-sm-6 text-start">Número de comprobante:</div>
									<div class="col-sm-6 text-end fw-bold">
										<c:if test="${list.estado == 'PENDIENTE' || list.estado == 'CANCELADO'}">
											<p class="card-text">--</p>
										</c:if>
										<c:if test="${list.estado != 'PENDIENTE' && list.estado != 'CANCELADO'}">
											<p class="card-text">${list.serieComprobante}-
												${list.numeroComprobante}</p>
										</c:if>
									</div>
									<div class="col-sm-6 mt-2"></div>
									<div class="col-sm-6 mt-2 text-end fw-bold">
										<a class="btn btn-outline-primary mt-auto"
											href="/cfarma/pedido/${list.pedidoId}">
												<i class="fas fa-eye"></i> Ver detalle
										</a>
									</div>
								</div>
							</div>
						</div>
					</div>
				</c:forEach>
			</div>
		</div>
	</section>

	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>