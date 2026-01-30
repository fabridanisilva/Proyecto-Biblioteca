package Practica.Biblioteca2.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // 👈 Esto le dice a Spring: "Escucha a TODOS los controladores"
public class ManejadorGlobalExcepciones {

    // 1. Atrapamos errores de Validación (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidaciones(MethodArgumentNotValidException ex) {

        Map<String, String> errores = new HashMap<>();

        // Recorremos todos los errores que encontró @Valid (pueden ser varios)
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errores.put(error.getField(), error.getDefaultMessage());
        });

        // Devolvemos un 400 Bad Request con el mapa limpio de errores
        return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST);
    }

    // 2. (Opcional) Atrapamos cualquier otro error inesperado (NullPointer, Base de datos caída, etc)
    /* @ExceptionHandler(Exception.class)
    public ResponseEntity<String> manejarErroresGenerales(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Ocurrió un error interno: " + ex.getMessage());
    }
    */
}