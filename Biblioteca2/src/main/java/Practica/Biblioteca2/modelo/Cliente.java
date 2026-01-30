package Practica.Biblioteca2.modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2,max = 50,message = "el nombre debe tener entre 2 y 50 caracteres")
    private String nombre;

    @NotNull(message = "Debes agregar el dni")
    @Column(unique = true)
    private Integer dni;

    @OneToMany(mappedBy = "cliente")
    @JsonIgnore
    private List<Prestamo> listaPrestamos;
}
