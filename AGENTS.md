# GymBook

GymBook es un proyecto de portfolio derivado de un trabajo de DAW. Prioriza un recorrido de demostración breve, el diseño responsive y decisiones fáciles de explicar en una entrevista. Consulta [DESIGN.md](DESIGN.md) para conocer el estado del proyecto y las siguientes fases.

## Alcance actual

- Trabaja en `frontend/` para la interfaz de consulta. La biblioteca, el detalle por días y el catálogo son las tres vistas acordadas.
- Conserva las páginas académicas en `src/main/resources/static/` durante la transición. Mantén compatible la API que consumen.
- Reutiliza el monolito Java 21 y Spring Boot, su arquitectura por capas y H2 con datos de ejemplo. Limita los cambios de API a necesidades verificadas y añade pruebas del comportamiento afectado.
- Deja para otra fase la edición local, la preparación de una instancia pública y la retirada del frontend académico. Mantén la API en local.
- Quedan fuera del alcance los cambios de modelo, las cuentas, el seguimiento de entrenamientos, las estadísticas, las funciones comerciales y la infraestructura distribuida.

## Convenciones

- Consume `/api/v1` mediante el cliente tipado de `frontend/src/api.ts`. Usa consultas por rutina para los días. Obtén filtros y contenido del servidor y contempla valores opcionales.
- Muestra los datos como texto de React. Trata los estados de carga, error y vacío. Conserva etiquetas accesibles, foco visible y uso por teclado.
- Mantén los componentes compartidos pequeños. Prefiere estado local y filtros en memoria para el catálogo actual. Mantén las dependencias de npm y su archivo de bloqueo dentro de `frontend/`.

## Comprobaciones

1. Ejecuta `./mvnw test` desde la raíz cuando cambie el backend. La prueba de integración de días usa MockMvc y H2.
2. En `frontend/`, usa `npm ci` y `npm run build` para comprobar los tipos y la compilación.
3. Sigue el arranque de [DESIGN.md](DESIGN.md). Verifica escritura rápida en el buscador, filtros combinados, selección de día, vuelta a la biblioteca, recarga de enlaces directos y recuperación tras un fallo de la API. Revisa escritorio y móvil con datos reales.
4. Actualiza las decisiones y comprobaciones en `DESIGN.md` cuando cambie el alcance. Distingue las pruebas ejecutadas de las pendientes.
