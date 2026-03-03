package com.example.demo.modelos;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor //no suar si se usa nonnull
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Telefono {
	@EqualsAndHashCode.Include
	@Id
    private String numero;
    private String compania;
}
