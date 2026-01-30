package Practica.Biblioteca2.controlador;

import Practica.Biblioteca2.modelo.Cliente;
import Practica.Biblioteca2.modelo.Libro;
import Practica.Biblioteca2.modelo.Prestamo;
import Practica.Biblioteca2.repositorio.ClienteRepositorio;
import Practica.Biblioteca2.repositorio.LibroRepositorio;
import Practica.Biblioteca2.servicio.PrestamoServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/biblioteca")
@CrossOrigin(origins = "http://localhost:4200")
public class PrestamoControlador {
    @Autowired
    PrestamoServicio prestamoServicio;

    @Autowired
    ClienteRepositorio clienteRepositorio;

    @Autowired
    LibroRepositorio libroRepositorio;

    //listar libros
    @GetMapping("/libros")
    public List<Libro> listarLibros(){
        return libroRepositorio.findAll();
    }

    // buscar libro por id
    @GetMapping("/libros/{id}")
    public ResponseEntity<Libro> buscarLibroPorId(@PathVariable Integer id){
        Libro libro = libroRepositorio.findById(id).orElse(null);
        if(libro != null){
            return ResponseEntity.ok(libro);
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    //buscar libro por nombre
    @GetMapping("libros/nombre/{nombre}")
    public ResponseEntity<List<Libro>> buscarLibroPorNombre(@PathVariable String nombre){
        List<Libro> libro = libroRepositorio.findByTituloIgnoreCase(nombre);

        return ResponseEntity.ok(libro);
    }
    //listar prestamos
    @GetMapping("/prestamo/todos") // 👈 Nuevo endpoint
    public List<Prestamo> listarPrestamos() {
        return prestamoServicio.listarPrestamos(); // O usa el servicio si tienes un método listar()
    }

    //listar clientes
    @GetMapping("/cliente/todos")
    public List<Cliente> listaClientes(){
        return clienteRepositorio.findAll();
    }

    //buscar cliente por dni
    @GetMapping("/cliente/dni/{dni}")
    public ResponseEntity<Object> buscarClientePorDni(@PathVariable Integer dni) {
        Cliente cliente = clienteRepositorio.findByDni(dni);

        if(cliente != null){
            return ResponseEntity.ok(cliente);
        }else  {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("no existe el cliente");
        }
    }

    // realizar prestamo
    @PostMapping("/prestamo")
    public String realizarPrestamo(@RequestBody PrestamoDTO prestamoDTO){
        System.out.println("--------------------------------");
        System.out.println("DATOS RECIBIDOS EN EL CONTROLADOR:");
        System.out.println("ID Cliente: " + prestamoDTO.getIdCliente());
        System.out.println("Lista Libros: " + prestamoDTO.getListaLibros());
        System.out.println("--------------------------------");
        return prestamoServicio.crearPrestamo(prestamoDTO.getIdCliente(),prestamoDTO.getListaLibros());
    }

    // realizar devolucion
    @PutMapping("/devolucion/{idPrestamo}")
    public String realizarDevolucion(@PathVariable Integer idPrestamo){

        return prestamoServicio.hacerDevolucion(idPrestamo) ;
    }

    // agendar cliente
    @PostMapping("/cliente")
    public ResponseEntity<String> cliente(@Valid @RequestBody Cliente cliente){

        if (clienteRepositorio.existsByDni(cliente.getDni())){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: cliente ya existe");
        }

        clienteRepositorio.save(cliente);
        return new ResponseEntity<>("Cliente creado con exito", HttpStatus.CREATED);
    }


    // guardar un libro
    @PostMapping("/libro")
    public ResponseEntity<Libro> guardarLibro(@Valid @RequestBody Libro libro){
        Libro guardarLibro = libroRepositorio.save(libro);
        return new ResponseEntity<>(guardarLibro, HttpStatus.CREATED);
    }
    // actualizar libro
    @PutMapping("/libro/{id}")
    public ResponseEntity<String> actualziarLibro(@Valid @PathVariable Integer id, @RequestBody Libro libro){
        Libro l = libroRepositorio.findById(id).orElse(null);
        if (l != null){
            l.setTitulo(libro.getTitulo());
            l.setCopias(libro.getCopias());
            l.setAutor(libro.getAutor());

            libroRepositorio.save(l);

            return ResponseEntity.ok("Libro actualizado con exito");
        }else  {
            return ResponseEntity.notFound().build();
        }
    }

    // borrar un libro
    @DeleteMapping("/libro/{id}")
    public String eliminarLibro(@PathVariable Integer id) {
        libroRepositorio.deleteById(id);
        return "Libro eliminado correctamente";
    }



}
