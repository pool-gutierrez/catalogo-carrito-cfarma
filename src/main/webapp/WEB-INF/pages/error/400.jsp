<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>

<!DOCTYPE html>
<html>
<head>
<title>Boticas C Farma Bad Request</title>
<%@include file="/WEB-INF/pages/includes/head.jsp"%>
</head>
<body>
	<%@include file="/WEB-INF/pages/includes/menu.jsp"%>

	<section class="py-5">
		<div class="container h-100 py-5">
			<div class="d-flex justify-content-center align-items-center h-100">
				<div class="col-12 col-md-8 col-lg-8 col-xl-8">
					<div class="card border-0">
						<div class="card-body">
							<div class="text-center">
								<div class="shake-slow shake-constant">
									<p class="text-custom-high">400</p>
								</div>
								<h3 class="my-2 mb-4"><i class="fas fa-frown"></i> A OCURRIDO UN ERROR INESPERADO</h3>
								<p class="mb-2 mb-4">Se ha encontrado datos inconsistentes, 
									es por ello que no se puede continuar.</p>
								<a class="btn btn-outline-secondary" href="/cfarma/">
									<i class="fas fa-home"></i> Volver
								</a>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</section>
	
	<%@include file="/WEB-INF/pages/includes/carrito.jsp"%>
	<%@include file="/WEB-INF/pages/includes/footer.jsp"%>
</body>
</html>