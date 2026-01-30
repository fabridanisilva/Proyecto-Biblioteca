import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms'; // 👈 1. IMPORTA ESTO
import { LibroService } from './libro.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule], // 👈 2. AGRÉGALO AQUÍ
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  
  libros: any[] = []; 
  prestamos: any[] = [];
  clientes: any[] = [];

  // 3. AGREGA ESTE OBJETO PARA GUARDAR LOS DATOS DEL FORMULARIO 👇
  nuevoLibro = {
    titulo: '',
    autor: '',
    copias: 0
  };

  // Objeto para el formulario de nuevo cliente
  nuevoCliente = {
    nombre: '',
    dni: 0 // Agrega más campos si tu Java los pide (dni, email, etc)
  };
  // Variable para guardar el ID que escribas en el input amarillo
  idClienteInput: number = 0;
  constructor(private libroService: LibroService) {}

  ngOnInit() {
    this.cargarLibros();
    this.cargarPrestamos();
    this.cargarClientes();
  }

  // Mueve la lógica de cargar a una función aparte para poder reusarla
  cargarLibros() {
    this.libroService.obtenerLibros().subscribe(datos => {
      this.libros = datos;
    });
  }

  // 4. EL MÉTODO PARA GUARDAR 👇
  guardarLibro() {
    // 1. Llamamos al servicio
    this.libroService.crearLibro(this.nuevoLibro).subscribe({
      next: (respuesta) => {
        console.log('Éxito:', respuesta);
        
        // 2. Recargamos la lista para ver el libro nuevo
        this.cargarLibros(); 
        
        // 3. Limpiamos el formulario para agregar otro
        this.nuevoLibro = { titulo: '', autor: '', copias: 0 }; 
      },
      error: (error) => {
        console.error('Error al guardar:', error);
      }
    });
  }

  borrarLibro(id: number) {
    if (confirm('¿Estás seguro de que quieres eliminar este libro?')) {
      this.libroService.eliminarLibro(id).subscribe(() => {
        // Cuando termine de borrar, recargamos la lista
        this.cargarLibros();
      });
    }
  }

  prestar(idLibro: number) {
    
    // Validación simple
    if (!this.idClienteInput || this.idClienteInput <= 0) {
      alert("⚠️ Por favor, escribe un ID de Cliente válido en el recuadro amarillo.");
      return;
    }

    if (confirm(`¿Prestar libro ${idLibro} al cliente ${this.idClienteInput}?`)) {
      
      this.libroService.realizarPrestamo(this.idClienteInput, idLibro).subscribe({
        next: (respuesta) => {
          console.log('Respuesta del servidor:', respuesta);
          alert('✅ ' + respuesta); // Muestra el mensaje que devuelve Java
          this.cargarLibros();     // Recarga la tabla para ver que bajó el stock
        },
        error: (err) => {
          console.error('Error al prestar:', err);
          alert('❌ Hubo un error. Revisa la consola de Java.');
        }
      });
    }
  }

  cargarPrestamos() {
    this.libroService.obtenerPrestamos().subscribe(datos => {
      this.prestamos = datos;
    });
  }

  devolver(idPrestamo: number) {
    if(confirm('¿Confirmar devolución de libros?')) {
      this.libroService.devolverPrestamo(idPrestamo).subscribe({
        next: (mensaje) => {
          alert(mensaje);
          // Actualizamos AMBAS tablas (porque el stock cambia y el préstamo se cierra)
          this.cargarLibros();
          this.cargarPrestamos();
        }
      });
    }
  }

  cargarClientes() {
    this.libroService.obtenerClientes().subscribe(datos => {
      this.clientes = datos;
    });
  }

  guardarCliente() {
    this.libroService.crearCliente(this.nuevoCliente).subscribe({
      next: (mensaje) => {
        alert('✅ ' + mensaje);
        
        // ESTO ES CLAVE: Recargamos la lista de clientes
        // para que el nuevo aparezca INMEDIATAMENTE en el desplegable
        this.cargarClientes(); 
        
        // Limpiamos el formulario
        this.nuevoCliente = { nombre: '', dni: 0 };
      },
      error: (e) => alert('Error al guardar cliente')
    });
  }

}