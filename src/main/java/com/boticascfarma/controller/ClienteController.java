package com.boticascfarma.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.service.ClienteService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.util.Mensaje;

@Controller
@RequestMapping(value = "/cuenta")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;
	@Autowired
	private GeneralService generalService;
	@Autowired
	private BCryptPasswordEncoder bCrypt;
	@Autowired
	private Mensaje mensaje;

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registraCliente(Model model, Authentication authentication) {
		if (authentication != null) {
			return "redirect:/cuenta/";
		}
		model.addAttribute("cliente", new Cliente());
		return "cliente_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarClientePost(Model model, @Valid Cliente cliente, Errors errors,
			@RequestParam("confirmPass") String contrasenaConfirmacion) {
		if (errors.hasErrors()) {
			cliente.setContrasena("");
			return "cliente_save";
		}
		
		if (cliente.getContrasena().equals(contrasenaConfirmacion)) {
			if (clienteService.findByDni(cliente.getDni()) == null) {
				if (clienteService.findByCorreo(cliente.getCorreo()) == null) {
					cliente.setContrasena(bCrypt.encode(cliente.getContrasena()));
					cliente.setEstado(true);
					clienteService.insert(cliente);
					return "redirect:/login";
				}
				sendError(model, cliente, mensaje.getCorreoExist());
				return "cliente_save";
			}
			sendError(model, cliente, mensaje.getDniExist());
			return "cliente_save";
		} else {
			sendError(model, cliente, mensaje.getPasswordConfirm());
			return "cliente_save";
		}
	}
	
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String actualizarCliente(Model model, Authentication authentication) {
		if (generalService.validarUsuario(authentication)) {
			Cliente cliente = clienteService.findByCorreo(authentication.getName());
			cliente.setContrasena("");
			model.addAttribute("cliente", cliente);
			return "cliente_update";
		}
		return "/login";
	}
	
	@RequestMapping(value = "", method = RequestMethod.GET)
	public String actualizarClienteRedirect() {
		return "redirect:/cuenta/";
	}

	@RequestMapping(value = "/", method = RequestMethod.POST)
	public String actualizarClientePost(Model model, @Valid Cliente cliente, Errors errors, 
			Authentication authentication,
			@RequestParam(name = "chkUpdatePassword", required = false) String chkContrasenaNueva,
			@RequestParam(name = "newPassword", required = false) String contrasenaNueva,
			@RequestParam(name = "newPasswordConfirm", required = false) String contrasenaNuevaConfirmacion) {
		Cliente clienteDb = clienteService.findByCorreo(authentication.getName());
		String contrasenaActual = cliente.getContrasena();
		if (errors.hasErrors()) {
			return "cliente_update";
		}
		if (chkContrasenaNueva != null) {
			if ((contrasenaNueva.equals(contrasenaNuevaConfirmacion))
					&& bCrypt.matches(contrasenaActual, clienteDb.getContrasena())) {
				cliente.setClienteId(clienteDb.getClienteId());
				cliente.setContrasena(bCrypt.encode(contrasenaNuevaConfirmacion));
				cliente.setEstado(clienteDb.getEstado());
				clienteService.update(cliente);
				return "redirect:/logout?redirect";
			} else if (!bCrypt.matches(contrasenaActual, clienteDb.getContrasena())) {
				sendError(model, cliente, mensaje.getPasswordUpdate());
				return "cliente_update";
			} else {
				sendError(model, cliente, mensaje.getPasswordConfirm());
				return "cliente_update";
			}
		} else {
			if (bCrypt.matches(contrasenaActual, clienteDb.getContrasena())) {
				cliente.setClienteId(clienteDb.getClienteId());
				cliente.setContrasena(clienteDb.getContrasena());
				cliente.setEstado(clienteDb.getEstado());
				if (!clienteDb.getCorreo().equals(cliente.getCorreo())) {
					clienteService.update(cliente);
					return "redirect:/logout?redirect";
				} else {
					clienteService.update(cliente);
					return "redirect:/";
				}
			} else {
				sendError(model, cliente, mensaje.getPasswordUpdate());
				return "cliente_update";
			}
		}
	}
	
	private void sendError(Model model, Cliente cliente, String mensaje) {
		cliente.setContrasena("");
		model.addAttribute("mensaje", mensaje);
		model.addAttribute("cliente", cliente);
	}
}
