package com.boticascfarma.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.Sintoma;
import com.boticascfarma.entity.Subcategoria;
import com.boticascfarma.service.CategoriaService;
import com.boticascfarma.service.ProductoService;
import com.boticascfarma.service.SintomaService;
import com.boticascfarma.service.SubcategoriaService;

@Controller
@RequestMapping("/producto")
public class ProductoController {

	@Autowired
	private ProductoService productoService;
	@Autowired
	private CategoriaService categoriaService;
	@Autowired
	private SubcategoriaService subcategoriaService;
	@Autowired
	private SintomaService sintomaService;
	
	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarProductos(Model model) {
		return "redirect:/";
	}
	
	@RequestMapping(value = "/{productoId}", method = RequestMethod.GET)
	public String verDetalle(@PathVariable("productoId") Integer productoId, Model model,
			Authentication authentication) {
		Producto producto = productoService.findById(productoId);
		if (producto.getEstado().booleanValue() == false) {
			return "redirect:/";
		} else {
			List<Producto> productosRelacionados = productoService.findBySubcategoria(producto.getSubcategoria());
			for (int i = 0; i < productosRelacionados.size(); i++) {
				productosRelacionados.remove(producto);
			}
			model.addAttribute("producto", producto);
			model.addAttribute("productosRelacionados", productosRelacionados);
			return "producto_detail";
		}
	}
	
	@RequestMapping(value = "/categoria/{categoriaId}", method = RequestMethod.GET)
	public String listarProductosPorCategoria(@PathVariable("categoriaId") Integer categoriaId, Model model) {
		Categoria categoria = categoriaService.findById(categoriaId);
		if (categoria == null) {
			return "redirect:/producto/";
		}
		model.addAttribute("productosCategoria", productoService.filterByCategoria(categoria));
		model.addAttribute("categoriaId", categoriaId);
		model.addAttribute("subcategorias", subcategoriaService.findByCategoria(categoria));
		return "producto_filter";
	}
	
	@RequestMapping(value = "/categoria/{categoriaId}/{subcategoriaId}", method = RequestMethod.GET)
	public String listarProductosPorSubcategoria(@PathVariable("categoriaId") Integer categoriaId, 
			@PathVariable("subcategoriaId") Integer subcategoriaId, Model model) {
		Categoria categoria = categoriaService.findById(categoriaId);
		Subcategoria subcategoria = subcategoriaService.findById(subcategoriaId);
		if (categoria == null) {
			return "redirect:/producto/";
		}
		if (subcategoria == null) {
			return "redirect:/producto/";
		}
		model.addAttribute("productosCategoria", productoService.filterBySubcategoria(subcategoria));
		model.addAttribute("categoriaId", categoriaId);
		model.addAttribute("subcategorias", subcategoriaService.findByCategoria(categoria));
		model.addAttribute("subcategoriaId", subcategoriaId);
		return "producto_filter";
	}
	
	@RequestMapping(value = "/medicamento", method = RequestMethod.GET)
	public String listarProductosMedicamentos(Model model) {
		model.addAttribute("medicamentos", productoService.findBySintoma());
		model.addAttribute("sintomas", sintomaService.findAll());
		return "producto_filter_medicamento";
	}
	
	@RequestMapping(value = "/medicamento/{sintomaId}", method = RequestMethod.GET)
	public String listarProductosMedicamentosPorSintoma(@PathVariable("sintomaId") Integer sintomaId, 
			Model model) {
		Sintoma sintoma = sintomaService.findById(sintomaId);
		if (sintoma != null) {
			List<Producto> productos = productoService.filterBySintoma(sintomaId);			
			model.addAttribute("medicamentos", productos);
			model.addAttribute("sintomas", sintomaService.findAll());
			model.addAttribute("sintomaId", sintomaId);
			return "producto_filter_medicamento";
		} else {
			return "redirect:/producto/medicamento";
		}
	}
}
