<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<title>Mi cuenta - Boticas C Farma</title>
	<%@include file="includes/head.jsp"%>
</head>
<body>
	<%@include file="includes/menu.jsp" %>
	
	<section class="d-flex justify-content-center align-items-center bg-secondary bg-opacity-10 py-5">
	    <div class="card shadow-sm col-xs-12 col-sm-10 col-md-8 col-lg-6 p-5 underlined"> 
	        <div class="mb-4 justify-content-start align-items-center">				
				<c:if test="${mensaje != null}">
					<div class="alert alert-danger d-flex align-items-center mb-4"
						role="alert">
						<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
						<div class="alert-dismissible fade show">
							${mensaje}
							<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
						</div>
					</div>
				</c:if>
				
	            <h3>Crear mi cuenta</h3>
	            <span>Completas tus datos para que tengas control total sobre sus pedidos.</span>
	        </div>
	        <div class="mb-1">
	            <form:form name="" method="post" modelAttribute="cliente" id="registroCli" 
	            	autocomplete="off">
					<div class="row">
			            <div class="col-md-12 col-lg-6">
			                <div class="input-group input-group-lg mb-3">
								<form:input type="text" path="nombres" cssClass="form-control" placeholder="Nombres"
									required="true" minlength="3" maxlength="50" onkeypress="return validarLetras(event)"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-user"></i></span>
								<form:errors path="nombres" cssClass="col-md-12 text-danger"/>
							</div>
			            </div>
			            <div class="col-md-12 col-lg-6">
			            	<div class="input-group input-group-lg mb-3">
								<form:input type="text" path="apellidos" cssClass="form-control" placeholder="Apellidos"
									required="true" minlength="3" maxlength="50" onkeypress="return validarLetras(event)"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-user"></i></span>
								<form:errors path="apellidos" cssClass="col-md-12 text-danger"/>
							</div>
			            </div>
			            <div class="col-md-12 col-lg-6">
			                <div class="input-group input-group-lg mb-3">
								<form:input type="text" path="dni" cssClass="form-control" placeholder="DNI"
									required="true" minlength="8" maxlength="8" onkeypress="return validarNumeros(event)" 
									onblur="validarDni()" id="dni"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-address-card"></i></span>
								<form:errors path="dni" cssClass="col-md-12 text-danger"/>
							</div>
			            </div>
			            <div class="col-md-12 col-lg-6">
			            	<div class="input-group input-group-lg mb-3">
								<form:input type="text" path="celular" cssClass="form-control" placeholder="Celular"
									required="true" minlength="9" maxlength="9" onkeypress="return validarNumeros(event)" 
									onblur="validarCelular()" id="celular"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-mobile-screen-button"></i></span>
								<form:errors path="celular" cssClass="col-md-12 text-danger"/>
							</div>
			            </div>
			            <div class="col-md-12 col-lg-6">
			                <div class="input-group input-group-lg mb-3">
								<form:input type="text" path="telefono" cssClass="form-control" placeholder="Teléfono (Opcional)"
									minlength="6" maxlength="9" onkeypress="return validarNumeros(event)"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-phone"></i></span>
								<form:errors path="telefono" cssClass="col-md-12 text-danger"/>
							</div>
			            </div>
			            <div class="col-md-12 col-lg-6">
			                <div class="input-group input-group-lg mb-3">
								<form:input type="text" path="correo" cssClass="form-control" placeholder="Correo"
									required="true" minlength="10" maxlength="100" onkeypress="return validarCorreo(event)"
									onblur="validarCorreoNumero()" id="correo"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-envelope"></i></span>
								<form:errors path="correo" cssClass="col-md-12 text-danger"/>
							</div>
			            </div>
			            <div class="col-md-12 col-lg-6">
			                <div class="input-group input-group-lg mb-3">
								<form:input type="password" path="contrasena" cssClass="form-control" placeholder="Contraseña"
									required="true" minlength="8" maxlength="100" id="pass"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-lock"></i></span>
								<form:errors path="contrasena" cssClass="col-md-12 text-danger"/>
							</div>
			            </div>
			            <div class="col-md-12 col-lg-6">
			                <div class="input-group input-group-lg mb-3">
			                    <input type="password" name="confirmPass" class="form-control" placeholder="Confirmar contraseña"
			                    	 required="required" min="8" max="100" id="confirmPass"/>
								<span class="input-group-text text-secondary"><i class="fa-solid fa-lock"></i></span>
			                </div>
			            </div>
			        </div>
		
					<div class="text-center justity-content-center">
						<div class="col align-self-start d-grid gap-2 mt-2">
							<button type="submit" class="btn btn-primary btn-lg">
								<i class="fa-solid fa-check"></i>  Registrarme
							</button>
						</div>
					</div>
					<div class="text-center my-3">
						¿Ya tienes una cuenta? <a href="/cfarma/login"
							class="link-primary text-decoration-none">Inicia sesión</a>
					</div>
				</form:form>
	        </div>
	    </div>
	</section>
	
	<%@include file="includes/carrito.jsp" %>
	<%@include file="includes/footer.jsp" %>
</body>
</html>