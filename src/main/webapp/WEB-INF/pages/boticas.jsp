<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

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
					<div class="p-4 col-12">
						<h4 class="d-flex justify-content-between align-items-center mb-3">
							<span>Boticas</span>
						</h4>
						<ul class="list-group list-group-flush">
							<c:forEach var="botica" items="${boticas}">
	                    		<li class="list-group-item list-group-item-action justify-content-between mt-2">
                                    <h5 class="my-2"><i class="fas fa-clinic-medical"></i> ${botica.nombre}</h5>
                                    <span class="fs-5 text-secondary">
                                    	${botica.direccion} - ${botica.referencia} - ${botica.distrito.nombre}</span>
	                            </li>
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