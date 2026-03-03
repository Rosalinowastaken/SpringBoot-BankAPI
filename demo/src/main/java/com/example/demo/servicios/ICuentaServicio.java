package com.example.demo.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.modelos.Cliente;
import com.example.demo.modelos.Cuenta;

@Service
public interface ICuentaServicio {

	
	boolean insertar (Cuenta cuenta);
	
	List<Cuenta> buscarCuentasPorCliente(String nifCliente);
	
	List<Cuenta> listarCuentas();
	
	Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta);
	
	double consultarSaldoTotal();
	
	long contarCuentas();
	
	List<Cuenta> listarCuentasEmpresarialesNegativas();

    List<Cliente> buscarClientesPorCompania(String compania);
	
}
