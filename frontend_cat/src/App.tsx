import './App2.css'
import { useEffect, useState } from 'react';
import { TarjetaLibro } from './components/Tarjeta'
import { DetallesLibro } from './pages/DetallesLibro'
import { Mostrarfavorito } from './pages/Favorito'
import { Paginacion } from './components/Paginacion'
import { CarritoCompra } from './pages/CarritoCompra'
//ponemos los siguientes imports para poder cambiar de pantalla
import { Routes, Route, useNavigate, useLocation } from 'react-router-dom';
import { useTodosLibros } from './hooks/useLibro';
import { useUsuario } from './hooks/useUsuario';
import { PanelAdministracion } from './components/AgregarLibroAdmin'
import { RecomendacionLibro } from './components/PanelLibroRecomendado'
import { AgregarLibro } from './pages/AgregarLibro'
import { useIniciarSesion } from './hooks/useUsuario'
import { useRecomendado } from './hooks/useLibro'
import { ComponenteCompleto } from './components/PanelIntegracionBusqueda'
import { PieDePagina } from './components/PiePagina';

export function App() {

  const { isLoading, user } = useIniciarSesion();
  const location = useLocation()
  //instanciamos navigate 
  const navigate = useNavigate()

  // 1. Nuevo estado para guardar el arreglo de libros
  const [criterio, setCriterio] = useState("");
  const [paginacion, setPaginacion] = useState(0);
  const libros = useTodosLibros(paginacion, criterio);
  const { recomendados, indice } = useRecomendado();

  let recomeLibroDTO = recomendados[indice];

  useEffect(() => {
    // 1. Leemos si nos mandaron una búsqueda por el navigate
    const miDato = location.state as { busqueda?: string } | null;
    const busquedaRecibida = miDato?.busqueda;


    if (busquedaRecibida) {
      setCriterio(busquedaRecibida)
    }

  }, [location.state]);


  const esAdmin = useUsuario(user || []);

  if (isLoading) return "Loading...";


  function Identificador() {
    if (esAdmin) {
      return (
        <>
          <PanelAdministracion
            totalLibros={15}
            clickBoton={() => navigate("/agregarLibro")}
          />
        </>
      )
    }
  }

  return (
    <main
      style={{ backgroundColor: 'white' }}
      onClickCapture={(event) => {
        if (event.target instanceof Element && event.target.closest('button')) {
          const behavior = window.matchMedia('(prefers-reduced-motion: reduce)').matches
            ? 'auto'
            : 'smooth';
          window.scrollTo({ top: 0, behavior });
        }
      }}
    >
      <Routes>

        {/* === PANTALLA PRINCIPAL === */}
        {/* Le decimos que dibuje TODO esto cuando la URL sea "/" */}
        <Route path="/" element={
          <div className="raiz-imagen">

            <ComponenteCompleto />

            {recomeLibroDTO && (
              <RecomendacionLibro
                clickNotificacion={() => navigate('/libros/' + recomeLibroDTO.idLibro)}
                precio={recomeLibroDTO.precio}
                imagen={recomeLibroDTO.imaUrl}
                titulo={recomeLibroDTO.titulo}
                autor={recomeLibroDTO.autor}
                stockDisponible={recomeLibroDTO.disponibles}
                sinopsis={recomeLibroDTO.sinopsis}
              />
            )}

            <div className="contenedor-libro-panel-administrador">
              {Identificador()}
              <div className="contenedor-todoo">

                <header className="encabezado-coleccion">
                  <span className="etiqueta-coleccion">CATÁLOGO DE LA TIENDITA FEMINISTA</span>
                  <h1>Encuentra tu próxima lectura</h1>
                  <p>Explora nuestra colección y déjate llevar por una nueva historia.</p>
                </header>


                <div className="grid-libros">
                  {libros?.map((libro) => (
                    <TarjetaLibro
                      numeroDisponible={libro.disponibles}
                      key={libro.idLibro}
                      precio={libro.precio}
                      stockDisponible={libro.disponibles}
                      // Aquí navegas a los detalles del libro
                      onClick={() => navigate('/libros/' + libro.idLibro)}
                      nombreLibro={libro.titulo}
                      imagen={libro.imaUrl}
                      autor={libro.autor}
                    />
                  ))}
                </div>

                <Paginacion
                  numeroPagina={paginacion}

                  botonRetroceso={async () => {
                    const pagina = paginacion - 1;
                    setPaginacion(pagina)
                  }}

                  botonSiguiente={async () => {
                    const pagina = paginacion + 1;
                    setPaginacion(pagina)
                  }}
                />


              </div>

            </div>
          </div>



        } />

        {/* === PANTALLA DE DETALLES === */}
        {/* Cuando la URL cambie, React quitará lo de arriba y pondrá esto */}
        <Route path="/libros/:id" element={<DetallesLibro />} />
        <Route path="/carritoCompra" element={<CarritoCompra />} />
        <Route path="/favoritos" element={<Mostrarfavorito />} />
        <Route path="/agregarLibro" element={<AgregarLibro />} />

      </Routes>

      <PieDePagina />
    </main>
  );
}

export default App
