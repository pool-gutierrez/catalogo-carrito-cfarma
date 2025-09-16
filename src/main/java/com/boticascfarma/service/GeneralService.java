package com.boticascfarma.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.Authentication;

import com.boticascfarma.entity.CarritoDetalle;
import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Distrito;
import com.boticascfarma.entity.HorarioEntrega;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.Sede;

public interface GeneralService {
	LocalDate retornarFechaActual();
	LocalDateTime retornarFechaHoraActual();
	LocalDate retornarFechaMaxima();
	List<HorarioEntrega> horarioActual();
	List<HorarioEntrega> horarioPosterior();
	List<Distrito> retornarDistritos();
	void setPedidoDeliveryRegular(Pedido pedido, String nombreDistrito);
	void setPedidoDeliveryExpress(Pedido pedido, String nombreDistrito);
	void setPedidoRecojoTienda(Pedido pedido);
	Sede obtenerSede(String nombreDistrito);
	void registrarFactura(Pedido pedido, Cliente cliente, String ruc, String razonSocial, String domicilioLegal);
	Double limitarDecimal(Double numero);
	List<CarritoDetalle> mostrarCarrito(Cliente cliente);
	Double mostrarMontoCarrito(List<CarritoDetalle> listaCarritoDetalle);
	CarritoDetalle instanciarCarritoDetalle(Cliente cliente, Producto producto, Integer cantidad);
	Double calcularSubtotal(Cliente cliente);
	Boolean validarUsuario (Authentication authentication);
}
