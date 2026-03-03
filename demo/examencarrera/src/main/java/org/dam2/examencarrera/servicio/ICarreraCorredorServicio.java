package org.dam2.reportcarrera.servicio;

import java.util.List;

import org.dam2.reportcarrera.modelo.dto.CarreraConCorredorCompletoDto;
import org.dam2.reportcarrera.modelo.dto.CarreraCorredorDto;
import org.dam2.reportcarrera.modelo.dto.CarreraDto;
import org.dam2.reportcarrera.modelo.dto.CorredorDto;


public interface ICarreraCorredorServicio {
	public int insertarCorredorCarrera (CarreraConCorredorCompletoDto carreraCorredorDto);
	public boolean anotarTiempoCorredorCarrera (CarreraCorredorDto carreraCorredorDto);
	public List<CarreraCorredorDto> findAll();

}

