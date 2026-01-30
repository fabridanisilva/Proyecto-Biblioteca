import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class LibroService {

  // URL para LISTAR (GET)
  private apiUrl = 'http://localhost:8080/biblioteca/libros';
  // URL para CREAR (POST) - Asegúrate que coincida con tu @PostMapping en Java
  private apiUrlCrear = 'http://localhost:8080/biblioteca/libro';

  constructor(private http: HttpClient) { }

  // Obtener lista
  obtenerLibros(): Observable<any> {
    return this.http.get(this.apiUrl);
  }

  // 👇 NUEVO MÉTODO PARA GUARDAR
  crearLibro(libro: any): Observable<any> {
    // Enviamos una petición POST con los datos del libro
    // { responseType: 'text' } es IMPORTANTE porque tu Java devuelve un String ("Se guardo el libro") y no un JSON.
    return this.http.post(this.apiUrlCrear, libro, { responseType: 'text' });
  }

  eliminarLibro(id: number): Observable<any> {
    // Usamos backticks (comillas inclinadas ` `) para insertar el ID en la URL
    return this.http.delete(`${this.apiUrlCrear}/${id}`, { responseType: 'text' });
  }

  realizarPrestamo(idCliente: number, idLibro: number): Observable<any> {
    
    // Construimos el DTO tal cual lo espera Java
    const prestamoDTO = {
      idCliente: idCliente,
      listaLibros: [idLibro] // Enviamos el libro en una lista de 1 elemento
    };

    // Fíjate que la URL coincida con tu @PostMapping("/prestamo")
    return this.http.post('http://localhost:8080/biblioteca/prestamo', prestamoDTO, { responseType: 'text' });
  }

  // 1. Obtener lista de préstamos
  obtenerPrestamos(): Observable<any> {
    return this.http.get('http://localhost:8080/biblioteca/prestamo/todos');
  }

  // 2. Realizar devolución (PUT)
  devolverPrestamo(idPrestamo: number): Observable<any> {
    return this.http.put(`http://localhost:8080/biblioteca/devolucion/${idPrestamo}`, {}, { responseType: 'text' });
  }
  // obtener lista de clientes
  obtenerClientes(): Observable<any> {
    return this.http.get('http://localhost:8080/biblioteca/cliente/todos');
  }

  // crear cliente
  crearCliente(cliente: any): Observable<any> {
    // Asegúrate de que la URL coincida con tu controlador
    return this.http.post('http://localhost:8080/biblioteca/cliente', cliente,{ responseType: 'text'});
  }
}