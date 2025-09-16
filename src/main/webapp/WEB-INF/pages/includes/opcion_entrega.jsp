<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div class="row g-3" id="formDeliveryRegular">
	<div class="col-md-12">
		<label class="form-label">Distrito</label>		
		<select name="distrito" class="form-select" id="selectDistrito" required="required">
			<option value="" hidden="true">Seleccione un distrito</option>
			<c:forEach var="distrito" items="${distritos}">
				<option value="${distrito.nombre}" label="${distrito.nombre}" />
			</c:forEach>
		</select>
	</div>
	
	<div class="col-md-12">
		<label class="form-label">Dirección</label>
		<form:input type="text" path="direccionEntrega" cssClass="form-control" id="inputDireccion" minlength="10" maxlength="300"
			placeholder="Ingrese su dirección" required="required" onkeypress="return validarDireccion(event)"/>
	</div>
	
	<div class="col-12">
		<label class="form-label">Referencia</label>
		<form:input type="text" path="referenciaEntrega" cssClass="form-control" id="inputReferencia" minlength="10" maxlength="300"
			placeholder="Ingrese una referencia a su dirección" required="required" 
			onkeypress="return validarDireccion(event)"/>
	</div>
	
	<div class="col-6" id="inputFechaEntrega">
		<label for="inputFecha" class="form-label">Fecha de entrega</label>
		<form:input type="date" path="fechaEntrega" cssClass="form-control" id="inputFecha" 
			value="${fechaActual}" min="${fechaActual}" max="${fechaMaxima}"
			placeholder="Seleccione una fecha" required="required"/>
	</div>
	
	<div class="col-6" id="inputHorarioEntrega">
		<label class="form-label">Horario de entrega</label>
		<form:select path="horarioEntrega" cssClass="form-control" id="horarioActual" required="required">
			<c:if test="${empty horarioActual}">
				<form:option value="" hidden="true">Por hoy ya no hay delivery</form:option>
			</c:if>
			<c:if test="${!empty horarioActual}">
				<form:option value="" hidden="true">Seleccione un horario</form:option>
				<c:forEach var="horario" items="${horarioActual}">
					<form:option value="${horario.descripcion}" label="${horario.descripcion}" />
				</c:forEach>
			</c:if>
		</form:select>
		
		<form:select path="horarioEntrega" cssClass="form-select" id="horarioPosterior"
			style="display: none">
			<form:option value="" hidden="true">Seleccione un horario</form:option>
			<c:forEach var="horario" items="${horarioPosterior}">
				<form:option value="${horario.descripcion}" label="${horario.descripcion}" />
			</c:forEach>
		</form:select>
	</div>
</div>

<div class="row g-3" id="formRecojoBotica" style="display: none">
	<div class="col-md-12">
		<label for="inputEmail4" class="form-label">Botica</label>	
		<form:select path="sede.sedeId" cssClass="form-select" id="selectBotica">
			<form:option value="" hidden="true">Seleccione una botica</form:option>
			<c:forEach var="sede" items="${sedes}">
				<form:option value="${sede.sedeId}" label="${sede.nombre} - ${sede.distrito.nombre} - ${sede.direccion}" />
			</c:forEach>
		</form:select>
	</div>
</div>