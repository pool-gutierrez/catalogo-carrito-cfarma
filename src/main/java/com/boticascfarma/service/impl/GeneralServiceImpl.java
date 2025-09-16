package com.boticascfarma.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Distrito;
import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.HorarioEntrega;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.service.CarritoDetalleService;
import com.boticascfarma.service.CarritoService;
import com.boticascfarma.service.ClienteService;
import com.boticascfarma.service.DistritoService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.SedeService;
import com.boticascfarma.service.TipoEntregaService;
import com.boticascfarma.util.PedidoEstado;

@Service
public class GeneralServiceImpl implements GeneralService {

	@Autowired
	private TipoEntregaService tipoEntregaService;
	@Autowired
	private SedeService sedeService;
	@Autowired
	private DistritoService distritoService;
	@Autowired
	private ClienteService clienteService;
	@Autowired
	private CarritoService carritoService;
	@Autowired
	private CarritoDetalleService carritoDetalleService;

	@Override
	public LocalDate retornarFechaActual() {
		return LocalDate.now();
	}

	@Override
	public LocalDateTime retornarFechaHoraActual() {
		return LocalDateTime.now();
	}

	@Override
	public LocalDate retornarFechaMaxima() {
		LocalDate fechaActual = LocalDate.now();
		return fechaActual.plusDays(7);
	}

	@Override
	public List<HorarioEntrega> horarioActual() {
		List<HorarioEntrega> horario = new ArrayList<>();
		LocalTime horaActual = LocalTime.now();
		for (HorarioEntrega horarioEntrega : (List<HorarioEntrega>) tipoEntregaService.findAll().get(0)
				.getItemsHorarioEntrega()) {
			if (horarioEntrega.getHoraInicial().isAfter(horaActual)) {
				horario.add(horarioEntrega);
			}
		}
		return horario;
	}

	@Override
	public List<HorarioEntrega> horarioPosterior() {
		List<HorarioEntrega> horario = (List<HorarioEntrega>) tipoEntregaService.findAll().get(0)
				.getItemsHorarioEntrega();
		return horario;
	}

	@Override
	public List<Distrito> retornarDistritos() {
		HashSet<Distrito> distritos = new HashSet<>();
		for (Sede sede : sedeService.findByRecepcionPedido(true)) {
			distritos.add(sede.getDistrito());
		}
		return new ArrayList<>(distritos);
	}

	@Override
	public void setPedidoDeliveryRegular(Pedido pedido, String nombreDistrito) {
		pedido.setEmpleado(new Empleado(1));
		pedido.setSede(obtenerSede(nombreDistrito));
		pedido.setFechaRegistro(retornarFechaHoraActual());
		pedido.setFechaAtencion(retornarFechaHoraActual());
		pedido.setFechaEnvio(retornarFechaHoraActual());
		pedido.setFechaCierre(retornarFechaHoraActual());
		pedido.setHorarioEntrega(pedido.getHorarioEntrega().replace(",", ""));
		pedido.setSerieComprobante("");
		pedido.setNumeroComprobante("");
		pedido.setEstado(PedidoEstado.PENDIENTE.name());
	}

	@Override
	public void setPedidoDeliveryExpress(Pedido pedido, String nombreDistrito) {
		pedido.setEmpleado(new Empleado(1));
		pedido.setSede(obtenerSede(nombreDistrito));
		pedido.setFechaRegistro(retornarFechaHoraActual());
		pedido.setFechaAtencion(retornarFechaHoraActual());
		pedido.setFechaEnvio(retornarFechaHoraActual());
		pedido.setFechaCierre(retornarFechaHoraActual());
		pedido.setFechaEntrega(retornarFechaActual());
		pedido.setHorarioEntrega(null);
		pedido.setSerieComprobante("");
		pedido.setNumeroComprobante("");
		pedido.setEstado(PedidoEstado.PENDIENTE.name());
	}

	@Override
	public void setPedidoRecojoTienda(Pedido pedido) {
		pedido.setEmpleado(new Empleado(1));
		pedido.setFechaRegistro(retornarFechaHoraActual());
		pedido.setFechaAtencion(retornarFechaHoraActual());
		pedido.setFechaEnvio(retornarFechaHoraActual());
		pedido.setFechaCierre(retornarFechaHoraActual());
		pedido.setDireccionEntrega(null);
		pedido.setReferenciaEntrega(null);
		pedido.setFechaEntrega(null);
		pedido.setHorarioEntrega(null);
		pedido.setMontoPago(null);
		pedido.setSerieComprobante("");
		pedido.setNumeroComprobante("");
		pedido.setEstado(PedidoEstado.PENDIENTE.name());
	}

	@Override
	public Sede obtenerSede(String nombreDistrito) {
		Distrito distrito = distritoService.findByNombre(nombreDistrito);
		List<Sede> sedes = sedeService.findByDistritoAndRecepcionPedido(distrito, true);
		for (Sede sede : sedes) {
			if (sede.getRecepcionPedido() == false) {
				sedes.remove(sede);
			}
		}
		Collections.shuffle(sedes);
		return sedes.get(0);
	}

	@Override
	public void registrarFactura(Pedido pedido, Cliente cliente, String ruc, String razonSocial,
			String domicilioLegal) {
		if (pedido.getTipoComprobante().getTipoComprobanteId() != 1) {
			cliente.setRuc(ruc);
			cliente.setRazonSocial(razonSocial);
			cliente.setDomicilioLegal(domicilioLegal);
			clienteService.update(cliente);
		}
	}

	@Override
	public Double limitarDecimal(Double numero) {
		if (numero == null) {
			numero = 0.0;
		}
		return new BigDecimal(numero).setScale(2, RoundingMode.HALF_UP).doubleValue();
	}
	
	@Override
	public List<CarritoDetalle> mostrarCarrito(Cliente cliente) {
		return carritoDetalleService.findByCarrito(carritoService.findByCliente(cliente));
	}

	@Override
	public Double mostrarMontoCarrito(List<CarritoDetalle> listaCarritoDetalle) {
		Double montoTotal = 0.0;
		for (CarritoDetalle detalle : listaCarritoDetalle) {
			montoTotal = montoTotal + (detalle.getProducto().getPrecioVenta() * detalle.getCantidad());
		}
		return limitarDecimal(montoTotal);
	}
	
	@Override
	public CarritoDetalle instanciarCarritoDetalle(Cliente cliente, Producto producto, Integer cantidad) {
		CarritoDetalle carritoDetalle = new CarritoDetalle();
		carritoDetalle.setCarrito(carritoService.findByCliente(cliente));
		carritoDetalle.setProducto(producto);
		carritoDetalle.setCantidad(cantidad);
		return carritoDetalle;
	}

	@Override
	public Double calcularSubtotal(Cliente cliente) {
		List<CarritoDetalle> carrito = mostrarCarrito(cliente);
		Double subtotal = 0.0;
		for (CarritoDetalle carritoDetalle : carrito) {
			subtotal = subtotal + (carritoDetalle.getCantidad() * carritoDetalle.getProducto().getPrecioVenta());
		}
		return limitarDecimal(subtotal);
	}

	@Override
	public Boolean validarUsuario(Authentication authentication) {
		if (authentication == null) {
			return false;
		}
		return true;
	}
}
