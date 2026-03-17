UI disponible al ejecutar:

http://localhost:8080/swagger-ui.html

o

/swagger-ui/index.html
5️⃣ Más Javadoc

Cada capa tiene documentación:

Clase	Descripción
StudentController	API REST
StudentService	lógica de negocio
StudentRepositoryAdapter	adaptador hexagonal
StudentRepositoryPort	puerto
Student	dominio
StudentEntity	persistencia
6️⃣ Arquitectura final
domain
   Student

application
   StudentService
   StudentRepositoryPort

infrastructure
   adapter
   repository
   entity
   rest

Flujo:

Controller
 ↓
Service (Use Case)
 ↓
Port
 ↓
Adapter
 ↓
Reactive Repository
 ↓
H2