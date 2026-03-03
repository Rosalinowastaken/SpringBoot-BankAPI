package com.example.demo.servicios;

import java.util.List;
import java.util.Optional;

import com.example.demo.modelos.Cliente;

public interface IClienteServicio {

	boolean insertar(Cliente cliente);
	
	//tipso de one to many : uno que crece y otro que no
	
	List<Cliente> listarClientes();
	
	Optional<Cliente> buscarPorNif(String nif);
	
	long contarClientes();
	
	Optional<String> consultarCompaniaConMasClientes();
	Optional<Cliente> consultarClienteConMasDinero(); // total de saldos de sus cuentas
	
	boolean eliminar(String nif);

	

}
