import { useEffect, useState, type ReactNode } from 'react'
import { Link } from 'react-router'
import { ChevronDown, LoaderCircle, Search, X, type LucideIcon } from 'lucide-react'

export const marca = import.meta.env.BASE_URL + 'marca.svg'
export const foto = (nombre: string) => `${import.meta.env.BASE_URL}images/${nombre}.webp`

export function Mensaje({ titulo, accion, onClick }: {
  titulo: string
  accion?: string
  onClick?: () => void
}) {
  return (
    <div role="status" className="my-16 text-center">
      <p className="mb-3 text-lg font-semibold">{titulo}</p>
      {onClick
        ? <button className="text-accent hover:underline" onClick={onClick}>{accion}</button>
        : <Link className="text-accent hover:underline" to="/">Volver a rutinas</Link>}
    </div>
  )
}

export function Consulta<T>({ cargar, children }: {
  cargar: (signal: AbortSignal) => Promise<T>
  children: (datos: T) => ReactNode
}) {
  const [datos, setDatos] = useState<T>()
  const [error, setError] = useState<number>()
  const [intento, setIntento] = useState(0)

  useEffect(() => {
    const controller = new AbortController()
    cargar(controller.signal).then(setDatos).catch((fallo) => {
      if (!controller.signal.aborted) setError(fallo instanceof Response ? fallo.status : 0)
    })
    return () => controller.abort()
  }, [cargar, intento])

  if (error === 404) return <Mensaje titulo="Recurso no encontrado" />
  if (error !== undefined) {
    return <Mensaje titulo="No se pudieron cargar los datos" accion="Reintentar" onClick={() => {
      setError(undefined)
      setIntento(intento + 1)
    }} />
  }
  if (datos === undefined) {
    return (
      <div role="status" className="flex items-center justify-center gap-3 py-20">
        <LoaderCircle className="text-accent motion-safe:animate-spin" /> Cargando…
      </div>
    )
  }
  return children(datos)
}

export function Portada({ titulo, acento, imagen }: {
  titulo: string
  acento: string
  imagen: string
}) {
  return (
    <div className="portada">
      <img alt="" src={foto(imagen)} fetchPriority="high" />
      <div className="wrap relative">
        <h1 className="titular">{titulo} <span className="block text-accent">{acento}</span></h1>
      </div>
    </div>
  )
}

export function normalizar(texto: string) {
  return texto.toLowerCase().normalize('NFD').replace(/\p{M}/gu, '').trim()
}

export function Buscador({ texto, valor, cambiar }: {
  texto: string
  valor: string
  cambiar: (texto: string) => void
}) {
  return (
    <div className="control flex-1">
      <Search size={20} />
      <input type="search" aria-label={texto} placeholder={texto} value={valor}
        className="h-full min-w-0 flex-1 outline-none" onChange={e => cambiar(e.target.value)} />
      {valor && <button aria-label="Borrar búsqueda" onClick={() => cambiar('')}><X size={18} /></button>}
    </div>
  )
}

export function Filtro({ titulo, valor, opciones, cambiar, icono: Icono }: {
  titulo: string
  valor: string
  opciones: string[]
  cambiar: (valor: string) => void
  icono?: LucideIcon
}) {
  return (
    <label className="control relative">
      {Icono && <Icono size={18} />}
      <select aria-label={titulo} value={valor} onChange={e => cambiar(e.target.value)}
        className="absolute inset-0 w-full cursor-pointer opacity-0">
        <option value="">{titulo}</option>
        {opciones.map(opcion => <option key={opcion}>{opcion}</option>)}
      </select>
      <span className="truncate">{valor || titulo}</span>
      <ChevronDown size={16} className="ml-auto" />
    </label>
  )
}
