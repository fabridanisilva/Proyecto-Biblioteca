package Practica.Biblioteca2.controlador;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;


@Data
@AllArgsConstructor
public class PrestamoDTO {


    Integer idCliente;
    List<Integer> listaLibros;

}
