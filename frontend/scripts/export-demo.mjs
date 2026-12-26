import { writeFile } from 'node:fs/promises'

async function consultar(ruta) {
  const respuesta = await fetch('http://127.0.0.1:8080/api/v1' + ruta)
  if (!respuesta.ok) throw new Error(`${ruta} devolvió HTTP ${respuesta.status}`)
  return respuesta.json()
}

const [rutinasApi, ejerciciosApi] = await Promise.all([
  consultar('/rutinas'),
  consultar('/ejercicios'),
])
if (!rutinasApi.length || !ejerciciosApi.length) {
  throw new Error('Arranca Spring con los datos de ejemplo antes de exportar.')
}

// Publicamos solo los campos de consulta, incluido el alias del autor.
const rutinas = rutinasApi.map(({ id, nombre, objetivo, diasSemana, deportista }) => ({
  id, nombre, objetivo, diasSemana,
  deportista: deportista && { nombre: deportista.nombre },
}))
const ejercicios = ejerciciosApi.map(({ id, nombre, descripcion, dificultad, tipo, gruposMusculares }) => ({
  id, nombre, descripcion, dificultad, tipo,
  gruposMusculares: gruposMusculares.map(({ id, nombre }) => ({ id, nombre })),
}))

// Cada día referencia al catálogo en el orden que devuelve Spring.
const ids = new Set(ejercicios.map(ejercicio => ejercicio.id))
const dias = []
for (const rutina of rutinas) {
  const sesiones = await consultar(`/dias-rutina?rutinaId=${rutina.id}`)
  if (sesiones.length !== rutina.diasSemana) {
    throw new Error(`La frecuencia de la rutina ${rutina.id} no coincide con sus días.`)
  }
  for (const dia of sesiones) {
    const ejercicioIds = dia.ejercicios.map(ejercicio => ejercicio.id)
    if (dia.rutina?.id !== rutina.id || ejercicioIds.some(id => !ids.has(id))) {
      throw new Error(`Referencias inconsistentes en el día ${dia.id}.`)
    }
    dias.push({
      id: dia.id,
      rutinaId: rutina.id,
      nombre: dia.nombre,
      ordenDia: dia.ordenDia,
      descripcion: dia.descripcion,
      ejercicioIds,
    })
  }
}

const destino = new URL('../src/demo.json', import.meta.url)
await writeFile(destino, JSON.stringify({ rutinas, ejercicios, dias }, null, 2) + '\n')
console.log(`Exportadas ${rutinas.length} rutinas, ${dias.length} días y ${ejercicios.length} ejercicios.`)
