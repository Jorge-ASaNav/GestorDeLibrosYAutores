Gestor de Libros - API REST con Spring Boot

Proyecto backend desarrollado con **Spring Boot 3.5.6**, que implementa una API REST para la gestión de autores y libros.  
Incluye **persistencia en MySQL**, **validaciones**, **manejo global de excepciones**, **documentación interactiva con Swagger UI** y **Pruebas Unitarias con JUnit y Mockito**

-CARACTERISTICAS ESPECIALES

-CRUD completo para **Autores** y **Libros**

-Uso de **Spring Data JPA** para acceso a base de datos

-**Validaciones** con `@Valid` y `@NotNull`

-**Manejo global de excepciones** con `@ControllerAdvice`

-**Documentación automática con Swagger UI**

-Soporte para **MySQL** y **H2 (memoria)**

-**Pruebas unitarias** con JUnit y Mockito


TECNOLOGÍAS USADAS
| Tecnología | Descripción |
|-------------|--------------|
| Java 17 | Lenguaje principal |
| Spring Boot 3.5.6 | Framework backend |
| Maven | Gestión de dependencias |
| MySQL / H2 | Bases de datos |
| Spring Data JPA | ORM y persistencia |
| Swagger UI | Documentación interactiva |
| JUnit 5 / Mockito | Pruebas unitarias |

-CONFIGURACIÓN DEL PROYECTO
1.- CLONAR EL REPOSITORIO
```bash
git clone https://github.com/<USERNAME_PROPIO>/GestorDeLibros.git
cd GestorDeLibros
```
2.- CONFIGURAR LA BASE DE DATOS EN EL ARCHIVO properties.properties, EN ESTE CASO SE USAN H2 y MYSQL

MYSQL
```
spring.datasource.url=jdbc:mysql://localhost:3306/nombreBD?createDatabaseIfNotExist=true
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
H2
```
spring.datasource.url=jdbc:h2:mem:nombreBD
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
```
3.- EJECUTAR DESDE LA TERMINAL O IDE DE PREFERENCIA (NETBEANS,INTELLIJ,ETC)
```
mvn spring-boot:run
```
LA APLICACIÓN SE EJECUTA POR DEFECTO EN:
```
http://localhost:8080
```

-ENDPOINTS DE LA API

AUTOR
|Método	| Endpoint | Descripción|
|-------|----------|------------|
|GET|	/api-libros/v1/autor	| Lista todos los autores| 
|GET| /api-libros/v1/autor/{id}| Obtiene los datos de un autor por id |
|GET|	/api-libros/v1/autor/buscar?nombre=Nombre|	Busca un autor por nombre|
|POST|	/api-libros/v1/autor |	Agrega un nuevo autor|
|PUT|	/api-libros/v1/autor/{id}	| Actualiza un autor existente|
|DELETE|	/api-libros/v1/autor/{id}|	Elimina un autor|

LIBRO
|Método |	Endpoint |	Descripción|
|-------|----------|-------------|
|GET	| /api-libros/v1/libros/ |Lista todos los libros|
|GET	| /api-libros/v1/libros/{id}| Busca libros por id|
|GET| /api-libros/v1/libros/autor?nombre=Autor|Busca libros de un autor especifico|
|GET| /api-libros/v1/libros/precio?min=PrecioMin&&max=PrecioMax| Busca libros entre rango de precio|
|POST|	/api-libros/v1/libros |	Agrega un nuevo libro|
|PUT	| /api-libros/v1/libros/{id} |	Actualiza un libro existente|
|DELETE	|/api-libros/v1/libros/{id} |	Elimina un libro|


-DOCUMENTACIÓN CON SWAGGER

UNA VEZ QUE EJECUTES LA APLICACIÓN, LA DOCUMENTACIÓN INTERACTIVA ESTARÁ EN:

http://localhost:8080/swagger-ui.html

<img width="1855" height="896" alt="image" src="https://github.com/user-attachments/assets/af52ec9f-65c7-45e8-b789-c040d5570ee8" />

<img width="1855" height="896" alt="image" src="https://github.com/user-attachments/assets/b1e0d7a2-25f2-41b0-b0db-dbb23e48307a" />

-PRUEBAS UNITARIAS

PUEDES REALIZAR LAS PRUEBAS UNITARIAS DE ESTA API CON EL SIGUIENTE COMANDO:
```
mvn test
```
O EJECUTÁNDOLAS DESDE TU IDE DE PREFERENCIA.

-FUTURAS MEJORAS

->Implementación de JWT para autenticación

->Integración con API externa (por ejemplo, Google Books API)

->Despliegue en Render / Railway / AWS

->CI/CD con GitHub Actions

AUTOR

Jorge Alberto Sánchez Nava

Ingeniero en Sistemas Computacionales

