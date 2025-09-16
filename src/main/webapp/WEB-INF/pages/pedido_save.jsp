<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<title>Boticas C Farma</title>
<%@include file="includes/head.jsp"%>
</head>
<body>
	<%@include file="includes/menu.jsp"%>

	<section class="py-5 bg-light bg-opacity-10 py-5">
		<div class="container px-4 px-lg-5 my-5">
			<div class="row gx-4 gx-lg-5">
				<div class="col-md-12 col-lg-8">
					<c:if test="${mensaje != null}">
						<div class="alert alert-danger d-flex align-items-center mb-4"
							role="alert">
							<span class="bi flex-shrink-0 me-3"><i
								class="fa-solid fa-triangle-exclamation"></i></span>
							<div class="alert-dismissible fade show">
								${mensaje}
								<button type="button" class="btn-close" data-bs-dismiss="alert"
									aria-label="Close"></button>
							</div>
						</div>
					</c:if>
					<form:form name="" method="post" modelAttribute="pedido"
						id="registroPed" autocomplete="off">
						<div class="card p-4 col-12 shadow my-2 underlined">
							<h3 class="mb-3">Tus datos</h3>
							<div class="row g-3">
								<form:hidden path="cliente.clienteId"
									value="${cliente.clienteId}" />
								<div class="col-md-6">
									<label class="form-label">Nombres</label> <input type="text"
										value="${cliente.nombres}" class="form-control"
										readonly="readonly" />
								</div>
								<div class="col-md-6">
									<label class="form-label">Apellidos</label> <input type="text"
										value="${cliente.apellidos}" class="form-control"
										readonly="readonly" />
								</div>
								<div class="col-md-6">
									<label class="form-label">Dni</label> <input type="text"
										value="${cliente.dni}" class="form-control"
										readonly="readonly" />
								</div>
								<div class="col-md-6">
									<label class="form-label">Celular</label> <input type="text"
										value="${cliente.celular}" class="form-control"
										readonly="readonly" />
								</div>
								<div class="col-md-12">
									<label class="form-label">Correo</label> <input type="text"
										value="${cliente.correo}" class="form-control"
										readonly="readonly" />
								</div>
							</div>
							<hr class="mb-4">

							<h3 class="mb-3">¿Cómo quieres recibir tu pedido?</h3>
							<div class="row g-3">
								<div class="col-md-4 ">
									<div class="form-check">
										<form:radiobutton path="tipoEntrega.tipoEntregaId"
											cssClass="form-check-input" id="deliveryRegular"
											checked="true" value="${tipoEntrega.get(0).tipoEntregaId}" />
										<label class="form-check-label text-primary"
											for="deliveryRegular"> ${tipoEntrega.get(0).nombre}</label>
										<ul class="list-group list-group-flush">
											<li class="list-group-item">${tipoEntrega.get(0).descripcion}</li>
											<li class="list-group-item text-primary">S/
												${tipoEntrega.get(0).precio}</li>
										</ul>
										<input type="hidden" value="${tipoEntrega.get(0).precio}"
											id="precioDRegular" />
									</div>
								</div>

								<div class="col-md-4 ">
									<div class="form-check">
										<form:radiobutton path="tipoEntrega.tipoEntregaId"
											cssClass="form-check-input" id="deliveryExpress"
											value="${tipoEntrega.get(1).tipoEntregaId}" />
										<label class="form-check-label text-primary"
											for="deliveryExpress"> ${tipoEntrega.get(1).nombre}</label>
										<ul class="list-group list-group-flush">
											<li class="list-group-item">${tipoEntrega.get(1).descripcion}</li>
											<li class="list-group-item text-primary">S/
												${tipoEntrega.get(1).precio}</li>
										</ul>
										<input type="hidden" value="${tipoEntrega.get(1).precio}"
											id="precioDExpress" />
									</div>
								</div>

								<div class="col-md-4 ">
									<div class="form-check">
										<form:radiobutton path="tipoEntrega.tipoEntregaId"
											cssClass="form-check-input" id="recojoTienda"
											value="${tipoEntrega.get(2).tipoEntregaId}" />
										<label class="form-check-label text-primary"
											for="recojoTienda"> ${tipoEntrega.get(2).nombre}</label>
										<ul class="list-group list-group-flush">
											<li class="list-group-item">${tipoEntrega.get(2).descripcion}</li>
											<li class="list-group-item text-primary">S/
												${tipoEntrega.get(2).precio}</li>
										</ul>
										<input type="hidden" value="${tipoEntrega.get(2).precio}"
											id="precioRBotica" />
									</div>
								</div>
							</div>
							<hr class="mb-4">

							<h3 class="mb-3">Datos de tu entrega</h3>
							<span class="mb-3 text-secondary">Por ahora solo contamos con cobertura en algunos distritos de Lima.</span>
							<%@include file="includes/opcion_entrega.jsp"%>
							<hr class="mb-4">

							<h3 class="mb-3">¿Qué comprobante quieres?</h3>
							<div class="row g-3">
								<div class="col">
									<div class="form-check">
										<form:radiobutton path="tipoComprobante.tipoComprobanteId"
											cssClass="form-check-input" id="boleta" checked="true"
											value="${comprobante.get(0).tipoComprobanteId}" />
										<label class="form-check-label text-primary" for="boleta">
											${comprobante.get(0).nombre}</label>
									</div>
								</div>
								<div class="col">
									<div class="form-check">
										<form:radiobutton path="tipoComprobante.tipoComprobanteId"
											cssClass="form-check-input" id="factura"
											value="${comprobante.get(1).tipoComprobanteId}" />
										<label class="form-check-label text-primary" for="factura">
											${comprobante.get(1).nombre}</label>
									</div>
								</div>
								<div class="row g-2 col-12" id="formFactura"
									style="display: none;">
									<div class="col-md-6">
										<label class="form-label">RUC (11 dígitos)</label> <input
											type="text" class="form-control" id="inputRuc" minlength="11"
											maxlength="11" placeholder="Ingrese su RUC" name="ruc">
									</div>
									<div class="col-md-6">
										<label class="form-label">Razón social</label> <input
											type="text" class="form-control" id="inputRazon"
											minlength="3" maxlength="50"
											placeholder="Ingrese su razón social" name="razonSocial" />
									</div>
									<div class="col-md-12">
										<label class="form-label">Domicilio legal</label> <input
											type="text" class="form-control" id="inputDomicilio"
											minlength="3" maxlength="100"
											placeholder="Ingrese su domicilio legal"
											name="domicilioLegal" />
									</div>
								</div>
							</div>
							<hr class="mb-4">

							<h3 class="mb-3">¿Cómo quieres pagar?</h3>
							<div class="row g-3" id="pagoEntrega">
								<div class="col">
									<div class="form-check">
										<form:radiobutton path="tipoPago.tipoPagoId"
											cssClass="form-check-input" id="chkPCE" checked="true"
											value="${tipoPagos.get(2).tipoPagoId}" />
										<label class="form-check-label text-primary" for="chkPCE">
											${tipoPagos.get(2).nombre}</label>
									</div>
								</div>
								<div class="col">
									<div class="form-check">
										<form:radiobutton path="tipoPago.tipoPagoId"
											cssClass="form-check-input" id="chkECE"
											value="${tipoPagos.get(1).tipoPagoId}" />
										<label class="form-check-label text-primary" for="chkECE">
											${tipoPagos.get(1).nombre}</label>
									</div>
								</div>
							</div>
							<div class="row g-3" id="pagoBotica" style="display: none;">
								<div class="col">
									<div class="form-check">
										<form:radiobutton path="tipoPago.tipoPagoId"
											cssClass="form-check-input" id="chkEB"
											value="${tipoPagos.get(0).tipoPagoId}" />
										<label class="form-check-label text-primary" for="chkEB">
											${tipoPagos.get(0).nombre}</label>
									</div>
								</div>
							</div>
							<div class="row g-2" id="formEfectivo" style="display: none;">
								<div class="col-12 mt-3">
									<label class="form-label">Monto a pagar</label>
									<form:input type="text" path="montoPago"
										cssClass="form-control" id="montoPago"
										onkeypress="return validarNumeros(event)" onblur="validarPago()" 
										placeholder="Ingrese la cantidad de dinero con la que desea pagar" />
								</div>
							</div>

							<form:hidden path="montoTotal" id="montoTotal"
								value="${subtotal+tipoEntrega.get(0).precio}" />

							<div class="row mt-4">
								<div class="col align-self-start d-grid gap-2">
									<button type="button" class="btn btn-primary btn-lg pulse" 
										data-bs-toggle="modal" data-bs-target="#aceptarPedido">
										<i class="fa-solid fa-check"></i> Comprar
									</button>
								</div>
							</div>
					        <div class="modal fade" id="aceptarPedido" data-bs-backdrop="static" tabindex="-1" aria-hidden="true">
					            <div class="modal-dialog">
					                <div class="modal-content">
					                    <div class="modal-header">
					                        <h5 class="modal-title">Finalizar pedido</h5>
					                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
					                    </div>
					                    <div class="modal-body">
					                        Confirmación de pedido
					                    </div>
					                    <div class="modal-footer">
					                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
					                        <button type="submit" class="btn btn-primary">
					                        	<i class="fa-solid fa-check"></i> Aceptar</button>
					                    </div>
					                </div>
					            </div>
					        </div>
						</div>
					</form:form>
				</div>

				<div class="col-md-12 col-lg-4">
					<div class="card p-4 col-12 shadow my-2 underlined">
						<h3 class="d-flex justify-content-between align-items-center mb-3">
							<span>Resumen de pedido</span>
						</h3>
						<ul class="list-group list-group-flush mb-3 fs-5">
							<c:forEach var="cart" items="${carrito}">
								<li
									class="list-group-item list-group-item-action d-flex justify-content-between lh-sm">
									<div class="col-8">
										<h6 class="my-0">${cart.producto.nombre}</h6>
										<small class="text-muted">Cantidad: ${cart.cantidad}</small>
									</div> <span class="text-muted">S/
										${Math.round((cart.producto.precioVenta*cart.cantidad)*100.0)/100.0}</span>
								</li>
							</c:forEach>
							<li class="list-group-item d-flex justify-content-between">
								<span>Subtotal <input type="hidden" id="subtotal"
									value="${subtotal}" /></span> <strong>S/ ${subtotal}</strong>
							</li>
							<li class="list-group-item d-flex justify-content-between">
								<span>Envío</span> <strong>S/ <span id="envio">${tipoEntrega.get(0).precio}</span></strong>
							</li>
							<li
								class="list-group-item d-flex justify-content-between bg-success bg-opacity-25">
								<span class="fw-bold">Total</span> <strong>S/ <span
									id="total">${subtotal+tipoEntrega.get(0).precio}</span></strong>
							</li>
						</ul>

					</div>
				</div>
			</div>
		</div>
	</section>

	<%@include file="includes/footer.jsp"%>
</body>
</html>