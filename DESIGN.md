# GymBook · Diseño y estado

La versión de portfolio permite explorar rutinas y consultar ejercicios con datos reales de Spring. El recorrido recomendado empieza en **Torso/Pierna**, pasa al **Día 2**, abre la descripción de un ejercicio y termina en el catálogo, donde se pueden combinar filtros.

## Arranque local

La guía de instalación, previsualización y compilación está en [README.md](README.md).

Se ha comprobado con Java 21 y Node.js 24.22.3. Arranca Spring desde la raíz del repositorio.

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.address=127.0.0.1 --spring.h2.console.enabled=false --spring.jpa.show-sql=false"
```

En otra terminal, desde la raíz, instala las dependencias con el archivo de bloqueo y arranca Vite.

```bash
cd frontend
npm ci
npm run dev
```

Abre [GymBook en Vite](http://127.0.0.1:5173/). Spring conserva la [interfaz académica](http://127.0.0.1:8080/). El proxy de Vite reenvía `/api` al puerto 8080 en la misma máquina. Para previsualizar la compilación con Spring en marcha, ejecuta `npm run build` y después `npm run preview -- --host 127.0.0.1` en `frontend/`.

## Vistas implementadas

| Ruta | Interacción | Escritorio | Móvil |
| --- | --- | --- | --- |
| `/` | Busca por nombre, objetivo o autor. Filtra por días y alterna tarjetas y lista. La URL conserva estos controles al volver del detalle. | [Biblioteca](assets/screenshots/portfolio/biblioteca.png) | [Biblioteca](assets/screenshots/portfolio/biblioteca-movil.png) |
| `/rutinas/:id` | Selecciona un día para consultar sus ejercicios y desplegar sus descripciones. | [Detalle](assets/screenshots/portfolio/detalle.png) | [Detalle](assets/screenshots/portfolio/detalle-movil.png) |
| `/ejercicios` | Busca por nombre y combina grupo muscular, tipo y dificultad. | [Catálogo](assets/screenshots/portfolio/catalogo.png) | [Catálogo](assets/screenshots/portfolio/catalogo-movil.png) |

## Decisiones técnicas

- **Separación gradual.** React, TypeScript estricto, React Router y Tailwind CSS viven en `frontend/`. La compilación de Vite genera `frontend/dist/`. La versión académica conserva su ciclo Maven. Las dos interfaces comparten las mismas entidades, servicios y datos.
- **Datos de consulta.** El cliente tipado usa Fetch con rutas relativas. El detalle solicita en paralelo `GET /api/v1/rutinas/{id}` y `GET /api/v1/dias-rutina?rutinaId={id}`. El segundo reutiliza `findByRutinaIdOrderByOrdenDiaAsc`. Devuelve una lista vacía si faltan días. La consulta de la rutina permite distinguir un ID inexistente. Omitir el parámetro conserva el listado global que requiere el cliente académico.
- **Estado.** La biblioteca y el catálogo filtran en memoria las colecciones devueltas por la API. Este volumen permite responder a cada pulsación sin peticiones adicionales. La consulta compartida gestiona cancelación al navegar, carga, error y reintento. Los textos se renderizan con React. Los campos del deportista que se presentan se limitan al alias.
- **Modelo.** Una rutina tiene autor opcional y días ordenados. Los días comparten ejercicios y los ejercicios comparten grupos musculares. H2 se reinicia al arrancar y el cargador repone los ejemplos. Las tarjetas usan `diasSemana` y el detalle cuenta los días recibidos. Ambos valores pueden divergir si se crea una rutina desde la interfaz académica.
- **Alcance.** La nueva interfaz solo hace lecturas. El servidor local conserva las operaciones de escritura originales. La edición en React queda para otra fase.

## Demo estática

El modo `demo` de Vite permite publicar el recorrido de consulta en GitHub Pages manteniendo Spring y la gestión académica en local. Los componentes, el diseño y los filtros se comparten entre los dos modos.

- **Datos.** El exportador de Node consulta una instancia local de Spring recién iniciada. Selecciona los campos que consume React, omite correos y valida la frecuencia y las referencias antes de escribir `frontend/src/demo.json`. Cada día enlaza sus ejercicios con el catálogo mediante una lista ordenada de IDs. El cliente tipado reconstruye las relaciones en memoria durante la consulta. La copia se incorpora a la compilación estática.
- **Navegación.** En desarrollo conectado, `BrowserRouter` conserva las rutas de la tabla anterior. En Pages, `HashRouter` resuelve las mismas rutas tras `/gymbook/#`. El servidor estático solo necesita servir el índice y los recursos. Vite aplica la base `/gymbook/` y las imágenes de React usan `import.meta.env.BASE_URL`.
- **Distribución.** El [workflow manual](.github/workflows/pages.yml) compila con Node.js 24 y sube únicamente `frontend/dist/`. La exportación es un paso local separado para poder revisar los datos antes de publicarlos. El [README](README.md) explica cómo regenerarlos y previsualizar cada modo.

## Dirección visual

Superficies carbón (`#101011`, `#1b1b1e`), texto claro y naranja (`#ff602b`) para la selección y las acciones. Anton inclinado identifica los titulares y la marca. Inter se usa en los controles y la lectura. Las fuentes se sirven localmente. La cuadrícula pasa de tres columnas a una. En móvil el selector de días precede al contenido y los atributos de los ejercicios aparecen debajo del nombre.

El banner de la biblioteca presenta el símbolo naranja junto al encabezado GYMBOOK en Anton, con «Biblioteca de rutinas» como subtítulo en Inter. La fotografía y las franjas existentes se conservan.

Las portadas son ilustrativas y se eligen por palabras del título en `rutinas.ts`. Los datos de entrenamiento proceden de la API. Las imágenes se generaron con la herramienta integrada ImageGen y se exportaron a WebP en [frontend/public/images](frontend/public/images/). Las instrucciones visuales de las tres generaciones fueron las siguientes.

- Panorámica deportiva monocroma con un atleta de perfil descansando en un gimnasio industrial, luz lateral, espacio oscuro a la izquierda y sin texto.
- Plancha de seis fotografías en blanco y negro, dos columnas por tres filas, con sentadilla, cuerdas, movilidad, mancuernas, peso muerto y carrera.
- Segunda plancha con el mismo formato y luz de contraste, con press de banca, bicicleta, dominada, zancada, magnesio y estiramiento.

## Verificación de la demo

- Se ejecutaron `npm ci` con la caché local, `npm run build`, `npm run build:demo` y `npm run preview:demo`. Maven completó las 48 pruebas con Mockito como agente.
- Con Spring activo se verificaron los filtros, el detalle y el reintento tras un 503 simulado. Después se apagó Spring y se sirvió la compilación estática bajo `/gymbook/` sin reglas de redirección. Chrome comprobó las 31 rutinas y sus 97 días, el catálogo de 50 ejercicios, los filtros y la navegación a 1440 y 390 píxeles. La demo realizó cero peticiones a la API.
- A 320 píxeles se abrieron en pestañas nuevas y se recargaron la biblioteca, la lista filtrada, el detalle y el catálogo. Las comprobaciones con Playwright fueron locales. El workflow se revisó en local y queda pendiente su primera ejecución en GitHub.

## Verificación anterior de la interfaz conectada

- Compilación de TypeScript y Vite completada. La prueba local de la compilación utilizó el proxy y la API real con 31 rutinas y 50 ejercicios.
- 48 pruebas de Maven superadas. Se añadieron tres pruebas de integración del filtro, el orden, la lista vacía y la compatibilidad con el listado global. En el entorno de verificación fue necesario cargar Mockito como agente de Java por la restricción de autoacoplamiento de la JVM. Se usó `./mvnw -o -B -DargLine=-javaagent:$HOME/.m2/repository/org/mockito/mockito-core/5.20.0/mockito-core-5.20.0.jar -Dspring.jpa.show-sql=false test` con las dependencias ya descargadas.
- Chrome con Playwright verificó la navegación, escritura rápida, filtros, teclado, recarga, ausencia de resultados, un 404 real y la recuperación tras un 503 simulado en el navegador. Se comprobaron anchos de 320 a 1440 píxeles y se abrieron los 31 detalles a 320 píxeles. Las capturas son de ventanas de 1440 × 1000 y 390 × 844. Estas comprobaciones de navegador se ejecutaron fuera de la suite del repositorio.

## Mejoras pendientes

1. **Edición local.** Acotar los formularios a rutinas, días y selección de ejercicios. Validar entradas en el servidor, comprobar todos los IDs y guardar las relaciones en una transacción. Derivar el número de días en el servidor. Devolver un conflicto comprensible al borrar un elemento en uso.
2. **Publicación.** Cuando se autorice, seleccionar GitHub Actions como origen de Pages, ejecutar el workflow manual y verificar los enlaces en la URL pública. El backend y la interfaz académica se mantienen en local.
3. **Pruebas.** Incorporar una prueba de navegador reproducible y valorar CI sencilla. La migración completa de las 21 pantallas, una base de datos externa, la autenticación y los microservicios quedan fuera del objetivo de portfolio.
