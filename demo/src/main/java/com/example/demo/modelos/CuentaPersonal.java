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
@NoArgsConstructor
public class CuentaPersonal extends Cuenta {

    private boolean tieneTarjetaCredito;

    @Override
    public void retirar(double cantidad) throws Exception {
    	//el limite negativo tiene que ser menor a la mitad de la suma total de loa vales
        double limiteNegativo = -totalAvalTitulares() / 2;
        if (saldo - cantidad >= limiteNegativo) saldo -= cantidad;
        else throw new Exception("Excede el limite permitido para cuenta personal.");
    }

    @Override
    public void transferir(Cuenta destino, double cantidad) throws Exception {
    	//comision de 0.2, maximo 4
        double comision = Math.min(cantidad * 0.002, 4);
        retirar(cantidad + comision);
        destino.ingresar(cantidad);
    }
}
