import datos from './demo.json'

const demo = import.meta.env.MODE === 'demo'

export interface Rutina {
  id: number
  nombre: string | null
  objetivo: string | null
  diasSemana: number
  deportista: { nombre: string | null } | null
}

export interface Ejercicio {
  id: number
  nombre: string | null
  descripcion: string | null
  dificultad: string | null
  tipo: string | null
  gruposMusculares: { id: number; nombre: string | null }[]
}

export interface DiaRutina {
  id: number
  nombre: string | null
  ordenDia: number
  descripcion: string | null
  ejercicios: Ejercicio[]
}

async function consultar<T>(ruta: string, signal: AbortSignal): Promise<T> {
  const respuesta = await fetch('/api/v1' + ruta, { signal })
  if (!respuesta.ok) throw respuesta
  return respuesta.json()
}

export async function obtenerRutinas(signal: AbortSignal): Promise<Rutina[]> {
  if (demo) return datos.rutinas
  return consultar<Rutina[]>('/rutinas', signal)
}

export async function obtenerEjercicios(signal: AbortSignal): Promise<Ejercicio[]> {
  if (demo) return datos.ejercicios
  return consultar<Ejercicio[]>('/ejercicios', signal)
}

export async function obtenerDetalle(id: string, signal: AbortSignal): Promise<{
  rutina: Rutina
  dias: DiaRutina[]
}> {
  if (!/^\d+$/.test(id) || !Number.isSafeInteger(Number(id))) {
    throw new Response(null, { status: 404 })
  }
  if (demo) {
    const rutina = datos.rutinas.find(item => item.id === Number(id))
    if (!rutina) throw new Response(null, { status: 404 })
    const dias = datos.dias.filter(dia => dia.rutinaId === rutina.id).map(dia => ({
      ...dia,
      ejercicios: dia.ejercicioIds.map(ejercicioId => {
        const ejercicio = datos.ejercicios.find(item => item.id === ejercicioId)
        if (!ejercicio) throw new Error(`Ejercicio desconocido: ${ejercicioId}`)
        return ejercicio
      }),
    }))
    return { rutina, dias }
  }
  const [rutina, dias] = await Promise.all([
    consultar<Rutina>(`/rutinas/${id}`, signal),
    consultar<DiaRutina[]>(`/dias-rutina?rutinaId=${id}`, signal),
  ])
  return { rutina, dias }
}
