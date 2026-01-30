package Practica.Biblioteca2.servicio;

import Practica.Biblioteca2.modelo.Cliente;
import Practica.Biblioteca2.modelo.Libro;
import Practica.Biblioteca2.modelo.Prestamo;
import Practica.Biblioteca2.repositorio.ClienteRepositorio;
import Practica.Biblioteca2.repositorio.LibroRepositorio;
import Practica.Biblioteca2.repositorio.PrestamoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class PrestamoServicio implements IPrestamoServicio{
    @Autowired
    PrestamoRepositorio prestamoRepositorio;

    @Autowired
    ClienteRepositorio clienteRepositorio;

    @Autowired
    LibroRepositorio libroRepositorio;

    @Override
    public String crearPrestamo(Integer idCliente, List<Integer> listaLibros) {

        Cliente cliente = clienteRepositorio.findById(idCliente).orElse(null);


        if (cliente==null){
            return "no se encuetra el cliente";
        }

        List<Libro> listaLibro = new ArrayList<>();
        Prestamo prestamo = new Prestamo();

        for (Integer i : listaLibros){
            Libro libro = libroRepositorio.findById(i).orElse(null);
            if (libro!=null && libro.getCopias()>0){
                listaLibro.add(libro);
                libro.setCopias(libro.getCopias()-1);
                libroRepositorio.save(libro);
            }else {
                return "el libro con id: " + i + " no existe o no hay copias";
            }
        }
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setCliente(cliente);
        prestamo.setListaLibros(listaLibro);
        prestamo.setFechaDevolucion(null);
        prestamoRepositorio.save(prestamo);

        return "Prestamo aprobado";
    }

    @Override
    public String hacerDevolucion(Integer idPrestamo) {
        Prestamo prestamo = prestamoRepositorio.findById(idPrestamo).orElse(null);

        if (prestamo==null){
            return "no se encontro el prestamo";
        }

        if (prestamo.getFechaDevolucion()!=null){
            return "este o estos libros ya fueron devueltos";
        }
        prestamo.setFechaDevolucion(LocalDate.now());

        long diasPrestamo = ChronoUnit.DAYS.between(prestamo.getFechaPrestamo(),prestamo.getFechaDevolucion());



        // 4. Lógica de la Multa
        double multa = 0;
        int diasGratis = 7;
        double precioPorDia = 50.0;
        String mensaje = "Libro devuelto a tiempo. ¡Gracias!";

        if (diasPrestamo > diasGratis) {
            long diasRetraso = diasPrestamo - diasGratis;
            multa = diasRetraso * precioPorDia;
            mensaje = "Libro devuelto con " + diasRetraso + " días de retraso. Multa a pagar: $" + multa;
        }

        for (Libro libro: prestamo.getListaLibros()){
            libro.setCopias(libro.getCopias()+1);
            libroRepositorio.save(libro);
        }

        prestamoRepositorio.save(prestamo);

        return mensaje;
    }

    @Override
    public List<Prestamo> listarPrestamos() {
        return prestamoRepositorio.findAll();
    }
}
