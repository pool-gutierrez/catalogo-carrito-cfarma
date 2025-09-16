package com.boticascfarma.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.Calificacion;
import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.service.CalificacionService;
import com.boticascfarma.service.CarritoDetalleService;
import com.boticascfarma.service.CarritoService;
import com.boticascfarma.service.ClienteService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.PedidoDetalleService;
import com.boticascfarma.service.PedidoService;
import com.boticascfarma.service.ProductoStockService;
import com.boticascfarma.service.SedeService;
import com.boticascfarma.service.TipoComprobanteService;
import com.boticascfarma.service.TipoEntregaService;
import com.boticascfarma.service.TipoPagoService;
import com.boticascfarma.util.Mensaje;
import com.boticascfarma.util.PedidoEstado;

@Controller
@RequestMapping(value = "/pedido")
public class PedidoController {

	@Autowired
	private ClienteService clienteService;
	@Autowired
	private TipoPagoService tipoPagoService;
	@Autowired
	private TipoComprobanteService tipoComprobanteService;
	@Autowired
	private SedeService sedeService;
	@Autowired
	private TipoEntregaService tipoEntregaService;
	@Autowired
	private PedidoService pedidoService;
	@Autowired
	private PedidoDetalleService pedidoDetalleService;
	@Autowired
	private CarritoService carritoService;
	@Autowired
	private CarritoDetalleService carritoDetalleService;
	@Autowired
	private ProductoStockService productoStockService;
	@Autowired
	private CalificacionService calificacionService;
	@Autowired
	private GeneralService generalService;
	@Autowired
	private Mensaje mensaje;

	@RequestMapping(value = "/realizar", method = RequestMethod.GET)
	public String realizarPedido(Model model, Authentication authentication) {
		if (!generalService.validarUsuario(authentication)) {
			return "redirect:/login";
		}
		Cliente cliente = clienteService.findByCorreo(authentication.getName());
		List<CarritoDetalle> carrito = generalService.mostrarCarrito(cliente);
		Double montoTotal = generalService.mostrarMontoCarrito(carrito);
		if (carrito.isEmpty()) {
			return "redirect:/carrito/detalle";
		}
		if (montoTotal < 10.0) {
			model.addAttribute("mensaje", mensaje.getMinCompra());
			model.addAttribute("cartHidden", "cartHidden");
			return "carrito_detail";
		}
		model.addAttribute("pedido", new Pedido());
		model.addAttribute("cliente", cliente);
		model.addAttribute("tipoEntrega", tipoEntregaService.findAll());
		model.addAttribute("distritos", generalService.retornarDistritos());
		model.addAttribute("sedes", sedeService.findByRecepcionPedido(true));
		model.addAttribute("fechaActual", generalService.retornarFechaActual());
		model.addAttribute("fechaMaxima", generalService.retornarFechaMaxima());
		model.addAttribute("horarioActual", generalService.horarioActual());
		model.addAttribute("horarioPosterior", generalService.horarioPosterior());
		model.addAttribute("comprobante", tipoComprobanteService.findAll());
		model.addAttribute("subtotal", generalService.calcularSubtotal(cliente));
		model.addAttribute("tipoPagos", tipoPagoService.findAll());
		model.addAttribute("cartHidden", "cartHidden");
		model.addAttribute("noSticky", "noSticky");
		return "pedido_save";
	}

	@RequestMapping(value = "/realizar", method = RequestMethod.POST)
	public String registrarPedido(Pedido pedido, Errors errors, Model model, Authentication authentication,
			@RequestParam("distrito") String distrito, @RequestParam("ruc") String ruc,
			@RequestParam("razonSocial") String razonSocial, @RequestParam("domicilioLegal") String domicilioLegal) {
		Cliente cliente = clienteService.findByCorreo(authentication.getName());
		try {
			if (errors.hasErrors()) {
				model.addAttribute("mensaje", mensaje.getErrorPedido());
				return "pedido_save";
			}
			if (pedido.getTipoEntrega().getTipoEntregaId() == 1) {
				generalService.setPedidoDeliveryRegular(pedido, distrito);
				generalService.registrarFactura(pedido, cliente, ruc, razonSocial, domicilioLegal);
			} else if (pedido.getTipoEntrega().getTipoEntregaId() == 2) {
				generalService.setPedidoDeliveryExpress(pedido, distrito);
				generalService.registrarFactura(pedido, cliente, ruc, razonSocial, domicilioLegal);
			} else if (pedido.getTipoEntrega().getTipoEntregaId() == 3) {
				generalService.setPedidoRecojoTienda(pedido);
				generalService.registrarFactura(pedido, cliente, ruc, razonSocial, domicilioLegal);
			}
			pedidoService.insert(pedido);
			for (CarritoDetalle carritoDetalle : generalService.mostrarCarrito(cliente)) {
				PedidoDetalle pedidoDetalle = new PedidoDetalle();
				pedidoDetalle.setPedido(pedido);
				pedidoDetalle.setProducto(carritoDetalle.getProducto());
				pedidoDetalle.setPrecioUnitario(carritoDetalle.getProducto().getPrecioVenta());
				pedidoDetalle.setCantidad(carritoDetalle.getCantidad());
				pedidoDetalleService.insert(pedidoDetalle);
				
				ProductoStock productoStock = productoStockService.findByProductoAndSede(
						carritoDetalle.getProducto(), pedido.getSede());
				productoStock.setStock(productoStock.getStock()-carritoDetalle.getCantidad());
				productoStockService.update(productoStock);
			}
			carritoDetalleService.deleteAllByCarrito(generalService.mostrarCarrito(cliente));
			carritoService.delete(carritoService.findByCliente(cliente));
			return "redirect:/pedido?success";
		} catch (Exception e) {
			return "redirect:/";
		}
	}

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String verPedidos(Model model, Authentication authentication) {
		if (generalService.validarUsuario(authentication)) {
			List<Pedido> pedidos = pedidoService.findByCliente(authentication.getName());
			if (pedidos.size() == 0) {
				return "pedido_empty";
			}
			model.addAttribute("pedidos", pedidos);
			return "pedido_view";
		}
		return "redirect:/";
	}

	@RequestMapping(value = "/{pedidoId}", method = RequestMethod.GET)
	public String verPedidoDetalle(Model model, Authentication authentication, @PathVariable Integer pedidoId) {
		Pedido pedido = pedidoService.findById(pedidoId);
		if (pedido == null) {
			return "redirect:/pedido";
		} else {
			if (pedido.getCliente().getCorreo().equals(authentication.getName())) {
				Double subtotal = 0.0;
				for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
					subtotal += (detalle.getPrecioUnitario() * detalle.getCantidad());
				}
				if (calificacionService.findByPedido(pedido) == null) {
					model.addAttribute("calificacion", new Calificacion());
				}
				model.addAttribute("pedido", pedido);
				model.addAttribute("subtotal", generalService.limitarDecimal(subtotal));
				return "pedido_detail";
			} else {
				return "redirect:/pedido";
			}
		}
	}

	@RequestMapping(value = "/calificar", method = RequestMethod.POST)
	public String calificarPedido(Model model, Authentication authentication, @Valid Calificacion calificacion,
			Errors errors) {
		if (errors.hasErrors()) {
			model.addAttribute("mensaje", mensaje.getErrorCaif());
			model.addAttribute("pedidos", pedidoService.findByCliente(authentication.getName()));
			return "pedido_view";
		}
		calificacionService.insert(calificacion);
		return "redirect:/pedido/" + calificacion.getPedido().getPedidoId();
	}
	
	@RequestMapping(value = "/comprobante/{pedidoId}", method = RequestMethod.GET)
	public String verComprobante(Model model, Authentication authentication, @PathVariable Integer pedidoId) {
		Pedido pedido = pedidoService.findById(pedidoId);
		if (pedido == null) {
			return "redirect:/pedido";
		} else {
			if (pedido.getCliente().getCorreo().equals(authentication.getName())) {
				Double subtotal = 0.0;
				for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
					subtotal += (detalle.getPrecioUnitario() * detalle.getCantidad());
				}
				if (pedido.getTipoComprobante().getTipoComprobanteId()==1) {
					model.addAttribute("pedido", pedido);
					model.addAttribute("subtotal", generalService.limitarDecimal(subtotal));
					return "pedido_boleta";
				} else {
					model.addAttribute("pedido", pedido);
					model.addAttribute("subtotal", generalService.limitarDecimal(subtotal));
					return "pedido_factura";
				}
			} else {
				return "redirect:/pedido";
			}
		}
	}
	
	@RequestMapping(value = "/cancelar/{pedidoId}", method = RequestMethod.GET)
	public String cancelarPedido(@PathVariable Integer pedidoId, Authentication authentication) {
		Pedido pedido = pedidoService.findById(pedidoId);
		if (pedido == null) {
			return "redirect:/pedido/";
		}
		pedido.setEstado(PedidoEstado.CANCELADO.name());
		pedidoService.update(pedido);
		for (PedidoDetalle pedidoDetalle : pedido.getItemsDetallePedido()) {
			ProductoStock productoStock = productoStockService.findByProductoAndSede(
					pedidoDetalle.getProducto(), pedido.getSede());
			productoStock.setStock(productoStock.getStock()+pedidoDetalle.getCantidad());
			productoStockService.update(productoStock);
		}
		return "redirect:/pedido/" + pedidoId;
	}
}
