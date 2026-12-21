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

export const obtenerRutinas = (signal: AbortSignal) =>
  consultar<Rutina[]>('/rutinas', signal)

export const obtenerEjercicios = (signal: AbortSignal) =>
  consultar<Ejercicio[]>('/ejercicios', signal)

export async function obtenerDetalle(id: string, signal: AbortSignal) {
  if (!/^\d+$/.test(id) || !Number.isSafeInteger(Number(id))) {
    throw new Response(null, { status: 404 })
  }
  const [rutina, dias] = await Promise.all([
    consultar<Rutina>(`/rutinas/${id}`, signal),
    consultar<DiaRutina[]>(`/dias-rutina?rutinaId=${id}`, signal),
  ])
  return { rutina, dias }
}
