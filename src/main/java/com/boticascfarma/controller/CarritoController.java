package com.boticascfarma.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.Carrito;
import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.service.CarritoDetalleService;
import com.boticascfarma.service.CarritoService;
import com.boticascfarma.service.ClienteService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.ProductoService;
import com.boticascfarma.util.Mensaje;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

	@Autowired
	private CarritoService carritoService;
	@Autowired
	private CarritoDetalleService carritoDetalleService;
	@Autowired
	private ClienteService clienteService;
	@Autowired
	private ProductoService productoService;
	@Autowired
	private GeneralService generalService;
	@Autowired
	private Mensaje mensaje;

	@RequestMapping(value = "/ind/{productoId}", method = RequestMethod.GET)
	public String agregarCarritoInd(@PathVariable Integer productoId, Authentication authentication, Model model) {
		try {
			if (!generalService.validarUsuario(authentication)) {
				return "redirect:/login";
			}
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			Carrito carritoDb = carritoService.findByCliente(cliente);
			Producto producto = productoService.findById(productoId);
			if (carritoDb == null) {
				Carrito carrito = new Carrito();
				carrito.setCliente(cliente);
				carritoService.insert(carrito);
				carritoDetalleService.insert(generalService.instanciarCarritoDetalle(cliente, producto, 1));
				return "redirect:/producto/" + productoId;
			} else {
				CarritoDetalle carritoDetalle = carritoDetalleService.findByCarritoAndProducto(carritoDb, producto);
				if (carritoDetalle == null) {
					carritoDetalleService.insert(generalService.instanciarCarritoDetalle(cliente, producto, 1));
					return "redirect:/producto/" + productoId;
				} else {
					if (productoService.findByLessStock(producto) <= carritoDetalle.getCantidad()) {
						return "redirect:/?stock";
					} else {
						carritoDetalle.setCantidad(carritoDetalle.getCantidad() + 1);
						carritoDetalleService.update(carritoDetalle);
						return "redirect:/producto/" + productoId;
					}
				}
			}
		} catch (Exception e) {
			model.addAttribute("mensaje", mensaje.getErrorCarrito());
			return "index";
		}
	}

	@RequestMapping(value = "/det", method = RequestMethod.GET)
	public String agregarCarritoForm(@RequestParam("productoId") Integer productoId,
			@RequestParam("inputCantidad") Integer inputCantidad, Authentication authentication, Model model) {
		try {
			if (!generalService.validarUsuario(authentication)) {
				return "redirect:/login";
			}
			if (inputCantidad <= 0) {
				inputCantidad = 1;
			}
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			Carrito carritoDb = carritoService.findByCliente(cliente);
			Producto producto = productoService.findById(productoId);
			Integer minimoStock = productoService.findByLessStock(producto);
			if (carritoDb == null && minimoStock >= inputCantidad) {
				Carrito carrito = new Carrito();
				carrito.setCliente(cliente);
				carritoService.insert(carrito);
				carritoDetalleService.insert(generalService.instanciarCarritoDetalle(cliente, producto, 1));
				return "redirect:/producto/" + productoId;
			} else if (carritoDb != null && minimoStock < inputCantidad) {
				return "redirect:/producto/" + productoId + "?stock";
			} else {
				CarritoDetalle carritoDetalle = carritoDetalleService.findByCarritoAndProducto(carritoDb, producto);
				if (carritoDetalle == null && minimoStock >= inputCantidad) {
					carritoDetalleService
							.insert(generalService.instanciarCarritoDetalle(cliente, producto, inputCantidad));
					return "redirect:/producto/" + productoId;
				} else {
					if (minimoStock < (carritoDetalle.getCantidad() + inputCantidad)) {
						return "redirect:/producto/" + productoId + "?stock";
					} else {
						carritoDetalle.setCantidad(carritoDetalle.getCantidad() + inputCantidad);
						carritoDetalleService.update(carritoDetalle);
						return "redirect:/producto/" + productoId;
					}
				}
			}
		} catch (Exception e) {
			return "redirect:/producto/" + productoId + "?error";
		}
	}

	@RequestMapping(value = "/eliminar/{productoId}", method = RequestMethod.GET)
	public String eliminarProductoCarrito(@PathVariable Integer productoId, Authentication authentication,
			Model model) {
		try {
			if (!generalService.validarUsuario(authentication)) {
				return "redirect:/login";
			}
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			CarritoDetalle carritoDetalle = carritoDetalleService.findByCarritoAndProducto(
					carritoService.findByCliente(cliente), productoService.findById(productoId));
			carritoDetalleService.delete(carritoDetalle);
			return "redirect:/";
		} catch (Exception e) {
			return "redirect:/";
		}
	}

	@RequestMapping(value = "/quitar/{productoId}", method = RequestMethod.GET)
	public String quitarCantidadCarrito(@PathVariable Integer productoId, Authentication authentication, Model model) {
		try {
			if (!generalService.validarUsuario(authentication)) {
				return "redirect:/login";
			}
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			CarritoDetalle carritoDetalle = carritoDetalleService.findByCarritoAndProducto(
					carritoService.findByCliente(cliente), productoService.findById(productoId));
			Integer cantidad = carritoDetalle.getCantidad() - 1;
			if (cantidad == 0) {
				return "redirect:/carrito/detalle";
			}
			carritoDetalle.setCantidad(cantidad);
			carritoDetalleService.update(carritoDetalle);
			return "redirect:/carrito/detalle";
		} catch (Exception e) {
			return "redirect:/carrito/detalle";
		}
	}

	@RequestMapping(value = "/aumentar/{productoId}", method = RequestMethod.GET)
	public String aumentarCantidadCarrito(@PathVariable Integer productoId, Authentication authentication,
			Model model) {
		try {
			if (!generalService.validarUsuario(authentication)) {
				return "redirect:/login";
			}
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			Producto producto = productoService.findById(productoId);
			CarritoDetalle carritoDetalle = carritoDetalleService
					.findByCarritoAndProducto(carritoService.findByCliente(cliente), producto);
			Integer cantidad = carritoDetalle.getCantidad() + 1;
			if (cantidad > productoService.findByLessStock(producto)) {
				model.addAttribute("mensaje", mensaje.getMaxStock());
				addValues(model, authentication);
				return "carrito_detail";
			} else {
				carritoDetalle.setCantidad(cantidad);
				carritoDetalleService.update(carritoDetalle);
				return "redirect:/carrito/detalle";
			}
		} catch (Exception e) {
			return "redirect:/carrito/detalle";
		}
	}

	@RequestMapping(value = { "/detalle", "/detalle/" }, method = RequestMethod.GET)
	public String verDetalleCarrito(Authentication authentication, Model model) {
		try {
			if (!generalService.validarUsuario(authentication)) {
				return "redirect:/login";
			}
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			if (generalService.mostrarCarrito(cliente).size() == 0) {
				return "carrito_empty";
			}
			addValues(model, authentication);
			return "carrito_detail";
		} catch (Exception e) {
			return "redirect:/";
		}
	}

	@RequestMapping(value = "/detalle/eliminar/{productoId}", method = RequestMethod.GET)
	public String eliminarProductoCarritoDetalle(@PathVariable Integer productoId, Authentication authentication,
			Model model) {
		try {
			if (!generalService.validarUsuario(authentication)) {
				return "redirect:/login";
			}
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			CarritoDetalle carritoDetalle = carritoDetalleService.findByCarritoAndProducto(
					carritoService.findByCliente(cliente), productoService.findById(productoId));
			carritoDetalleService.delete(carritoDetalle);
			return "redirect:/carrito/detalle";
		} catch (Exception e) {
			return "redirect:/carrito/detalle";
		}
	}

	private void addValues(Model model, Authentication authentication) {
		Cliente cliente = clienteService.findByCorreo(authentication.getName());
		List<CarritoDetalle> carrito = generalService.mostrarCarrito(cliente);
		Integer contador = 0;
		for (CarritoDetalle detalle : carrito) {
			contador += detalle.getCantidad();
		}
		model.addAttribute("cartHidden", "cartHidden");
		model.addAttribute("contador", contador);
	}
}
