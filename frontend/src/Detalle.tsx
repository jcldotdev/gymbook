import { useCallback, useState } from 'react'
import { Link, useLocation, useParams } from 'react-router'
import { ArrowLeft, CalendarDays, ChevronRight, UserRound } from 'lucide-react'
import { obtenerDetalle, type DiaRutina } from './api'
import { Ejercicios } from './Ejercicios'
import { fotoRutina, frecuencia, tituloRutina } from './rutinas'
import { Consulta } from './ui'

function Plan({ dias }: { dias: DiaRutina[] }) {
  const [seleccion, setSeleccion] = useState(0)
  const dia = dias[seleccion]
  return (
    <div className="plan">
      <div role="group" aria-label="Días de entrenamiento" className="selector">
        {dias.map((item, indice) => (
          <button key={item.id} aria-pressed={seleccion === indice} onClick={() => setSeleccion(indice)}>
            Día {item.ordenDia}
            <ChevronRight className="hidden sm:block" size={18} />
          </button>
        ))}
      </div>
      <section aria-live="polite">
        <h2 className="mb-1 text-2xl font-bold">{dia.nombre || `Día ${dia.ordenDia}`}</h2>
        <p className="mb-5 text-muted">{dia.descripcion}</p>
        {dia.ejercicios.length
          ? <Ejercicios key={dia.id} ejercicios={dia.ejercicios} />
          : <p>Este día aún no tiene ejercicios.</p>}
      </section>
    </div>
  )
}

export function Detalle() {
  const { id } = useParams()
  const { state } = useLocation()
  const cargar = useCallback((signal: AbortSignal) => obtenerDetalle(id ?? '', signal), [id])
  return (
    <div className="wrap">
      <Link to={state?.origen || '/'} className="my-6 inline-flex items-center gap-2 text-sm text-muted hover:text-white">
        <ArrowLeft size={17} /> Volver a rutinas
      </Link>
      <Consulta cargar={cargar}>
        {({ rutina, dias }) => (
          <>
            <title>{`${tituloRutina(rutina)} · GymBook`}</title>
            <div className="portada detalle">
              <img src={`/images/${fotoRutina(rutina)}.webp`} alt="" />
              <div className="wrap relative">
                <h1 className="titular">{tituloRutina(rutina)}</h1>
                <p className="mt-3 sm:text-lg">{rutina.objetivo}</p>
                <div className="mt-5 flex flex-wrap items-center gap-2 text-sm">
                  <CalendarDays size={17} className="text-accent" />{frecuencia(dias.length)}
                  <UserRound size={17} className="ml-3 text-accent" />{rutina.deportista?.nombre || 'GymBook'}
                </div>
              </div>
            </div>
            {dias.length
              ? <Plan dias={dias} />
              : <p role="status" className="py-16 text-center">Esta rutina aún no tiene días configurados.</p>}
          </>
        )}
      </Consulta>
    </div>
  )
}
