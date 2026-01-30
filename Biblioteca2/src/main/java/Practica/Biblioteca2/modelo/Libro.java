package Practica.Biblioteca2.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El titulo no puede estar vacio")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    private String autor;

    @NotNull(message = "Debes ingresar la cantidad de copias")
    @Min(value = 0, message = "La cantidad no debe ser negativo")
    private Integer copias;

    /*
    @NotBlank: Ideal para textos. Rechaza nulos y textos vacíos.

    @Min(0): Ideal para números. Si mandan -1, explota.

    @NotNull: El objeto no puede ser nulo.
     */
}
