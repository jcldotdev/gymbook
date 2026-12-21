import { Activity, ChevronDown, Dumbbell, Footprints } from 'lucide-react'
import type { Ejercicio } from './api'

export function Ejercicios({ ejercicios }: { ejercicios: Ejercicio[] }) {
  return (
    <div className="ejercicios">
      {ejercicios.map(ejercicio => {
        const { id, nombre, gruposMusculares, tipo, dificultad, descripcion } = ejercicio
        const Icono = tipo === 'Cardio' ? Activity : tipo === 'Movilidad' ? Footprints : Dumbbell
        return (
          <details key={id}>
            <summary>
              <span className="icono"><Icono size={21} /></span>
              <span className="min-w-0 flex-1">
                <strong className="block font-semibold">{nombre || 'Ejercicio sin nombre'}</strong>
                <span className="text-sm text-muted">
                  {gruposMusculares.map(grupo => grupo.nombre).filter(Boolean).join(' · ')}
                </span>
              </span>
              <span className="atributos"><span>{tipo}</span><span>{dificultad}</span></span>
              <ChevronDown size={18} className="shrink-0 text-muted" />
            </summary>
            <p>{descripcion || 'Sin descripción disponible.'}</p>
          </details>
        )
      })}
    </div>
  )
}
