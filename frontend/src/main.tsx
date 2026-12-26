import { createRoot } from 'react-dom/client'
import { useLayoutEffect } from 'react'
import { BookOpen, Dumbbell } from 'lucide-react'
import { BrowserRouter, HashRouter, Link, NavLink, Route, Routes, useLocation } from 'react-router'
import { Biblioteca } from './Biblioteca'
import { Detalle } from './Detalle'
import { Catalogo } from './Catalogo'
import { marca, Mensaje } from './ui'
import './styles.css'

function App() {
  const location = useLocation()
  useLayoutEffect(() => {
    window.scrollTo(0, 0)
  }, [location.pathname])

  return (
    <>
      <header className="border-b border-white/10">
        <div className="wrap flex h-16 items-center justify-between sm:h-19">
          <Link to="/" className="marca flex items-center gap-2">
            <img src={marca} alt="" className="w-8 sm:w-10" />
            GymBook
          </Link>
          <nav aria-label="Principal" className="flex h-full gap-5 sm:gap-10">
            <NavLink to="/" className={location.pathname.startsWith('/rutinas/') ? 'active' : ''}>
              <BookOpen size={18} /> Rutinas
            </NavLink>
            <NavLink to="/ejercicios"><Dumbbell size={19} /> Ejercicios</NavLink>
          </nav>
        </div>
      </header>
      <main className="pb-16">
        <Routes>
          <Route path="/" element={<Biblioteca />} />
          <Route path="/rutinas/:id" element={<Detalle key={location.pathname} />} />
          <Route path="/ejercicios" element={<Catalogo />} />
          <Route path="*" element={<Mensaje titulo="Página no encontrada" />} />
        </Routes>
      </main>
    </>
  )
}

// En Pages el fragmento mantiene todas las recargas en /gymbook/.
const Router = import.meta.env.MODE === 'demo' ? HashRouter : BrowserRouter

// La búsqueda controlada por la URL necesita reflejar cada pulsación de inmediato.
createRoot(document.getElementById('root')!).render(
  <Router useTransitions={false}><App /></Router>,
)
