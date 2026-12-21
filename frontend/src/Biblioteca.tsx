import { useLocation, useSearchParams, Link } from 'react-router'
import { ArrowUpRight, CalendarDays, LayoutGrid, List, UserRound } from 'lucide-react'
import { obtenerRutinas, type Rutina } from './api'
import { Buscador, Consulta, Filtro, Mensaje, normalizar } from './ui'
import { fotoRutina, frecuencia, tituloRutina } from './rutinas'

function Tarjeta({ rutina, origen }: { rutina: Rutina; origen: string }) {
  return (
    <Link to={`/rutinas/${rutina.id}`} state={{ origen }} className="tarjeta group">
      <div className="foto">
        <img src={`/images/${fotoRutina(rutina)}.webp`} loading="lazy" alt="" />
        <span className="dias"><CalendarDays size={15} />{frecuencia(rutina.diasSemana)}</span>
      </div>
      <div className="info">
        <h2>{tituloRutina(rutina)}</h2>
        <p className="mt-1 text-sm leading-5 text-muted">{rutina.objetivo}</p>
        <div className="autor">
          {rutina.deportista
            ? <UserRound size={16} />
            : <img alt="" src="/marca.svg" width="19" />}
          {rutina.deportista?.nombre || 'GymBook'}
        </div>
        <span className="flecha"><ArrowUpRight size={20} /></span>
      </div>
    </Link>
  )
}

function Resultados({ rutinas }: { rutinas: Rutina[] }) {
  const [params, setParams] = useSearchParams()
  const { search } = useLocation()
  const busqueda = params.get('q') ?? ''
  const dias = params.get('dias') ?? ''
  const lista = params.get('vista') === 'lista'

  function actualizar(clave: string, valor: string) {
    const nuevos = new URLSearchParams(params)
    if (valor) nuevos.set(clave, valor)
    else nuevos.delete(clave)
    setParams(nuevos, { replace: true })
  }

  const opciones = [...new Set(rutinas.map(r => r.diasSemana))].sort((a, b) => a - b)
  const consulta = normalizar(busqueda)
  const visibles = rutinas.filter(r => {
    const texto = [r.nombre, r.objetivo, r.deportista?.nombre ?? 'GymBook'].join(' ')
    return (!dias || dias === frecuencia(r.diasSemana)) && normalizar(texto).includes(consulta)
  })

  return (
    <>
      <div className="barra">
        <Buscador texto="Buscar rutinas…" valor={busqueda} cambiar={v => actualizar('q', v)} />
        <Filtro titulo="Todos los días" valor={dias} icono={CalendarDays}
          opciones={opciones.map(frecuencia)} cambiar={v => actualizar('dias', v)} />
        <div className="modos" role="group" aria-label="Presentación">
          <button aria-label="Cuadrícula" aria-pressed={!lista} onClick={() => actualizar('vista', '')}>
            <LayoutGrid size={18} />
          </button>
          <button aria-label="Lista" aria-pressed={lista} onClick={() => actualizar('vista', 'lista')}>
            <List size={20} />
          </button>
        </div>
      </div>
      {visibles.length ? (
        <div className={lista ? 'lista' : 'cuadricula'}>
          {visibles.map(rutina => (
            <Tarjeta key={rutina.id} rutina={rutina} origen={'/' + search} />
          ))}
        </div>
      ) : (
        <Mensaje titulo="No hay rutinas para esta búsqueda" accion="Limpiar filtros"
          onClick={() => setParams({}, { replace: true })} />
      )}
    </>
  )
}

export function Biblioteca() {
  return (
    <div className="wrap">
      <title>Biblioteca de rutinas · GymBook</title>
      <div className="portada portada-biblioteca">
        <img alt="" src="/images/portada.webp" fetchPriority="high" />
        <div className="wrap">
          <div className="nombre-biblioteca">
            <img src="/marca.svg" alt="" />
            <h1 className="titular">GYMBOOK</h1>
          </div>
          <p>Biblioteca de rutinas</p>
        </div>
      </div>
      <Consulta cargar={obtenerRutinas}>
        {rutinas => rutinas.length
          ? <Resultados rutinas={rutinas} />
          : <p role="status" className="py-16 text-center">Todavía no hay rutinas.</p>}
      </Consulta>
    </div>
  )
}
