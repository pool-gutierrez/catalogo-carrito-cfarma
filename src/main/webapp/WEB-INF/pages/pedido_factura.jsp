<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.time.format.DateTimeFormatter"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Factura</title>
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" />
<link rel="stylesheet"
	href="<c:url value='/libs/font-awesome/css/all.min.css'/>" />
<style>
@media print {
	.no-print {
		display: none;
	}
}
</style>
</head>
<body>
	<div class="container mt-4">
		<div class="col-md-12">
			<div class="col-md-12 order-md-1">
				<div class="row">
					<div class="col-md-2">
						<img src="<c:url value='/img/logo-empresa.png'/>" alt="BOTICAS C FARMA"
							class="img-fluid" />
					</div>
					<div class="col-md-6 text-center">
						<h2 class="mb-3">BOTICAS C FARMA</h2>
						<h6>Domicilio Fiscal: AV. 2 MZA. D1 LOTE. 27 URB. SAN ANTONIO
							DE CARAPONGO LIMA - LIMA - LURIGANCHO</h6>
						<h6>Contactos: 981 514 158 / 991 590 551</h6>
						<h6>Peruanos como tú</h6>
					</div>
					<div class="col-md-4 text-center border">
						<div class="mb-3"></div>
						<h4 class="mb-2">RUC: 10410469664</h4>
						<h4 class="mb-2">FACTURA</h4>
						<h4 class="mb-2">Nro. ${pedido.serieComprobante} -
							${pedido.numeroComprobante}</h4>
					</div>
				</div>
				<hr>
				<div class="border">
					<div class="mb-3"></div>
					<div class="col-md-12">
						<div class="row">
							<div class="col-md-4 mb-2">
								<label><b>Razón social:</b></label>
							</div>
							<div class="col-md-8 mb-2">
								<label>${pedido.cliente.razonSocial}</label>
							</div>
						</div>
					</div>
					<div class="col-md-12">
						<div class="row">
							<div class="col-md-4 mb-2">
								<label><b>RUC:</b></label>
							</div>
							<div class="col-md-8 mb-2">
								<label>${pedido.cliente.ruc}</label>
							</div>
						</div>
					</div>
					<div class="col-md-12">
						<div class="row">
							<div class="col-md-4 mb-2">
								<label><b>Domicilio legal:</b></label>
							</div>
							<div class="col-md-8 mb-2">
								<label>${pedido.cliente.domicilioLegal}</label>
							</div>
						</div>
					</div>
				</div>
				<br>
				<div class="col-md-12">
					<div class="text-center">
						<div class="row">
							<div class="col-md-4 border">
								<div class="mb-2"></div>
								<label><b>Tipo Pago</b></label>
							</div>
							<div class="col-md-4 border">
								<div class="mb-2"></div>
								<label><b>Fecha emisión</b></label>
							</div>
							<div class="col-md-4 border">
								<div class="mb-2"></div>
								<label><b>Servicio</b></label>
							</div>
						</div>
					</div>
				</div>
				<div class="col-md-12">
					<div class="mb-2 text-center">
						<div class="row">
							<div class="col-md-4 mb-2 border">
								<div class="mb-2"></div>
								<label>${pedido.tipoPago.nombre}</label>
							</div>
							<div class="col-md-4 mb-2 border">
								<div class="mb-2"></div>
								<label>${pedido.fechaAtencion.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}</label>
							</div>
							<div class="col-md-4 mb-2 border">
								<div class="mb-2"></div>
								<label>${pedido.tipoEntrega.nombre}</label>
							</div>
						</div>
					</div>
				</div>
				<hr class="mb-4">
				<table class="table table-hover text-center">
					<thead>
						<tr>
							<th>#</th>
							<th>Producto</th>
							<th>Precio Unitario</th>
							<th>Cantidad</th>
							<th>Monto</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="list" items="${pedido.itemsDetallePedido}">
							<tr>
								<td>${itemsDetallePedido.indexOf(list)+1}</td>
								<td>${list.producto.nombre}</td>
								<td>${list.precioUnitario}</td>
								<td>${list.cantidad}</td>
								<td>${Math.round((list.precioUnitario*list.cantidad)*100.0)/100.0}</td>
							</tr>
						</c:forEach>
						<tr>
							<td></td>
							<td></td>
							<td></td>
							<td class="text-right"><b>Subtotal</b></td>
							<td>S/ ${Math.round((subtotal)*100.0)/100.0}</td>
						</tr>
						<tr>
							<td></td>
							<td></td>
							<td></td>
							<td class="text-right"><b>Op. Gravada</b></td>
							<td>S/ ${Math.round((subtotal-((subtotal*18)/100))*100.0)/100.0}</td>
						</tr>
						<tr>
							<td></td>
							<td></td>
							<td></td>
							<td class="text-right"><b>IGV</b></td>
							<td>S/ ${Math.round(((subtotal*18)/100)*100.0)/100.0}</td>
						</tr>
						<c:if test="${pedido.tipoEntrega.tipoEntregaId!=3}">
							<tr>
								<td></td>
								<td></td>
								<td></td>
								<td class="text-right"><b>Costo de envío</b></td>
								<td>S/ ${Math.round((pedido.montoTotal-subtotal)*100.0)/100.0}</td>
							</tr>
						</c:if>
						<tr>
							<td></td>
							<td></td>
							<td></td>
							<td class="text-right"><b>TOTAL</b></td>
							<td>S/ ${pedido.montoTotal}</td>
						</tr>
					</tbody>
				</table>

				<div class="row">
					<div class="col-md-6 mb-2">
						<a onclick="window.print();"
							class="btn btn-outline-primary btn-lg btn-block no-print"> <i
							class="fa fa-print"></i> Imprimir
						</a>
					</div>
					<div class="col-md-6 mb-2">
						<a href="/cfarma/pedido/"
							class="btn btn-outline-secondary btn-lg btn-block no-print">
							<i class="fa fa-arrow-circle-left"></i> Volver
						</a>
					</div>
				</div>
				<hr>
				<footer class="my-5 pt-5 text-muted text-center text-small">
					<p class="mb-1">&copy; Boticas C Farma</p>
				</footer>
			</div>
		</div>
	</div>

	<script type="text/javascript">
		window.onload = window.print();
		window.onload = window.close();
		function imprimir() {
			window.print();
		}
	</script>
</body>
</html>