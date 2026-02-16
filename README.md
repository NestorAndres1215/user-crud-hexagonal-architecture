# User CRUD Hexagonal Architecture

## Descripción
Este proyecto es un sistema de gestión de usuarios implementado con **arquitectura hexagonal** usando **Spring Boot** y **MySQL**. Permite crear, listar, así como asignarles **roles** y **estados**.  

La arquitectura hexagonal (también conocida como **Ports and Adapters**) ayuda a separar la lógica de negocio del acceso a datos y de la capa de presentación, facilitando pruebas, mantenimiento y escalabilidad.

## Objetivos
- Implementar un **CRUD completo de usuarios** con roles y estados.  
- Separar claramente la **lógica de negocio**, los **repositorios** y los **controladores** mediante la arquitectura hexagonal.  
- Permitir la integración futura con otros sistemas o interfaces sin modificar la lógica de negocio.  
- Mostrar una implementación profesional de Spring Boot con buenas prácticas de diseño de software.  

## Funcionalidades
- Crear un usuario con rol y estado.  
- Listar todos los usuarios.  
- Obtener usuario por ID (opcional para expandir).  

## Tecnologías utilizadas
- **Java 17**  
- **Spring Boot 3**  
- **Spring Data JPA**  
- **MySQL**  
- **Lombok**  
- **Springdoc OpenAPI / Swagger UI** para documentación de API  
