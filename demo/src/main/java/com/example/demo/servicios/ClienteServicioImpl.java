package com.example.demo.servicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.modelos.Cliente;
import com.example.demo.modelos.Cuenta;
import com.example.demo.modelos.Telefono;
import com.example.demo.repostiorios.ClienteRepository;
import com.example.demo.repostiorios.CuentaRepository;

import jakarta.transaction.Transactional;

@Service
public class ClienteServicioImpl implements IClienteServicio {

	@Autowired
	ClienteRepository clienteDAO;
	
	@Autowired
	CuentaRepository cuentaDAO;
	
	@Override
	public boolean insertar(Cliente cliente) {
		// TODO Auto-generated method stub
		boolean exito = false;
		if(!clienteDAO.existsById(cliente.getNif())){
			clienteDAO.save(cliente);
			exito = true;
		}
		return exito;
	}

	@Override
	public List<Cliente> listarClientes() {
		// TODO Auto-generated method stub
		return (List<Cliente>) clienteDAO.findAll();
	}

	@Override
	public Optional<Cliente> buscarPorNif(String nif) {
		// TODO Auto-generated method stub
		Optional<Cliente> cliente = clienteDAO.findById(nif);
		return cliente;
	}


	@Override
	public long contarClientes() {
		// TODO Auto-generated method stub
		return clienteDAO.contarClientes();
	}

    @Override
    public Optional<String> consultarCompaniaConMasClientes() {
        List<Object[]> resultados = clienteDAO.findCompaniaConMasClientes();
        if (!resultados.isEmpty()) {
            return Optional.of((String) resultados.get(0)[0]); 
        }
        return Optional.empty();
    }

    @Override
    public Optional<Cliente> consultarClienteConMasDinero() {
        List<Cliente> clientes = clienteDAO.findClientesOrdenadosPorDinero();
        if (!clientes.isEmpty()) {
            return Optional.of(clientes.get(0)); 
        }
        return Optional.empty();
    }
    

    @Transactional
	@Override
	public boolean eliminar(String nif) {
		// TODO Auto-generated method stub

		boolean exito;
		exito = clienteDAO.existsById(nif);
		//el &= vuelve a int a booleano si es 0 false si es ams de 0 true
		exito &= clienteDAO.eliminarRelacionesCuentas(nif) > 0;
		clienteDAO.deleteById(nif);
		
		return exito;
		
	}
    
    

}
