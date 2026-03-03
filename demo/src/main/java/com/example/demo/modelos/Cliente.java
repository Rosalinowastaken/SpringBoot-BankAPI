package com.example.demo.modelos;


import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Singular;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)


//los codigos autogenerados, son los que devuevle en uan base ded atos, asi que en els ervicio nise usa boolean
//cuidao con la minipulicoon de datos
//caudno es autogenerado no suar nonnull y tampoco usar requiredargsconstructor

@Entity
public class Cliente {
	
	@NonNull
	@EqualsAndHashCode.Include
	@Id
	private String nif;
	
	private String nombre;
	
	private double valorAval;
	
	@Singular
	//hacer one to many (cascade all)
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name="FK_NIF")
	private Set<Telefono> telefonos;


}
