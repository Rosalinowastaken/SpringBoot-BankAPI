package com.example.demo.modelos;

import lombok.EqualsAndHashCode;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor //error aparece si no añade el no args constructor
public class CuentaEmpresarial extends Cuenta {

    private String nombreEmpresa;  
    private String cif;           
    private boolean localPropio;  

    @Override
    public void retirar(double cantidad) throws Exception {
    	//el limite engativo es el doble total de todos los avales juntpos
        double limiteNegativo = -totalAvalTitulares() * 2;
        if (saldo - cantidad >= limiteNegativo) {
            saldo -= cantidad;  
        } else {
            throw new Exception("Excede el límite permitido para cuenta empresarial.");
        }
    }

    @Override
    public void transferir(Cuenta destino, double cantidad) throws Exception {
    	//comision, 9.1 y maximo 6 eruos
        double comision = Math.min(cantidad * 0.001, 6);
        retirar(cantidad + comision);  
        destino.ingresar(cantidad);  
    }
}
