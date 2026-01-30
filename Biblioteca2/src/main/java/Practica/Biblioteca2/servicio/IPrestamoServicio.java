package Practica.Biblioteca2.servicio;

import Practica.Biblioteca2.modelo.Cliente;
import Practica.Biblioteca2.modelo.Prestamo;

import java.util.List;

public interface IPrestamoServicio {

    String crearPrestamo(Integer idCliente, List<Integer> listaLibros);

    String hacerDevolucion(Integer idPrestamo);
    List<Prestamo> listarPrestamos();
}
