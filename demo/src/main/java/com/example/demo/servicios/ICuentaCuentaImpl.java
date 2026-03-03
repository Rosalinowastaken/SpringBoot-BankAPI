package com.example.demo.servicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.modelos.Cliente;
import com.example.demo.modelos.Cuenta;
import com.example.demo.repostiorios.CuentaRepository;

@Service
public class ICuentaCuentaImpl implements ICuentaServicio {

	@Autowired
	CuentaRepository cuentaDAO;
	
	@Override
	public boolean insertar(Cuenta cuenta) {
		// TODO Auto-generated method stub
		boolean exito = false;
		if(!cuentaDAO.existsById(cuenta.getNumeroCuenta())) {
			cuentaDAO.save(cuenta);
			exito = true;
		}
		return exito;
	}

	@Override
	public List<Cuenta> buscarCuentasPorCliente(String nifCliente) {
		// TODO Auto-generated method stub
		List<Cuenta> cuentas = cuentaDAO.buscarCuentasPorCliente(nifCliente);
		return cuentas;
	}

	@Override
	public List<Cuenta> listarCuentas() {
	    return (List<Cuenta>) cuentaDAO.findAll();
	}

	@Override
	public Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta) {
		// TODO Auto-generated method stub
		Optional<Cuenta> cuenta = cuentaDAO.findByNumeroCuenta(numeroCuenta); 
		return cuenta;
	}

	@Override
	public double consultarSaldoTotal() {
		// TODO Auto-generated method stub
		return cuentaDAO.consultarSaldoTotal();
	}

	@Override
	public long contarCuentas() {
		// TODO Auto-generated method stub
		return cuentaDAO.contarCuentas();
	}

	
    @Override
    public List<Cuenta> listarCuentasEmpresarialesNegativas() {
        return new ArrayList<>(cuentaDAO.findCuentasEmpresarialesNegativas());
    }

	@Override
	public List<Cliente> buscarClientesPorCompania(String compania) {
		// TODO Auto-generated method stub
		return cuentaDAO.buscarClientesPorCompania(compania);
	}
    



}
