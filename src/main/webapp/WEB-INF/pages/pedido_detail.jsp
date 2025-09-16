<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.time.format.DateTimeFormatter"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<%@include file="includes/head.jsp"%>
<title>Boticas C Farma - Tu pedido</title>
</head>
<body>
	<%@include file="includes/menu.jsp"%>
	
	<section class="bg-secondary bg-opacity-10 py-5">
		<div class="container my-5">
	        <main class="my-5">
				<div class="bg-white p-2 underlined shadow rounded">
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
					<div class="p-4 row">
						<div class="col-md-4">
							<h4 class="d-flex justify-content-between align-items-center mb-3">
		                        <span>Pedido N°${pedido.pedidoId}</span>
		                    </h4>
						</div>
						<div class="col-md-4 text-center">
							<c:if test="${pedido.estado == 'PENDIENTE'}">
								<span class="badge bg-warning fs-5">
									 <i class="fas fa-paper-plane"></i> ${pedido.estado}</span>
							</c:if>
							<c:if test="${pedido.estado == 'ATENDIDO'}">
								<span class="badge bg-info fs-5">
									<i class="fas fa-clipboard-check"></i> ${pedido.estado}</span>
							</c:if>
							<c:if test="${pedido.estado == 'ENVIADO'}">
								<span class="badge bg-primary fs-5">
									<i class="fas fa-motorcycle"></i> ${pedido.estado}</span>
							</c:if>
							<c:if test="${pedido.estado == 'CERRADO'}">
								<span class="badge bg-success fs-5">
									<i class="fas fa-house-user"></i> ${pedido.estado}</span>
							</c:if>
							<c:if test="${pedido.estado == 'CANCELADO'}">
								<span class="badge bg-danger fs-5">
									<i class="fas fa-ban"></i> ${pedido.estado}</span>
							</c:if>
						</div>
						<div class="col-md-4 text-end">
							<c:if test="${pedido.estado == 'CERRADO' && calificacion != null}">
								<button type="button" class="btn btn-outline-warning" data-bs-toggle="modal"
									data-bs-target="#modalCalificacion">
										<i class="fas fa-save"></i> Calificar</button>
							</c:if>
							<c:if test="${calificacion == null}">
								<span><i class="fas fa-check-double"></i> Pedido calificado</span>
							</c:if>
						</div>
						<div class="row g-3">
							<div class="col-md-6">
								<div class="mb-3">
									<label class="form-label">Fecha de registro</label>
									<input type="text" class="form-control" readonly="readonly"
										value="${pedido.fechaRegistro.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}"/>
								</div>
							</div>
							<div class="col-md-6">
								<div class="mb-3">
									<label class="form-label">Hora de registro</label>
									<input type="text" class="form-control" readonly="readonly"
										value="${pedido.fechaRegistro.format(DateTimeFormatter.ofPattern('hh:mm a'))}"/>
								</div>
							</div>
						</div>
						<hr class="mb-3">
						
						<h3>Datos de entrega</h3>
						<c:if test="${pedido.tipoEntrega.tipoEntregaId!=3}">
							<div class="col-md-4">
								<div class="mb-3">
									<label class="form-label">Tipo</label>
									<input type="text" class="form-control" readonly="readonly"
									 	value="${pedido.tipoEntrega.nombre}">
								</div>
							</div>
							<c:if test="${pedido.tipoEntrega.tipoEntregaId==1}">
								<div class="col-md-4">
									<div class="mb-3">
										<label class="form-label">Fecha seleccionada</label>
										<input type="text" class="form-control" readonly="readonly"
											value="${pedido.fechaEntrega.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}">
									</div>
								</div>
								<div class="col-md-4">
									<div class="mb-3">
										<label class="form-label">Horario seleccionado</label>
										<input type="text" class="form-control" readonly="readonly" 
											value="${pedido.horarioEntrega}">
									</div>
								</div>
							</c:if>
							<c:if test="${pedido.tipoEntrega.tipoEntregaId==2}">
								<div class="col-md-4">
									<div class="mb-3">
										<label class="form-label">Fecha seleccionada</label>
										<input type="text" class="form-control" readonly="readonly" 
											value="${pedido.fechaEntrega.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}">
									</div>
								</div>
							</c:if>
							<div class="col-md-4">
								<div class="mb-3">
									<label class="form-label">Distrito</label>
									<input type="text" class="form-control" readonly="readonly" 
										value="${pedido.sede.distrito.nombre}">
								</div>
							</div>
							<div class="col">
								<div class="mb-3">
									<label class="form-label">Dirección</label>
									<input type="text" class="form-control" readonly="readonly" 
										value="${pedido.direccionEntrega}">
								</div>
							</div>
							<div class="col-md-12">
								<div class="mb-3">
									<label class="form-label">Referencia</label>
									<input type="text" class="form-control" readonly="readonly" 
										value="${pedido.referenciaEntrega}">
								</div>
							</div>
						</c:if>
						<c:if test="${pedido.tipoEntrega.tipoEntregaId==3}">
							<div class="row g-2 p-2">
								<div class="col-md-6">
									<div class="mb-3">
										<label class="form-label">Tipo</label>
										<input type="text" class="form-control" readonly="readonly" 
											value="${pedido.tipoEntrega.nombre}">
									</div>
								</div>
								<div class="col-md-6">
									<div class="mb-3">
										<label class="form-label">Botica seleccionada</label>
										<input type="text" class="form-control" readonly="readonly" 
											value="${pedido.sede.nombre}">
									</div>
								</div>
							</div>
						</c:if>
						<hr class="mb-3">
						
						<h3>Datos de pago</h3>
						<div class="row g-3">
							<div class="col-md-6">
								<div class="mb-3">
									<label class="form-label">Comprobante</label>
									<input type="text" class="form-control" readonly="readonly" 
										value="${pedido.tipoComprobante.nombre}">
								</div>
							</div>
							<div class="col-md-6">
								<div class="mb-3">
									<label class="form-label">Tipo</label>
									<input type="text" class="form-control" readonly="readonly" 
										value="${pedido.tipoPago.nombre}">
								</div>
							</div>
						</div>
						<div class="row g-2 p-2">
							<div class="col-md">
								<div class="mb-3">
									<label class="form-label">Monto total</label>
									<input type="text" class="form-control" readonly="readonly" 
										value="S/ ${pedido.montoTotal}">
								</div>
							</div>
							<c:if test="${pedido.tipoPago.tipoPagoId==2}">
								<div class="col-md">
									<div class="mb-3">
										<label class="form-label">Monto a pagar</label>
										<input type="text" class="form-control" readonly="readonly" 
											value="S/ ${pedido.montoPago}">
									</div>
								</div>
								<div class="col-md">
									<div class="mb-3">
										<label class="form-label">Vuelto</label>
										<input type="text" class="form-control" readonly="readonly" 
											value="S/ ${Math.round((pedido.montoPago-pedido.montoTotal)*100.0)/100.0}">
									</div>
								</div>
							</c:if>
						</div>
						<hr class="mb-3">
						
						<h3>Lista de productos</h3>
						<div class="table-responsive mt-3 mb-3">
							<table id="tblDetalle"
								class="table table-hover text-center align-middle">
								<thead>
									<tr>
										<th>#</th>
										<th>Producto</th>
										<th>Cantidad</th>
										<th>Precio unitario</th>
										<th>Monto</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="detalle" items="${pedido.itemsDetallePedido}">
										<tr>
											<th>${pedido.itemsDetallePedido.indexOf(detalle)+1}</th>
											<td><img alt="${detalle.producto.nombre}"
												src="${detalle.producto.imagen}" width="80">
												${detalle.producto.nombre}
											</td>
											<td>${detalle.cantidad}</td>
											<td>${detalle.precioUnitario}</td>
											<td>${Math.round((detalle.precioUnitario*detalle.cantidad)*100.0)/100.0}</td>
										</tr>
									</c:forEach>
									<tr>
										<th></th>
										<th></th>
										<td></td>
										<td class="fw-bold">Subtotal</td>
										<td class="fw-bold">S/ ${subtotal}</td>
									</tr>
									<tr>
										<th></th>
										<th></th>
										<td></td>
										<td class="fw-bold">Costo de envio</td>
										<td class="fw-bold">S/ ${Math.round((pedido.montoTotal - subtotal)*100.0)/100.0}</td>
									</tr>
									<tr>
										<th></th>
										<th></th>
										<td></td>
										<td class="fw-bold">TOTAL</td>
										<td class="fw-bold">S/ ${pedido.montoTotal}</td>
									</tr>
								</tbody>
							</table>
						</div>
						<div class="row">
							<div class="col-md-6">
								<c:if test="${pedido.estado == 'PENDIENTE'}">
									<button type="button" class="btn btn-outline-danger" data-bs-toggle="modal" 
										data-bs-target="#cancelarModal">
										<i class="fa-solid fa-ban"></i> Cancelar pedido</button>
								</c:if>
							</div>
							<div class="col-md-6 text-end">
								<c:if test="${pedido.estado == 'CERRADO'}">
									<a href="/cfarma/pedido/comprobante/${pedido.pedidoId}"
										class="btn btn-outline-primary">
										<i class="fa-solid fa-file-invoice"></i> Comprobante</a>
								</c:if>
							</div>
						</div>
						<div class="modal fade" id="cancelarModal" data-bs-backdrop="static" tabindex="-1" aria-hidden="true">
				            <div class="modal-dialog">
				                <div class="modal-content">
				                    <div class="modal-header">
				                        <h5 class="modal-title">Cancelar pedido</h5>
				                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
				                    </div>
				                    <div class="modal-body">
				                        ¿Estás seguro de que quieres cancelar este pedido? 
				                        Su pedido no será atendido y puede realizar otra compra.
				                    </div>
				                    <div class="modal-footer">
				                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
				                        <a href="/cfarma/pedido/cancelar/${pedido.pedidoId}" class="btn btn-primary">
				                        	<i class="fa-solid fa-check"></i> Aceptar</a>
				                    </div>
				                </div>
				            </div>
				        </div>
	                </div>
				</div>
	        </main>
	    </div>
	</section>
	
	<%@include file="includes/calificacion_form.jsp"%>
	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>