package Practica.Biblioteca2.repositorio;

import Practica.Biblioteca2.modelo.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamoRepositorio extends JpaRepository<Prestamo,Integer> {
}
