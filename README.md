🎫 NoTicketMaster - Backend & API de Gestión de Eventos

Este proyecto es una aplicación web enfocada en la lógica de negocio para la venta de entradas. El objetivo principal fue implementar una arquitectura robusta en Spring Boot, resolviendo problemas comunes como la recursión infinita en JSON y la validación de integridad de datos entre entidades.

🧠 Arquitectura y Decisiones de Backend
1. Modelado de Datos y Entidades (JPA)

Se definieron dos entidades principales con una relación One-to-Many (Un Recinto -> Muchos Eventos):

    Venue (Recinto): Actúa como el contenedor físico. Incluye validaciones de capacidad total.

    Event (Evento): Entidad dependiente que gestiona el precio, la fecha y el contador de tickets vendidos.

2. Implementación del Patrón DTO (Data Transfer Object)

Para evitar exponer las entidades de la base de datos directamente al cliente y prevenir el error de Infinite Recursion (causado por la relación bidireccional), se crearon DTOs específicos usando Java Records:

    EventRequestDTO: Recibe datos planos del frontend. En lugar de recibir un objeto Venue completo, solo recibe el venueId, facilitando el trabajo al cliente.

    EventResponseDTO: Enfocado en el usuario final. Calcula dinámicamente los tickets disponibles (capacidad_maxima−vendidos).

    EventAdminDTO: Incluye métricas detalladas para el panel de administración, permitiendo auditorías de ventas.

    VenueDTO: Expone la información del recinto de forma limpia.

3. Capa de Servicio y Lógica de Negocio

Toda la "inteligencia" de la aplicación reside en el Service. No es un simple pasamanos; aquí se aplican reglas críticas:

    Validación de Capacidad: Antes de persistir un evento, el servicio verifica que la capacidad del evento no supere la capacidad física del Venue asociado.

    Hidratación de Entidades: El servicio traduce los IDs recibidos en los DTOs a objetos gestionados por el EntityManager de JPA.

4. Manejo Global de Excepciones

Se implementó un controlador de consejos (@RestControllerAdvice) para capturar errores de forma centralizada:

    InvalidCapacityException: Lanzada cuando se rompe una regla de negocio.

    ResourceNotFoundException: Lanzada cuando se intenta operar sobre un ID que no existe.

    Esto garantiza que el frontend siempre reciba un JSON con un mensaje de error claro en lugar de un error 500 genérico.

🛠️ Stack Tecnológico

    Java 21 & Spring Boot 3: Uso de Records y nuevas APIs de Jakarta EE.

    Spring Data JPA: Abstracción de la capa de persistencia.

    H2 Database: Base de datos SQL en memoria para portabilidad total.

    JUnit 5 & Mockito: Cobertura de pruebas para asegurar que las validaciones de negocio no fallen ante cambios.

⚙️ Cómo Ejecutar el Proyecto

    Entorno: El proyecto incluye configuración de Dev Containers para VS Code, lo que instala automáticamente Java y Maven.

    Ejecución:
    Bash

    ./mvnw spring-boot:run

    Acceso:

        Dashboard Usuario: http://localhost:8080/index.html

        Panel Admin: http://localhost:8080/admin.html

        Consola H2: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:noticketdb)