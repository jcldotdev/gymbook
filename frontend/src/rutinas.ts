import type { Rutina } from './api'
import { normalizar } from './ui'

export function frecuencia(dias: number) {
  return dias === 1 ? '1 día' : `${dias} días`
}

export function tituloRutina(rutina: Rutina) {
  const nombre = rutina.nombre?.trim() || 'Rutina sin nombre'
  const sufijo = ' ' + frecuencia(rutina.diasSemana)
  return nombre.endsWith(sufijo) ? nombre.slice(0, -sufijo.length) : nombre
}

// Las fotos son portadas editoriales. La API solo proporciona texto.
export function fotoRutina(rutina: Rutina) {
  const nombre = normalizar(rutina.nombre ?? '')
  if (nombre.includes('cardio')) return nombre.includes('inicio') ? 'bici' : 'carrera'
  if (nombre.includes('movilidad')) return nombre.includes('general') ? 'movilidad' : 'estiramiento'
  if (/banca|pecho/.test(nombre)) return 'banca'
  if (/gluteo|lower/.test(nombre)) return 'zancada'
  if (/pierna|push pull/.test(nombre)) return 'sentadilla'
  if (/torso|espalda|pull/.test(nombre)) return 'dominada'
  if (/5x5|powerbuilding|pesado/.test(nombre)) return 'peso-muerto'
  if (nombre.includes('fullbody')) return 'cuerdas'
  if (nombre.includes('fuerza')) return 'magnesio'
  return 'mancuernas'
}
