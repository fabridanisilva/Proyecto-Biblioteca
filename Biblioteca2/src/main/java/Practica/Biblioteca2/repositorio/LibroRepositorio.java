package Practica.Biblioteca2.repositorio;

import Practica.Biblioteca2.modelo.Libro;
import jakarta.validation.constraints.Max;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepositorio extends JpaRepository<Libro,Integer> {

    List<Libro> findByTituloIgnoreCase(String titulo);
}
