import { useState } from 'react'
import { BicepsFlexed } from 'lucide-react'
import { Ejercicios } from './Ejercicios'
import { obtenerEjercicios, type Ejercicio } from './api'
import { Buscador, Consulta, Filtro, Mensaje, normalizar, Portada } from './ui'

function opciones(valores: (string | null)[]) {
  return [...new Set(valores.filter((valor): valor is string => !!valor))]
    .sort((a, b) => a.localeCompare(b, 'es'))
}

function Resultados({ ejercicios }: { ejercicios: Ejercicio[] }) {
  const [busqueda, setBusqueda] = useState('')
  const [grupo, setGrupo] = useState('')
  const [tipo, setTipo] = useState('')
  const [dificultad, setDificultad] = useState('')
  const grupos = opciones(ejercicios.flatMap(e => e.gruposMusculares.map(g => g.nombre)))
  const consulta = normalizar(busqueda)
  const visibles = ejercicios.filter(e =>
    normalizar(e.nombre ?? '').includes(consulta)
    && (!grupo || e.gruposMusculares.some(g => g.nombre === grupo))
    && (!tipo || e.tipo === tipo)
    && (!dificultad || e.dificultad === dificultad)
  )

  function limpiar() {
    setBusqueda('')
    setGrupo('')
    setTipo('')
    setDificultad('')
  }

  return (
    <>
      <div className="barra filtros">
        <Buscador texto="Buscar ejercicios…" valor={busqueda} cambiar={setBusqueda} />
        <Filtro titulo="Grupo muscular" valor={grupo} icono={BicepsFlexed} opciones={grupos} cambiar={setGrupo} />
        <Filtro titulo="Tipo" valor={tipo} opciones={opciones(ejercicios.map(e => e.tipo))} cambiar={setTipo} />
        <Filtro titulo="Dificultad" valor={dificultad}
          opciones={opciones(ejercicios.map(e => e.dificultad))} cambiar={setDificultad} />
      </div>
      {visibles.length ? (
        <>
          {(grupo || tipo || dificultad) && (
            <button className="mb-4 text-sm text-accent hover:underline" onClick={limpiar}>Limpiar filtros</button>
          )}
          <Ejercicios ejercicios={visibles} />
        </>
      ) : (
        <Mensaje titulo="No hay ejercicios con estos filtros" accion="Limpiar filtros" onClick={limpiar} />
      )}
    </>
  )
}

export function Catalogo() {
  return (
    <div className="wrap">
      <title>Catálogo de ejercicios · GymBook</title>
      <Portada titulo="Catálogo" acento="de ejercicios" imagen="magnesio" />
      <Consulta cargar={obtenerEjercicios}>
        {ejercicios => ejercicios.length
          ? <Resultados ejercicios={ejercicios} />
          : <p role="status" className="py-16 text-center">Todavía no hay ejercicios.</p>}
      </Consulta>
    </div>
  )
}
