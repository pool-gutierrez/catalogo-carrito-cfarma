$(document).ready(function() {
	$('#deliveryRegular').change(function() {
		var precioEnvio = $('#precioDRegular').val();
		var subtotal = $('#subtotal').val();
		document.getElementById('envio').innerText = precioEnvio;
		document.getElementById('total').innerText = parseFloat(subtotal) + parseFloat(precioEnvio);
		$('#montoTotal').val(parseFloat(subtotal) + parseFloat(precioEnvio));
		$('#formDeliveryRegular').show();
		$('#inputFechaEntrega').show();
		$('#inputHorarioEntrega').show();
		$('#formRecojoBotica').hide();
		$('#pagoEntrega').show();
		$('#pagoBotica').hide();
		$('#formEfectivo').hide();
		$('#chkPCE').prop('checked', true);
		$('#selectDistrito').prop('required', true);
		$('#inputDireccion').prop('required', true);
		$('#inputReferencia').prop('required', true);
		$('#inputFecha').prop('required', true);
		$('#horarioActual').prop('required', true);
		$('#selectBotica').prop('required', false);

	});
	
	$('#deliveryExpress').change(function() {
		var precioEnvio = $('#precioDExpress').val();
		var subtotal = $('#subtotal').val();
		document.getElementById('envio').innerText = precioEnvio;
		document.getElementById('total').innerText = parseFloat(subtotal) + parseFloat(precioEnvio);
		$('#montoTotal').val(parseFloat(subtotal) + parseFloat(precioEnvio));
		$('#formDeliveryRegular').show();
		$('#inputFechaEntrega').hide();
		$('#inputHorarioEntrega').hide();
		$('#formRecojoBotica').hide();
		$('#pagoEntrega').show();
		$('#pagoBotica').hide();
		$('#formEfectivo').hide();
		$('#chkPCE').prop('checked', true);
		$('#inputFecha').prop('required', false);
		$('#horarioActual').prop('required', false);
		$('#horarioPosterior').prop('required', false);
		$('#selectBotica').prop('required', false);
	});

	$('#recojoTienda').change(function() {
		var precioEnvio = $('#precioRBotica').val();
		var subtotal = $('#subtotal').val();
		document.getElementById('envio').innerText = precioEnvio;
		document.getElementById('total').innerText = parseFloat(subtotal) + parseFloat(precioEnvio);
		$('#montoTotal').val(parseFloat(subtotal) + parseFloat(precioEnvio));
		$('#formRecojoBotica').show();
		$('#formDeliveryRegular').hide();
		$('#pagoBotica').show();
		$('#pagoEntrega').hide();
		$('#formEfectivo').hide();
		$('#chkEB').prop('checked', true);
		$('#selectDistrito').prop('required', false);
		$('#inputDireccion').prop('required', false);
		$('#inputReferencia').prop('required', false);
		$('#inputFecha').prop('required', false);
		$('#horarioActual').prop('required', false);
		$('#horarioPosterior').prop('required', false);
		$('#selectBotica').prop('required', true);
	});
	
	$('#boleta').change(function() {
		var valor = $('#boleta:checked').val();
		$('#formFactura').hide();
		$('#inputRuc').prop('required', false);
		$('#inputRazon').prop('required', false);
		$('#inputDomicilio').prop('required', false);
	});
	
	$('#factura').change(function() {
		var valor = $('#factura:checked').val();
		$('#formFactura').show();
		$('#inputRuc').prop('required', true);
		$('#inputRazon').prop('required', true);
		$('#inputDomicilio').prop('required', true);
	});
	
	$('#chkPCE').change(function() {
		var valor = $('#chkPCE:checked').val();
		$('#formEfectivo').hide();
		$('#montoPago').prop('required', false);
	});
	
	$('#chkECE').change(function() {
		var valor = $('#chkECE:checked').val();
		$('#formEfectivo').show();
		$('#montoPago').prop('required', true);
	});
	
	$('#inputFecha').change(
		function() {
			var valor = $('#inputFecha').val();
			var fechaActual = new Date();
			Date.prototype.yyyymmdd = function() {
				var yyyy = this.getFullYear().toString();
				var mm = (this.getMonth() + 1).toString();
				var dd = this.getDate().toString();
				return yyyy + "-"
					+ (mm[1] ? mm : "0" + mm[0]) + "-"
					+ (dd[1] ? dd : "0" + dd[0]);
			};
			if (valor === fechaActual.yyyymmdd()) {
				$('#horarioActual').show();
				$('#horarioPosterior').hide();
				$('#horarioActual').prop('required', true);
				$('#horarioPosterior').prop('required', false);
			} else {
				$('#horarioPosterior').show();
				$('#horarioActual').hide();
				$('#horarioActual').prop('required', false);
				$('#horarioPosterior').prop('required', true);
			}
		});
});


function validarPago() {
    var monto = $('#montoPago').val();
	var total = $('#montoTotal').val();
	if (parseFloat(monto) < parseFloat(total)) {
		document.getElementById("montoPago").focus();
		toastr.error('Debe ingresar un monto superior al total.', 'Monto de pago incorrecto');
		return false;
	}
}

$(document).ready(() => {
	$('#registroPed').submit(function(evento) {
		var monto = $('#montoPago').val();
		var total = $('#montoTotal').val();
		if (parseFloat(monto) < parseFloat(total)) {
			toastr.error('Debe ingresar un monto superior al total.', 'Monto de pago incorrecto');
			return false;
		}
	})
});

var inicio = 1;
function aumentar() {
	var cantidad = document.getElementById('cantidad').value = ++inicio;
	document.getElementById('cant').innerText = parseFloat(cantidad);
}

function disminuir() {
	var cantidad = document.getElementById('cantidad').value;
	if (cantidad > 1) {
		cantidad = document.getElementById('cantidad').value = --inicio;
		document.getElementById('cant').innerText = parseFloat(cantidad);
	}
}

$(document).ready(function() {
	$('.up').click(function() {
		$('body, html').animate({
			scrollTop: '0px'
		}, 300);
	});
	$(window).scroll(function() {
		if ($(this).scrollTop() > 0) {
			$('.up').slideDown(300);
		} else {
			$('.up').slideUp(300);
		}
	});

});

$(document).ready(function() {
	$('body').bind('paste', function(event) {
		event.preventDefault();
	});
});