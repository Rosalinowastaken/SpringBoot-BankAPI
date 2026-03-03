package com.example.demo.repostiorios;



import com.example.demo.modelos.Cliente;

import jakarta.transaction.Transactional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//AÑADIR PUBLIC
@Repository
public interface ClienteRepository extends CrudRepository<Cliente, String> {

	//selecciona todos lso clientes
	//luego solo aquellos que el valor aval se igual al maximo posible de la tabla
	//ahcer subconsulta que bsuca el valor mayor aval
    @Query("SELECT c FROM Cliente c WHERE c.valorAval >= (SELECT MAX(c2.valorAval) FROM Cliente c2)")
    Optional<Cliente> findClienteConMayorAval();
    //corregir
    
    
    //selecciona los titulates de todas als cuentas cuenta
    //empezamos la query desde ceunta
    //unimos los titutalres con las cuentas
    //los agrupamos segun la cuenta que tengan en comun
    //oredanmos por el saldo , de mayora  emnor
    
    @Query("""
    	    SELECT cli FROM Cuenta c 
    	    JOIN c.titulares cli 
    	    GROUP BY cli 
    	    ORDER BY SUM(c.saldo) DESC
    	    """)
    	List<Cliente> findClientesOrdenadosPorDinero();

    //obtenemos 2 cpsas: la compañia, y cuantos cleintes hay en dicha compañia
    //ahcer join ya que necesitamos unir dos entidades relacionadas
    //los agrupamos de mayor a menor
    @Query("SELECT t.compania, COUNT(c) FROM Cliente c JOIN c.telefonos t GROUP BY t.compania ORDER BY COUNT(c) DESC")
    public List<Object[]> findCompaniaConMasClientes();
    //cuando el where es un grupo se convierte en

    //HAVING : filtro que itera cada entidad de un grupo

    //el itreable fucniona para usar for each e iterator, coleccion de objetos
    //lista es un subitnrefaz de collection que extiende de itreable, reperesenta un coleccion ordenada de elemntos
    //lsita tieen acceso indezado (posicion especifica), modificar la lsta
    Iterable<Cliente> findAll();
    
    
    //preguntar
    //@Query("SELECT c FROM Cliente c JOIN c.cuentas cu WHERE TYPE(cu) = CuentaEmpresarial AND cu.nombreEmpresa = ?1")
    
    //@Query("SELECT c FROM Cliente c JOIN c.telefonos t WHERE t.compania = ?1")
    //List<Cliente> buscarClientesPorCompania(String nombreEmpresa);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM cuenta_cliente WHERE nif_cliente = ?1")
    public int eliminarRelacionesCuentas(String nif);
	

    @Query("""
    		SELECT COUNT(c) FROM Cliente c
    		""")
    int contarClientes();
}
