package com.boticascfarma.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

@Service
@PropertySource("classpath:messages.properties")
public class Mensaje {

	@Value("${dni-exist}")
	public String dniExist;
	@Value("${correo-exist}")
	public String correoExist;
	@Value("${password-confirm}")
	public String passwordConfirm;
	@Value("${password-update}")
	public String passwordUpdate;
	@Value("${error-pedido}")
	public String errorPedido;
	@Value("${exit-pedido}")
	public String exitPedido;
	@Value("${max-stock}")
	public String maxStock;
	@Value("${min-compra}")
	public String minCompra;
	@Value("${empty-carrito}")
	public String emptyCarrito;
	@Value("${add-carrito}")
	public String addCarrito;
	@Value("${error-carrito}")
	public String errorCarrito;
	@Value("${error-calif}")
	public String errorCaif;

	public String getDniExist() {
		return dniExist;
	}

	public void setDniExist(String dniExist) {
		this.dniExist = dniExist;
	}

	public String getCorreoExist() {
		return correoExist;
	}

	public void setCorreoExist(String correoExist) {
		this.correoExist = correoExist;
	}

	public String getPasswordConfirm() {
		return passwordConfirm;
	}

	public void setPasswordConfirm(String passwordConfirm) {
		this.passwordConfirm = passwordConfirm;
	}

	public String getPasswordUpdate() {
		return passwordUpdate;
	}

	public void setPasswordUpdate(String passwordUpdate) {
		this.passwordUpdate = passwordUpdate;
	}

	public String getErrorPedido() {
		return errorPedido;
	}

	public void setErrorPedido(String errorPedido) {
		this.errorPedido = errorPedido;
	}
	
	public String getExitPedido() {
		return exitPedido;
	}

	public void setExitPedido(String exitPedido) {
		this.exitPedido = exitPedido;
	}

	public String getMaxStock() {
		return maxStock;
	}

	public void setMaxStock(String maxStock) {
		this.maxStock = maxStock;
	}

	public String getMinCompra() {
		return minCompra;
	}

	public void setMinCompra(String minCompra) {
		this.minCompra = minCompra;
	}

	public String getEmptyCarrito() {
		return emptyCarrito;
	}

	public void setEmptyCarrito(String emptyCarrito) {
		this.emptyCarrito = emptyCarrito;
	}

	public String getAddCarrito() {
		return addCarrito;
	}

	public void setAddCarrito(String addCarrito) {
		this.addCarrito = addCarrito;
	}

	public String getErrorCarrito() {
		return errorCarrito;
	}

	public void setErrorCarrito(String errorCarrito) {
		this.errorCarrito = errorCarrito;
	}

	public String getErrorCaif() {
		return errorCaif;
	}

	public void setErrorCaif(String errorCaif) {
		this.errorCaif = errorCaif;
	}
}
