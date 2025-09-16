<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>

<header class="<c:if test="${noSticky==null}">sticky-top</c:if>">
	<nav class="color-back text-white p-2">
	    <div class="container px-4">
	        <div class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
	            <ul class="nav col-12 col-lg-auto me-lg-auto mb-2 justify-content-center mb-md-0">
		            <li><a href="/cfarma/nosotros" class="nav-link px-2 color-text">Nosotros</a></li>
		            <li><a href="/cfarma/boticas" class="nav-link px-2 color-text">Boticas</a></li>
	            </ul>
                <sec:authorize access="isAnonymous()">
					<a class="text-decoration-none color-text px-2" href="/cfarma/login"><i class="fa fa-user"></i> Iniciar sesión</a>
					<a class="text-decoration-none text-light px-2">|</a>
					<a class="text-decoration-none color-text px-2" href="/cfarma/cuenta/registrar"><i class="fa fa-user-plus"></i> Registrarse</a>
				</sec:authorize>
	            <sec:authorize access="isAuthenticated()">
					<sec:authentication var="correo" property="principal.username" />
					<a class="text-decoration-none text-light px-2" href="#">${correo}</a>
					<div class="flex-shrink-0 dropdown-center">
			            <a href="#" class="d-block color-text text-decoration-none dropdown-toggle" id="dropdownCenterBtn" data-bs-toggle="dropdown" aria-expanded="false">
			                <i class="fas fa-user-circle rounded-circle fs-3"></i>
			            </a>
			            <ul class="dropdown-menu shadow">
			                <li><a class="dropdown-item" href="/cfarma/cuenta"><i class="fas fa-address-book me-2"></i>Mi cuenta</a></li>
			                <li><a class="dropdown-item" href="/cfarma/pedido"><i class="fas fa-boxes me-2"></i>Mis pedidos</a></li>
			                <li><hr class="dropdown-divider"></li>
			                <li><a class="dropdown-item" href="/cfarma/logout"><i class="fas fa-sign-out-alt me-2"></i>Cerrar sesión</a></li>
			            </ul>
			        </div>
				</sec:authorize>
	        </div>
	    </div>
	</nav>
	
	<nav class="navbar navbar-expand-lg navbar-dark text-white color-back p-4 shadow">
	    <div class="container px-4 justify-content-center">
	        <a class="navbar-brand" href="/cfarma/">
	            <img src="<c:url value='/img/logo-empresa-cut.png'/>" alt="logo" width="210" height="50" class="d-inline-block align-text-top">
	        </a>
	        <button class="navbar-toggler" type="button" data-bs-toggle="offcanvas" data-bs-target="#offcanvasNavbar2" aria-controls="offcanvasNavbar2">
	            <span class="navbar-toggler-icon"></span>
	        </button>
	        <div class="offcanvas offcanvas-start text-light bg-dark" tabindex="-1" id="offcanvasNavbar2">
	            <div class="offcanvas-header">
	                <h5 class="offcanvas-title" id="offcanvasNavbar2Label">Menú</h5>
	                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="offcanvas" aria-label="Close"></button>
	            </div>
	            <div class="offcanvas-body">
	                <ul class="navbar-nav justify-content-end flex-grow-1 pe-3">
	                    <li class="nav-item dropdown mx-2">
	                    	<a class="nav-link color-text dropdown-toggle" id="navbarDropdown" href="#"
							role="button" data-bs-toggle="dropdown" aria-expanded="false">Categorías</a>
							<ul class="dropdown-menu">
								<c:forEach var="categoria" items="${categorias}">
									<li><a class="dropdown-item"
										href="/cfarma/producto/categoria/${categoria.categoriaId}">
											${categoria.nombre}</a>
									</li>
								</c:forEach>
							</ul>
						</li>
	                    <li class="nav-item mx-2"><a class="nav-link color-text" href="/cfarma/producto/medicamento">Medicamentos</a></li>
	                </ul>
	                
					<div class="dropdown-center input-search">
						<input type="text" id="buscador" name="buscador"
							class="form-control dropdown-toggle input-img" role="button"
							id="dropdownMenuButton1" data-bs-toggle="dropdown"
							aria-expanded="false" placeholder="Buscar productos..." />
						<div class="input-icon">
			                <i class="fas fa-search"></i>
			            </div>
						<ul class="dropdown-menu" id="listaProductos">
							<li class="dropdown-item contador text-center">Productos encontrados 
								<span id="count"></span>
							</li>
							<li class="dropdown-divider contador"></li>
							<c:forEach var="prod" items="${productos}">
								<li class="producto">
									<a class="dropdown-item " href="/cfarma/producto/${prod.productoId}">
										<div class="row">
				                            <div class="col align-self-center">
				                                <img class="rounded float-start" alt="${prod.nombre}" src="${prod.imagen}" height="50" />
				                            </div>
				                            <div class="col align-self-center">
				                               <span class="text-start">${prod.nombre}</span>
				                            </div>
				                        </div>
									</a>
								</li>
							</c:forEach>
							<li class="dropdown-item" id="empty" style="display: none;">Productos no
								encontrados</li>
						</ul>
					</div>
	            </div>
	        </div>
	        <c:if test="${cartHidden == null}">
	        	<a class="position-relative ms-3 me-2 color-cart" href="#!" data-bs-toggle="offcanvas" 
		        	data-bs-target="#offcanvasRight" aria-controls="offcanvasRight">
		        	<i class="fs-2 fa fa-shopping-cart" aria-hidden="true"></i>
		        	<c:if test="${contadorCarrito == null}">
						<span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
							0<span class="visually-hidden"></span>
						</span>
					</c:if>
					<c:if test="${contadorCarrito != null}">
						<span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
							${contadorCarrito}<span class="visually-hidden"></span>
						</span>
					</c:if>
		       	</a>
	        </c:if>
	       	<c:if test="${cartHidden != null}">
	       		<a class="position-relative ms-3 me-2 color-cart" href="#!">
		        	<i class="fs-2 fa fa-shopping-cart" aria-hidden="true"></i>
		        	<c:if test="${contadorCarrito == null}">
						<span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
							0<span class="visually-hidden"></span>
						</span>
					</c:if>
					<c:if test="${contadorCarrito != null}">
						<span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
							${contadorCarrito}<span class="visually-hidden"></span>
						</span>
					</c:if>
		       	</a>
	       	</c:if>
	    </div>
	</nav>
</header>