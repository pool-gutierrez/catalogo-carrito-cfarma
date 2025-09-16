<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<a href="#" class="scroll-top up shadow"> <i
	class="fa-solid fa-caret-up"></i>
</a>

<section class="color-back text-white">
	<div class="container">
		<footer class="py-5">
			<div class="row">
				<div class="col-sm-6 col-md-6 col-lg-5 mb-3">
					<img src="<c:url value="/img/logo-empresa-cut.png"></c:url>" alt=""
						height="70" class="d-block w-80"/>
				</div>
				<div class="col-sm-6 col-md-6 col-lg-2 mb-3">
					<h5>Información</h5>
					<ul class="nav flex-column">
						<li class="nav-item mb-2"><a href="/cfarma/"
							class="nav-link p-0 link-color">Inicio</a></li>
						<li class="nav-item mb-2"><a href="/cfarma/nosotros"
							class="nav-link p-0 link-color">Nosotros</a></li>
						<li class="nav-item mb-2"><a href="/cfarma/boticas"
							class="nav-link p-0 link-color">Boticas</a></li>
						<li class="nav-item mb-2"><a href="/cfarma/delivery"
							class="nav-link p-0 link-color">Delivery</a></li>
					</ul>
				</div>
				<div class="col-sm-6 col-md-6 col-lg-3 mb-3">
					<h5>Contáctenos</h5>
					<ul class="nav flex-column">
						<li class="nav-item mb-2"><a href="tel:+51960379559"
							class="nav-link p-0 link-color"> <i class="fas fa-phone-alt"></i>
								960 379 559
						</a></li>
						<li class="nav-item mb-2"><a href="mailto:informes.cfarma@gmail.com"
							class="nav-link p-0 link-color"> <i class="fas fa-envelope"></i>
								informes.cfarma@gmail.com
						</a></li>
						<li class="nav-item mb-2"><a href="https://www.facebook.com/CFARMALIMA"
							class="nav-link p-0 link-color"> <i
								class="fab fa-facebook-square"></i> /CFARMALIMA
						</a></li>
					</ul>
				</div>
				<div class="col-sm-6 col-md-6 col-lg-2 mb-3">
					<h5>Productos</h5>
					<ul class="nav flex-column">
						<c:forEach end="4" var="cat" items="${categorias}">
							<li class="nav-item mb-2"><a href="/cfarma/producto/categoria/${cat.categoriaId}"
								class="nav-link p-0 link-color">${cat.nombre}</a></li>
						</c:forEach>
					</ul>
				</div>
			</div>

			<div class="d-flex flex-column flex-sm-row justify-content-between py-4 my-4 border-top">
				<p>&copy; 2022 Boticas C Farma, Todos los derechos reservados.</p>
				<ul class="list-unstyled d-flex text-light">
					<li class="ms-3">Síguenos</li>
					<li class="ms-3"><a class="link-color"
						href="https://www.facebook.com/CFARMALIMA"> <span><i
								class="fs-4 fa-brands fa-facebook-square"></i></span></a></li>
				</ul>
			</div>
		</footer>
	</div>
</section>

<script src="<c:url value='/libs/jquery/jquery-3.6.0.min.js'/>"></script>
<script src="<c:url value='/libs/bootstrap/js/bootstrap.bundle.min.js'/>"></script>
<script src="<c:url value='/libs/toastr/js/toastr.min.js'/>"></script>
<script src="<c:url value='/js/scripts-filter.js'/>"></script>
<script src="<c:url value='/js/scripts-toastr.js'/>"></script>
<script src="<c:url value='/js/scripts-val.js'/>"></script>
<script src="<c:url value='/js/scripts.js'/>"></script>