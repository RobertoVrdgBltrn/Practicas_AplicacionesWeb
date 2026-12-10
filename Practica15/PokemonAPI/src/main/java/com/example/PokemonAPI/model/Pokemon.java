package com.example.PokemonAPI.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar en blanco o vacío")
    private String nombre;

    @NotBlank(message = "El tipo no puede estar en blanco o vacío")
    private String tipo;

    @NotNull(message = "El nivel es obligatorio")
    @Min(value = 1, message = "El nivel mínimo es 1")
    @Max(value = 100, message = "El nivel máximo es 100")
    private Integer nivel;

    @NotNull(message = "Los puntos de ataque son obligatorios")
    @PositiveOrZero(message = "Los puntos de ataque no pueden ser negativos")
    private Integer ataque;

    @NotNull(message = "Los puntos de defensa son obligatorios")
    @PositiveOrZero(message = "Los puntos de defensa no pueden ser negativos")
    private Integer defensa;

    private String descripcion;

    @URL(message = "La URL de la imagen debe tener un formato de enlace web válido")
    private String imagenUrl;
}

