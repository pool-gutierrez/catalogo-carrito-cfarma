$('#container-loader').hide();
$('.product-1').show();
$('.product-2').hide();

var product_1 = $('.product-1');
var product_2 = $('.product-2');

function order_product() {
	product_1.show();
	product_2.hide();
	product_1.sort(function(a, b) {
		return a.textContent > b.textContent ? 1 : -1;
	}).appendTo('#product-section');
}

function animate_load_1() {
	$('#container-loader').stop(true);
	product_1.stop(true);
	product_2.stop(true);
	$('#container-loader').fadeIn().delay(1000).fadeOut();
	product_1.animate({
		opacity: 0
	}, 0).delay(2000).animate({
		opacity: 1
	}, 2000);
}

function animate_load_2() {
	$('#container-loader').stop(true);
	$('#container-loader').fadeIn().delay(1000).fadeOut();
	product_1.stop(true);
	product_2.stop(true);
	product_2.animate({
		opacity: 0
	}, 0).delay(2000).animate({
		opacity: 1
	}, 2000);
}

order_product();

$('#order-products').change(function() {

	if ($('option:nth-of-type(3)').is(':selected')) {
		animate_load_1();
		product_1.show();
		product_2.hide();
		product_1.sort(function(a, b) {
			return a.textContent < b.textContent ? 1 : -1;
		}).appendTo('#product-section');
	} else if ($('option:nth-of-type(4)').is(':selected')) {
		animate_load_2();
		product_1.hide();
		product_2.show();
		product_2.sort(function(a, b) {
			return parseFloat(a.textContent) > parseFloat(b.textContent) ? 1 : -1;
		}).appendTo('#product-section');
	} else if ($('option:nth-of-type(5)').is(':selected')) {
		animate_load_2();
		product_1.hide();
		product_2.show();
		product_2.sort(function(a, b) {
			return parseFloat(a.textContent) < parseFloat(b.textContent) ? 1 : -1;
		}).appendTo('#product-section');
	} else {
		animate_load_1();
		order_product();
	}
});

const inputBuscar = document.getElementById('buscador');
const productos = document.querySelectorAll('.producto');

function validar() {
	if ($('#buscador').val().length == 0) {
		$('#listaProductos').hide();
		return false;
	}
}

validar();

inputBuscar.addEventListener('keyup', (e) => {
	let texto = e.target.value;

	if (texto === '') {
		$('#listaProductos').hide();
	} else {
		let er = new RegExp(texto, "i");
		var size = productos.length;
		var count = 0;
		for (let i = 0; i < productos.length; i++) {
			let valor = productos[i];
			$('#listaProductos').show();

			if (er.test(valor.innerText)) {
				count = count + 1;
				valor.classList.remove("filter");
			} else {
				size = size - 1;
				valor.classList.add("filter");
			}
		}
		if (size === 0) {
			$('#empty').show();
			$('.contador').hide();
		} else {
			$('.contador').show();
			$('#empty').hide();
		}
		document.getElementById('count').innerText = count;
	}
})
