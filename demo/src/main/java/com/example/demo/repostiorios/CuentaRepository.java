package com.example.demo.repostiorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.modelos.Cliente;
import com.example.demo.modelos.Cuenta;
import com.example.demo.modelos.CuentaEmpresarial;

@Repository
public interface CuentaRepository extends CrudRepository<Cuenta, String> {

	//queremos todo el objeto cuenta
	//sacamos de la entidad cuenta solo si el nuemro de cuenta coincidie con el aprametro dado
    @Query("SELECT c FROM Cuenta c WHERE c.numeroCuenta = ?1")
    Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);
    
    
    //qeuremos 2 cosas, el numero de cuenta y el saldo de todas als cuetnas de la asbe dee datos
    @Query("SELECT c.numeroCuenta, c.saldo FROM Cuenta c")
    List<Object[]> findAllCuentasAndSaldo();
    
    //queremos uan ceunta empresial
    //seleccioanmos de dicha entidad
    //fitlramos por numeros negativo y rodenamos de menor a mayor
    @Query("SELECT c FROM CuentaEmpresarial c WHERE c.saldo < 0 ORDER BY c.saldo ASC")
    List<CuentaEmpresarial> findCuentasEmpresarialesNegativas();
    
	
    @Query(""" 
    		SELECT cu FROM Cuenta cu
    		JOIN cu.titulares c
    		WHERE c.nif = ?1
    		""")
	List<Cuenta> buscarCuentasPorCliente(String nifCliente);
    
    @Query("""
    		SELECT SUM(cu.saldo) FROM Cuenta cu 
    		""")
	double consultarSaldoTotal();
	
    @Query("SELECT COUNT(cu) FROM Cuenta cu")
	int contarCuentas();
    
    
    @Query("SELECT t.compania, COUNT(c) FROM Cliente c JOIN c.telefonos t GROUP BY t.compania ORDER BY COUNT(c) DESC")
    List<Object[]> findCompaniaConMasClientes();
    
    @Query("""
    	       SELECT DISTINCT c FROM Cuenta cu
    	       JOIN cu.titulares c
    	       JOIN c.telefonos t
    	       WHERE t.compania = ?1
    	       """)
    	List<Cliente> buscarClientesPorCompania(String compania);


}