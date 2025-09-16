<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<nav id="navbar-example3"
	class="navbar bg-light flex-column align-items-stretch p-3">
	<a class="navbar-brand"><span class="fs-3">Síntomas</span></a>
	<hr>
	<nav class="nav nav-pills flex-column">
		<c:forEach var="sintoma" items="${sintomas}">
			<c:if test="${sintoma.sintomaId == sintomaId}">
				<a class="nav-link active item-efect"
					href="/cfarma/producto/medicamento/${sintoma.sintomaId}">${sintoma.nombre}</a>
			</c:if>
			<c:if test="${sintoma.sintomaId != sintomaId}">
				<a class="nav-link item-efect"
					href="/cfarma/producto/medicamento/${sintoma.sintomaId}">${sintoma.nombre}</a>
			</c:if>
		</c:forEach>
	</nav>
	<c:if test="${sintoma.sintomaId != sintomaId}">
		<hr>
		<a class="btn btn-outline-secondary" href="/cfarma/producto/medicamento">Mostrar
			todo</a>
	</c:if>
</nav>