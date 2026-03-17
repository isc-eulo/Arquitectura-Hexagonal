# 🗺️ Mapa del Camino del Dato (Request Flow)

Este documento describe el recorrido de la información en una Arquitectura Hexagonal, desde la interacción del usuario hasta la persistencia o el consumo de servicios externos.

---

### 1. Entrada (The External World)
* **Paquete:** `adapter.in.web` (o `infrastructure.adapters.input.rest`)
* **Componente:** `PostController`
* **Acción:** Recibe el JSON (DTO). Su única misión es validar que el formato sea correcto y llamar al "caso de uso".

### 2. El Puente de Entrada (The Gate)
* **Paquete:** `application.port.in`
* **Componente:** `CreatePostUseCase` (Interfaz)
* **Acción:** Define el contrato. El controlador no sabe quién ejecuta la lógica, solo sabe que alguien cumple esta interfaz.

### 3. El Cerebro (The Core)
* **Paquete:** `application.service`
* **Componente:** `PostService`
* **Acción:** Aquí se toman las decisiones de negocio.
    * **Mapeo:** Convierte el DTO de entrada a un **Modelo de Dominio** (`domain.model`).
    * **Lógica:** Revisa reglas de negocio (ej. "¿el usuario tiene permiso?", "validar stock").
    * **Orquestación:** Si necesita datos de otro microservicio o guardar en DB, llama a los **Puertos de Salida**.

### 4. Los Puertos de Salida (The Requirements)
* **Paquete:** `application.port.out`
* **Componentes:**
    * `PostRepository`: Interfaz para persistencia (DB).
    * `ExternalServiceClient`: Interfaz para llamadas a otros Microservicios.
* **Acción:** El servicio define qué necesita del mundo exterior sin importar la tecnología (SQL, NoSQL, REST, etc.).

### 5. Los Adaptadores de Salida (The Real World)
* **Paquete:** `adapter.out.persistence` | `adapter.out.client`
* **Componentes:**
    * **Persistencia:** `PostJpaAdapter` (Convierte Dominio a `PostEntity` y usa Spring Data JPA).
    * **Microservicios:** `UserRestAdapter` (Usa **OpenFeign** o **WebClient** para llamar a otro micro y "recompone" el JSON externo a un objeto de nuestro Dominio).

### 6. El Camino de Regreso (The Response)
* El Adaptador (DB o Micro) devuelve el resultado técnico.
* El Adaptador lo **mapea** de nuevo a un objeto de **Dominio** para que el Service lo procese.
* El `Controller` recibe el resultado final y lo mapea a un **DTO de Respuesta** para el usuario.

---

## 🛠️ Resumen Visual de Capas

| Orden | Capa | Responsabilidad | Depende de... |
| :--- | :--- | :--- | :--- |
| **1** | **Adapter IN** | Comunicación (HTTP/JSON/Events) | Application |
| **2** | **Application** | Casos de Uso y Orquestación | Domain |
| **3** | **Domain** | Reglas de Negocio Puras (Entidades) | **Nadie** (Es el centro) |
| **4** | **Adapter OUT** | Herramientas (DB / APIs Externas) | Domain |

---
*Documentación generada para implementación en Java / Spring Boot.*