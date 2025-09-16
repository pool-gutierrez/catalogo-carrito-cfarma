<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<c:if test="${pedido.estado == 'CERRADO' && calificacion != null}">
	<div class="modal fade" id="modalCalificacion" tabindex="-1"
		aria-labelledby="modalCalificacion" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="exampleModalLabel">Calificar
						pedido</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<form:form name="" action="/cfarma/pedido/calificar" method="post"
					modelAttribute="calificacion">
					<div class="modal-body">

						<form:hidden path="pedido.pedidoId" value="${pedido.pedidoId}" />

						<div class="mb-3">
							<label class="for-label">Calificar productos
								(Donde 1 es muy malo y 5 muy bueno)</label><br/>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionProductos" value="1"
									label="1" cssClass="form-check-input" required="true"/>
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionProductos" value="2"
									label="2" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionProductos" value="3"
									label="3" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionProductos" value="4"
									label="4" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionProductos" value="5"
									label="5" cssClass="form-check-input" />
							</div>
						</div>
						<div class="mb-3">
							<label class="for-label">Calificar servicio
								(Donde 1 es muy malo y 5 muy bueno)</label><br/>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionServicio" value="1"
									label="1" cssClass="form-check-input" required="true"/>
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionServicio" value="2"
									label="2" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionServicio" value="3"
									label="3" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionServicio" value="4"
									label="4" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionServicio" value="5"
									label="5" cssClass="form-check-input" />
							</div>
						</div>
						<div class="mb-3">
							<label class="for-label">Calificar empleado
								(Donde 1 es muy malo y 5 muy bueno)</label><br/>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionEmpleado" value="1"
									label="1" cssClass="form-check-input" required="true"/>
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionEmpleado" value="2"
									label="2" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionEmpleado" value="3"
									label="3" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionEmpleado" value="4"
									label="4" cssClass="form-check-input" />
							</div>
							<div class="form-check form-check-inline">
								<form:radiobutton path="calificacionEmpleado" value="5"
									label="5" cssClass="form-check-input" />
							</div>
						</div>

						<div class="mb-3">
							<form:textarea type="text" path="comentario" 
								cssClass="form-control" placeholder="Comentario"
								minlength="3" maxlength="500" rows="2" />
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Cancelar</button>
						<button type="submit" class="btn btn-primary">
							<i class="fas fa-save"></i> Enviar calificación
						</button>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</c:if>