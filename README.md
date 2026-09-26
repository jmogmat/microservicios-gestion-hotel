# 📌 gestion-hotel

Sistema de microservicios para la gestión de reservas y comentarios de hoteles. Permite registrar usuarios, administrar hoteles y habitaciones, realizar reservas y dejar comentarios con puntuaciones, todo ello a través de una API Gateway que centraliza las peticiones. Los servicios se descubren mediante un servidor Eureka.
Proyecto realizado para el modulo de Acceso a datos mientras cursaba el ciclo superior de Desarrollo de aplicaciones multiplataforma (DAM).
Para este proyecto no hemos usado control de versiones por temas practicos, rectificaciones constantes y acelerar el aprendizaje.

---

## 🛠 Tecnologías

| Herramienta          | Versión    |
|----------------------|------------|
| Java                 | 17         |
| Spring Boot          | 3.3.5      |
| Spring Cloud         | 2023.0.3   |
| Spring Cloud Gateway |            |
| Netflix Eureka       |            |
| GraphQL (Spring)     |            |
| MongoDB              |            |
| H2 / MySQL           |            |

---

## 🧱 Infraestructura

### 🔍 Servidor Eureka
- **URL:** `http://localhost:8500`
- **Función:** Registro y descubrimiento de microservicios.  
  Los servicios `usuarios`, `reservas` y `comentarios` se registran al iniciar.  
  El Gateway no se registra (por especificación).

### 🚪 API Gateway
- **URL base:** `http://localhost:8080`
- **Función:** Punto de entrada único al sistema. Enruta las peticiones a los microservicios correspondientes según la ruta. Usa `StripPrefix=1` para eliminar el prefijo antes de reenviar.

---

## 🧩 Microservicios

### 👤 Usuarios
Gestión de cuentas de usuario. Todos los endpoints requieren que el cuerpo de la petición incluya los campos adecuados (nombre, contraseña, etc.). Las rutas se acceden a través del gateway: `http://localhost:8080/usuarios/...`.

| Método | Ruta                 | Descripción |
|--------|----------------------|-------------|
| POST   | `/registrar`         | Crear un nuevo usuario. Recibe un objeto `Usuario` en el cuerpo. |
| PUT    | `/registrar`         | Actualizar datos de un usuario existente. Requiere `Usuario` con ID. |
| DELETE | `/eliminar`          | Eliminar un usuario. Requiere `UsuarioDTO` con nombre y contraseña. |
| POST   | `/validar`           | Verificar credenciales. Recibe `UsuarioDTO` y devuelve `Boolean`. |
| GET    | `/info/id/{id}`      | Obtener nombre de usuario por ID. |
| GET    | `/info/nombre/{nombre}` | Obtener ID de usuario por nombre. |
| GET    | `/checkIfExist/{id}` | Comprobar si un usuario existe (por ID). |
| POST   | `/obtener-id`        | Obtener ID de usuario a partir de nombre y contraseña (recibe `UsuarioDTO`). |
| GET    | `/ping`              | Endpoint de prueba de conectividad. |

---

### 🏨 Reservas
Administración de hoteles, habitaciones y reservas. Acceso a través de `http://localhost:8080/reservas/...`. Muchos métodos requieren autenticación mediante un objeto `Login` incluido en la petición.

| Método | Ruta                            | Descripción |
|--------|----------------------------------|-------------|
| POST   | `/habitacion`                   | Crear una habitación. Recibe `CrearHabitacionRequest`. |
| PATCH  | `/habitacion`                   | Actualizar una habitación. Recibe `ActualizarHabitacionRequest`. |
| DELETE | `/habitacion/{id}`              | Eliminar una habitación por ID. Requiere login en el cuerpo. |
| POST   | `/hotel`                        | Crear un hotel. Recibe `CrearHotelRequest`. |
| PATCH  | `/hotel`                        | Actualizar un hotel. Recibe `ActualizarHotelRequest`. |
| DELETE | `/hotel/{id}`                   | Eliminar un hotel por ID. Requiere login. |
| POST   | `/hotel/id/{nombre}`            | Obtener ID de un hotel a partir de su nombre, con login. |
| POST   | `/hotel/nombre/{id}`            | Obtener nombre de hotel a partir de su ID, con login. |
| POST   | `` (raíz)                       | Crear una reserva. Recibe `CrearReservaRequest`. |
| PATCH  | `` (raíz)                       | Cambiar estado de una reserva. Recibe `CambiarEstadoReservaRequest`. |
| GET    | `` (raíz)                       | Listar reservas de un usuario (requiere login en el cuerpo). |
| GET    | `/{estado}`                     | Listar reservas según un estado (ej. "activa", "cancelada"). |
| GET    | `/check/{idUsuario}/{idHotel}/{idReserva}` | Verificar si una combinación de usuario, hotel y reserva existe. |
| POST   | `/hotel/id-num/{nombre}`        | Obtener ID numérico de un hotel dado su nombre. |
| GET    | `/ping`                         | Endpoint de prueba de conectividad. |

---

### 💬 Comentarios (GraphQL)
Servicio encargado de gestionar los comentarios y puntuaciones. Utiliza **GraphQL** en lugar de REST.  
Se accede a través del Gateway en: `http://localhost:8080/comentarios/graphql`.

#### 🔁 Mutaciones

| Mutación | Argumentos | Descripción |
|----------|------------|-------------|
| `crearComentario` | `nombreUsuario`, `contrasena`, `nombreHotel`, `reservaId`, `puntuacion`, `comentario` | Crea un comentario asociado a una reserva de un hotel, verificando que la reserva pertenezca al usuario y al hotel. |
| `eliminarComentarios` | *(ninguno)* | Elimina todos los comentarios del sistema. |
| `eliminarComentarioDeUsuario` | `nombreUsuario`, `contrasena`, `comentarioId` | Elimina un comentario específico de un usuario identificado por su comentario. |

#### 🔍 Consultas

| Query | Argumentos | Descripción |
|-------|------------|-------------|
| `listarComentariosHotel` | `nombreUsuario`, `contrasena`, `nombreHotel` | Lista todos los comentarios de un hotel. |
| `listarComentariosUsuario` | `nombreUsuario`, `contrasena` | Lista todos los comentarios hechos por un usuario. |
| `mostrarComentarioUsuarioReserva` | `nombreUsuario`, `contrasena`, `reservaId` | Muestra el comentario de un usuario en una reserva específica. |
| `puntuacionMediaHotel` | `nombreUsuario`, `contrasena`, `nombreHotel` | Calcula la puntuación media de un hotel. |
| `puntuacionesMediasUsuario` | `nombreUsuario`, `contrasena` | Calcula la puntuación media de todos los comentarios de un usuario. |

---

## 🧪 Comprobación rápida

```bash
# Eureka
curl http://localhost:8500

# Gateway + Usuarios
curl http://localhost:8080/usuarios/ping

# GraphQL (Comentarios)
curl -X POST http://localhost:8080/comentarios/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"{ __typename }"}'
