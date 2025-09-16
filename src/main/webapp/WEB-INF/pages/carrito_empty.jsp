<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Boticas C Farma</title>
<%@include file="includes/head.jsp"%>
</head>
<body>
	<%@include file="includes/menu.jsp"%>

	<section class="py-5">
		<div class="container h-100 py-5">
			<div class="d-flex justify-content-center align-items-center h-100">
				<div class="col-12 col-md-8 col-lg-6 col-xl-5">
					<div class="card border-0">
						<div class="card-body p-5">
							<div class="text-center">
								<div class="shake-slow shake-constant my-5">
									<h1>
										<i class="fas fa-cart-arrow-down fa-lg text-custom-high"></i>
									</h1>
								</div>
								<h3 class="my-2 mb-4">TU CARRITO ESTÁ VACÍO</h3>
								<h5 class="my-2 mb-4 text-secondary">Agrega productos a tu carrito para poder
									comprar lo que necesitas</h5>
								<a class="btn btn-outline-primary" href="/cfarma/">
									<i class="fas fa-cart-plus"></i> Ir a comprar
								</a>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</section>

	<%@include file="includes/footer.jsp"%>
</body>
</html>