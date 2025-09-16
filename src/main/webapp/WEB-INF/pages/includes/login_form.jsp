<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<form action="/cfarma/login" method="post" class="needs-validation"
	novalidate autocomplete="off">

	<input type="hidden" name="${_csrf.parameterName}"
		value="${_csrf.token}" />

	<div class="input-group input-group-lg mb-3">
		<input type="text" name="correo" class="form-control" placeholder="Correo" required="required" />
		<span class="input-group-text text-secondary"><i class="fa-solid fa-user"></i></span>
		<div class="valid-feedback">¡Correcto!</div>
		<div class="invalid-feedback">Por favor, ingrese su correo.</div>
	</div>
	
	<div class="input-group input-group-lg mb-3">
		<input type="password" name="contrasena" class="form-control" placeholder="Contraseña" required="required" />
		<span class="input-group-text text-secondary"><i class="fa-solid fa-lock"></i></span>
		<div class="valid-feedback">¡Correcto!</div>
		<div class="invalid-feedback">Por favor, ingrese su contraseña.</div>
	</div>

	<div class="checkbox mb-4 text-center">
		<label> <input type="checkbox" name="chkRemenber" /> Recuérdame
		</label>
	</div>

	<div class="d-grid gap-2 mb-4">
		<button type="submit" class="btn btn-primary btn-lg">
			<i class="fa-solid fa-right-to-bracket"></i> Iniciar sesión
		</button>
	</div>
	<div class="text-center my-3">
		¿No tienes una cuenta? <a href="/cfarma/cuenta/registrar"
			class="link-primary text-decoration-none">Regístrate</a>
	</div>
</form>