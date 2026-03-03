package com.example.demo.modelos;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.experimental.SuperBuilder;

@Entity
@Inheritance(strategy = InheritanceType.JOINED) // Cada subclase tendrá su propia tabla
@NoArgsConstructor //si usas no args, no puedes usar un non null
@AllArgsConstructor
@Data
@SuperBuilder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public abstract class Cuenta {

    //@NonNull
    @EqualsAndHashCode.Include
    @Id
    private String numeroCuenta;

    protected double saldo;

    
    //la relacion muchos a muchos no se puede representar direcatemente, se ahce uan tabla itnermedia
    @ManyToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JoinTable(
        name = "cuenta_cliente",               // Nombre de la tabla intermedia
        joinColumns = @JoinColumn(name = "numero_cuenta"), // Columna que hace referencia a Cuenta
        inverseJoinColumns = @JoinColumn(name = "nif_cliente") // Columna que hace referencia a Cliente
    )
    private List<Cliente> titulares;

    public abstract void retirar(double cantidad) throws Exception;

    public abstract void transferir(Cuenta destino, double cantidad) throws Exception;

    public void ingresar(double cantidad) {
        this.saldo += cantidad;
    }
    
    //no puedes borrar meintras haya integridad en las entidades 
    //la unica forma de borarr una entidad es quitando las relaciones de integridad

    public double totalAvalTitulares() {
        return titulares.stream().mapToDouble(Cliente::getValorAval).sum();
    }
    
    //crear constructor cuenta diceindo hola soy un constructor
}
