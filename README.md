# GymBook

Aplicación web full-stack para gestionar deportistas, rutinas de entrenamiento, días de rutina, ejercicios y grupos musculares.

Proyecto académico desarrollado como trabajo final del primer curso de Desarrollo de Aplicaciones Web (DAW). Integra una API REST creada con Java y Spring Boot y un frontend desarrollado con HTML, CSS y JavaScript.

![Página principal de GymBook](assets/screenshots/inicio.png)

## Funcionalidades

- Gestión CRUD de deportistas, rutinas, días de entrenamiento, ejercicios y grupos musculares.
- Creación de rutinas divididas en diferentes días.
- Asignación de ejercicios a días de entrenamiento.
- Asociación de ejercicios con uno o varios grupos musculares.
- Interfaz web conectada a la API mediante Fetch API.
- Carga automática de datos de ejemplo al iniciar la aplicación.
- Consola H2 para consultar la base de datos durante la ejecución.

## Capturas

### Gestión de rutinas

![Detalle de una rutina](assets/screenshots/rutina.png)

### Catálogo de ejercicios

![Catálogo de ejercicios](assets/screenshots/ejercicios.png)

## Tecnologías

### Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Maven

### Frontend

- HTML5
- CSS3
- JavaScript
- Fetch API
- Módulos JavaScript

### Pruebas y documentación

- JUnit 5
- Mockito
- JavaDoc
- Diagrama UML

## Arquitectura

La aplicación sigue una arquitectura por capas:

```text
Frontend HTML, CSS y JavaScript
             ↓
          Fetch API
             ↓
          Controller
             ↓
           Service
             ↓
         Repository
             ↓
       Base de datos H2
```

Los controladores exponen los endpoints REST, los servicios contienen la lógica de negocio y los repositorios gestionan la persistencia mediante Spring Data JPA.

## Modelo de datos

La aplicación contiene cinco entidades principales:

- `Deportista`
- `Rutina`
- `DiaRutina`
- `Ejercicio`
- `GrupoMuscular`

Una rutina puede estar asociada a un deportista y se divide en distintos días de entrenamiento. Cada día puede contener varios ejercicios y cada ejercicio puede trabajar varios grupos musculares.

![Diagrama UML de GymBook](assets/uml/diagramaClasesGymbook.png)

## Ejecución local

### Requisitos

- Java 21
- Navegador web
- Conexión a internet durante la primera ejecución para descargar las dependencias

No es necesario instalar Maven globalmente, ya que el repositorio incluye Maven Wrapper.

### Linux y macOS

```bash
git clone https://github.com/jcldotdev/gymbook.git
cd gymbook
./mvnw spring-boot:run
```

### Windows

```powershell
git clone https://github.com/jcldotdev/gymbook.git
cd gymbook
.\mvnw.cmd spring-boot:run
```

Una vez iniciada la aplicación, se puede acceder desde:

```text
http://localhost:8080
```

## API REST

La ruta base de la API es:

```text
/api/v1
```

Recursos principales:

```text
/api/v1/deportistas
/api/v1/rutinas
/api/v1/dias-rutina
/api/v1/ejercicios
/api/v1/grupos-musculares
```

La API permite consultar, crear, actualizar y eliminar los principales recursos de la aplicación.

## Base de datos H2

GymBook utiliza una base de datos H2 en memoria. Los datos se reinician cada vez que se vuelve a iniciar la aplicación.

Con el servidor en ejecución, la consola está disponible en:

```text
http://localhost:8080/h2-console
```

Datos de conexión:

```text
JDBC URL: jdbc:h2:mem:gymbookdb
User Name: sa
Password:
```

La contraseña debe dejarse vacía.

## Pruebas

Para ejecutar la suite de pruebas:

```bash
./mvnw test
```

Resultado comprobado:

```text
Tests run: 45
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```