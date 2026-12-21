# GymBook

GymBook es una aplicación web para explorar rutinas de gimnasio y consultar ejercicios. Nació como proyecto final de 1.º de Desarrollo de Aplicaciones Web (DAW). La entrega original incluía una interfaz en HTML, CSS y JavaScript y una API REST en Java y Spring Boot.

La modernización añade una interfaz responsive en React para el recorrido de consulta. Ambas interfaces usan la misma API. El cliente académico se conserva en [`src/main/resources/static/`](src/main/resources/static/) con sus operaciones de gestión. La interfaz modernizada se ejecuta en local y está orientada a la consulta.

## Qué puedes hacer

- **Biblioteca de rutinas.** Busca por nombre, objetivo o autor, filtra por días y alterna entre tarjetas y lista. Los controles quedan en la URL y se recuperan al volver del detalle.
- **Detalle de una rutina.** Elige un día de entrenamiento y despliega la descripción de sus ejercicios.
- **Catálogo de ejercicios.** Busca por nombre y combina filtros de grupo muscular, tipo y dificultad.

## Capturas

![Biblioteca de rutinas del nuevo GymBook con buscador, filtro por días y tarjetas](assets/screenshots/portfolio/biblioteca.png)

| Detalle de una rutina | Catálogo de ejercicios |
| --- | --- |
| ![Selector de días y ejercicios de Torso/Pierna](assets/screenshots/portfolio/detalle.png) | ![Catálogo con filtros por grupo muscular, tipo y dificultad](assets/screenshots/portfolio/catalogo.png) |

Vistas en móvil — [Biblioteca](assets/screenshots/portfolio/biblioteca-movil.png) · [Detalle](assets/screenshots/portfolio/detalle-movil.png) · [Catálogo](assets/screenshots/portfolio/catalogo-movil.png).

Las fotografías dentro de la interfaz son ilustraciones generadas para GymBook. Los pasos de creación están documentados en [DESIGN.md](DESIGN.md).

## Tecnologías y arquitectura

| Parte | Tecnologías |
| --- | --- |
| Interfaz modernizada | React, TypeScript, React Router, Vite, Tailwind CSS y Fetch |
| Backend | Java 21, Spring Boot, Spring MVC, Spring Data JPA, Hibernate y H2 |
| Interfaz académica | HTML, CSS, JavaScript modular y Fetch |
| Compilación y pruebas | Maven Wrapper, JUnit 5, Mockito y MockMvc |

```text
Interfaz React (Vite) ── proxy /api ─┐
                                    ├─ API REST de Spring Boot (/api/v1)
Interfaz académica ─────────────────┘             │
                               Controlador → Servicio → Repositorio → H2
```

El cliente React consulta solo los recursos de lectura. Para mostrar una rutina pide en paralelo su ficha y sus días ordenados. Los filtros de biblioteca y catálogo operan sobre los datos ya cargados. La API académica conserva las operaciones CRUD de deportistas, rutinas, días de entrenamiento, ejercicios y grupos musculares. H2 se ejecuta en memoria y el servidor carga datos de ejemplo en cada arranque. Consulta el [diagrama de clases](assets/uml/diagramaClasesGymbook.png) y las [decisiones técnicas](DESIGN.md).

## Instalación y ejecución local

Necesitas Git, JDK 21, Node.js 24 con npm y acceso a los registros de dependencias en la primera instalación. Maven Wrapper descarga la versión de Maven definida por el proyecto. Los puertos locales 8080 y 5173 deben estar libres.

```sh
git clone https://github.com/jcldotdev/gymbook.git
cd gymbook
```

### 1. Arranca la API

Desde la raíz, en Linux o macOS, ejecuta:

```sh
./mvnw spring-boot:run "-Dspring-boot.run.arguments=--server.address=127.0.0.1 --spring.h2.console.enabled=false --spring.jpa.show-sql=false"
```

En PowerShell, ejecuta:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.address=127.0.0.1 --spring.h2.console.enabled=false --spring.jpa.show-sql=false"
```

Deja la terminal abierta. La [interfaz académica](http://127.0.0.1:8080/) y la [API de rutinas](http://127.0.0.1:8080/api/v1/rutinas) se sirven en el puerto 8080.

### 2. Arranca la interfaz modernizada

En otra terminal, desde la raíz:

```sh
cd frontend
npm ci
npm run dev -- --strictPort
```

Abre [GymBook](http://127.0.0.1:5173/). Vite reenvía `/api` a Spring Boot en el puerto 8080. Puedes abrir **Torso/Pierna**, elegir un día y desplegar un ejercicio, o pasar al catálogo desde la navegación.

## Pruebas y compilación

Desde la raíz, `./mvnw test` ejecuta la suite del backend y `./mvnw package` ejecuta las pruebas y genera el JAR en `target/`. En Windows usa `.\mvnw.cmd` para ambos comandos. El JAR incluye el cliente académico.

Si la JVM bloquea el autoacoplamiento de Mockito, carga como agente el JAR que Maven descargó para las pruebas. Con el repositorio local de Maven por defecto, en Linux o macOS:

```sh
./mvnw "-DargLine=-javaagent:$HOME/.m2/repository/org/mockito/mockito-core/5.20.0/mockito-core-5.20.0.jar" test
```

Puedes usar el mismo argumento al ejecutar `package`.

En `frontend/`, tras ejecutar `npm ci`, estos comandos comprueban TypeScript, generan `frontend/dist/` y previsualizan la compilación en local.

```sh
npm run build
npm run preview -- --host 127.0.0.1 --strictPort
```

Con Spring Boot en marcha, abre [la previsualización](http://127.0.0.1:4173/).

## Código fuente y archivos locales

El repositorio incluye el código de las dos interfaces, las capturas y el archivo de bloqueo de npm. Los archivos de entorno, configuraciones locales con credenciales, bases de datos en disco, dependencias instaladas y salidas de compilación quedan fuera del repositorio. La guía de arranque limita el backend a localhost y desactiva la consola de H2. La publicación del código en GitHub es independiente de una demo pública, que queda pendiente.
