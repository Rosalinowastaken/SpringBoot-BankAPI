package org.dam2.reportcarrera.servicio;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.dam2.reportcarrera.configuracion.DtoConverter;
import org.dam2.reportcarrera.modelo.dto.CorredorDto;
import org.dam2.reportcarrera.modelo.entidad.Corredor;
import org.dam2.reportcarrera.repositorio.CorredorRepositorio;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CorredorServicioImpl implements ICorredorServicio {

	@Autowired 
	private CorredorRepositorio corredorDAO;
	@Autowired
	private DtoConverter dtoConverter;
	
	@Override
	public boolean insertar(CorredorDto corredor) {
		// TODO Auto-generated method stub
		boolean exito = false;
		
		if (!corredorDAO.existsById(corredor.getDni()))
			corredorDAO.save(dtoConverter.map(corredor, Corredor.class));
		
		
		return exito;
	}
	@Override
	public List<CorredorDto> findAll() {
		// TODO Auto-generated method stub
		
		return dtoConverter.
				mapAll((List<Corredor>)corredorDAO.findAll(), 
						CorredorDto.class);
	}
	@Override
	public Optional<CorredorDto> findByDNI(String dni) {
		// TODO Auto-generated method stub
		return corredorDAO.findById(dni).
				map(c -> dtoConverter.map(c, CorredorDto.class));
	}

	
	
}

