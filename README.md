# 📚 Sistema de Gestión de Biblioteca (Fullstack)

Este proyecto es una aplicación completa para la administración de una biblioteca, permitiendo gestionar libros, socios y préstamos. Fue desarrollado para poner en práctica una arquitectura robusta separando el Backend (Java) del Frontend (Angular).

## 🚀 Tecnologías Utilizadas

### Backend (Servidor)
* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3
* **Base de Datos:** MySQL (con JPA/Hibernate)
* **Arquitectura:** REST API (Controladores, Servicios, Repositorios, DTOs)

### Frontend (Cliente)
* **Framework:** Angular
* **Estilos:** CSS / Bootstrap
* **Comunicación:** Consumo de API REST mediante HttpClient

## ⚙️ Funcionalidades Principales

* **Gestión de Libros:** CRUD completo (Crear, Leer, Actualizar, Borrar) de libros.
* **Gestión de Socios:** Administración de usuarios de la biblioteca.
* **Sistema de Préstamos:** Lógica de negocio para asignar libros a socios y registrar devoluciones.
* **Validaciones:** Control de stock y disponibilidad de ejemplares.

## 📂 Estructura del Proyecto

El repositorio está dividido en dos módulos principales:
* `/backend`: Código fuente de la API en Java Spring Boot.
* `/frontend`: Código fuente de la interfaz de usuario en Angular.

## 🔧 Instalación y Ejecución

1.  Clonar el repositorio.
2.  Configurar la base de datos MySQL en `application.properties`.
3.  Ejecutar el Backend con Spring Boot.
4.  Instalar dependencias del Frontend (`npm install`) y ejecutar con `ng serve`.

---
*Desarrollado por [Fabricio Daniel Silva] - Desarrollador Backend Java Junior*
