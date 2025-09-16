package com.boticascfarma.controller;

import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Cliente;
import com.boticascfarma.service.CategoriaService;
import com.boticascfarma.service.ClienteService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.HorarioEntregaService;
import com.boticascfarma.service.ProductoService;
import com.boticascfarma.service.SedeService;

@Controller
@ControllerAdvice
public class HomeController {

	@Autowired
	private ClienteService clienteService;
	@Autowired
	private ProductoService productoService;
	@Autowired
	private CategoriaService categoriaService;
	@Autowired
	private SedeService sedeService;
	@Autowired
	private HorarioEntregaService horarioService;
	@Autowired
	private GeneralService generalService;
	
	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String mostrarCatalogo(Model model) {
		model.addAttribute("otrosProductos", productoService.findByNoSintoma());
		return "index";
	}
	
	@RequestMapping(value = { "/nosotros", "/nosotros/" }, method = RequestMethod.GET)
	public String mostrarNosotros() {
		return "nosotros";
	}
	
	@RequestMapping(value = { "/boticas", "/boticas/" }, method = RequestMethod.GET)
	public String mostrarBoticas(Model model) {
		model.addAttribute("boticas", sedeService.findAll());
		return "boticas";
	}
	
	@RequestMapping(value = { "/delivery", "/delivery/" }, method = RequestMethod.GET)
	public String mostrarDelivery(Model model) {
		model.addAttribute("distritos", generalService.retornarDistritos());
		model.addAttribute("horarios", horarioService.findAll());
		return "delivery";
	}

	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public String mostrarLogin(Authentication authentication) {
		if (authentication != null) {
			return "redirect:/";
		}
		return "login";
	}

	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String cerrarSesion(HttpServletRequest request, HttpServletResponse response, 
			@RequestParam(name = "redirect", required = false) String redirect) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication != null) {
			new SecurityContextLogoutHandler().logout(request, response, authentication);
		}
		Cookie jsessionId = new Cookie("JSESSIONID", "");
		Cookie rememberMeCookie = new Cookie("remember-me", "");
		rememberMeCookie.setMaxAge(0);
		jsessionId.setMaxAge(0);
		response.addCookie(rememberMeCookie);
		response.addCookie(jsessionId);
		if (redirect == null) {
			return "redirect:login?logout";
		} else {
			return "redirect:login?logout&redirect";
		}
	}
	
	@ModelAttribute
	public void addAttributes(Model model, Authentication authentication) {
		model.addAttribute("productos", productoService.findAll());
		model.addAttribute("categorias", categoriaService.findAll());
		if (authentication != null) {
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			List<CarritoDetalle> carrito = generalService.mostrarCarrito(cliente);
			model.addAttribute("carrito", carrito);
			model.addAttribute("monto", generalService.mostrarMontoCarrito(carrito));
			model.addAttribute("contadorCarrito", carrito.size());
		}
	}
}
