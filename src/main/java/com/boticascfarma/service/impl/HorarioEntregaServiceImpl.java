package com.boticascfarma.service.impl;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.HorarioEntrega;
import com.boticascfarma.repository.HorarioEntregaRepository;
import com.boticascfarma.service.HorarioEntregaService;

@Service
public class HorarioEntregaServiceImpl implements HorarioEntregaService {

	@Autowired
	private HorarioEntregaRepository horarioEntregaRepository;

	@Override
	public List<HorarioEntrega> findAll() {
		List<HorarioEntrega> horarios = horarioEntregaRepository.findAll();
		List<HorarioEntrega> filtro = new ArrayList<>();
		for (HorarioEntrega horario : horarios) {
			if (horario.getTipoEntrega().getTipoEntregaId() == 1) {
				filtro.add(horario);
			}
		}
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm a");		
		HorarioEntrega nuevoHorario = new HorarioEntrega();
		nuevoHorario.setHorarioEntregaId(0);
		nuevoHorario.setTipoEntrega(filtro.get(0).getTipoEntrega());
		nuevoHorario.setHoraInicial(filtro.get(0).getHoraInicial());
		nuevoHorario.setHoraFinal(filtro.get(filtro.size() - 1).getHoraFinal());
		nuevoHorario.setDescripcion("De " + nuevoHorario.getHoraInicial().format(formato) + " a " + nuevoHorario.getHoraFinal().format(formato));
		horarios.add(nuevoHorario);
		return horarios;
	}
}
