<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
	<title>Inicie sesión</title>
	<%@include file="includes/head.jsp"%>
</head>
<body>
	<%@include file="includes/menu.jsp" %>

	<section class="py-5 bg-light">
		<div class="container h-100 py-5">
			<div class="row d-flex justify-content-center align-items-center h-100">
				<div class="col-12 col-md-8 col-lg-6 col-xl-5">
					<div class="card shadow-lg rounded-3 underlined">
						<div class="card-body p-5">
						
							<c:if test="${param.error != null}">
								<div class="alert alert-danger d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
									<div class="alert-dismissible fade show">
										<strong>¡Acceso denegado!</strong> Su cuenta o contraseña no es correcta.
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>

							<c:if test="${param.logout != null && param.redirect==null}">
								<div class="alert alert-success d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-circle-check"></i></span>
									<div class="alert-dismissible fade show">
										Sesión cerrada correctamente
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>

							<c:if test="${param.denied!= null}">
								<div class="alert alert-danger d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
									<div class="alert-dismissible fade show">
										<strong>¡Acceso denegado!</strong> No cuenta con
										permisos para acceder.
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>
							
							<c:if test="${param.redirect!= null}">
								<div class="alert alert-success d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
									<div class="alert-dismissible fade show">
										<strong>¡Credenciales actualizadas!</strong> Inicie sesión con sus nuevos datos para validar sus credenciales.
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>
						
							<div class="text-center">
								<h3 class="mb-4">Iniciar Sesión</h3>
							</div>
							
							<%@include file="includes/login_form.jsp"%>
						</div>
					</div>
				</div>
			</div>
		</div>
	</section>
	
	<%@include file="includes/carrito.jsp"%>
	<%@include file="includes/footer.jsp"%>
</body>
</html>