package Practica.Biblioteca2.repositorio;

import Practica.Biblioteca2.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepositorio extends JpaRepository<Cliente,Integer> {
    boolean existsByDni(Integer dni);

    Cliente findByDni(Integer dni);
}
