import './App.css'
import { Buscador } from './components/BarraBuscadora'
import { useEffect, useState } from 'react';
import { recuperaDisponibles } from './service/servicioLibros'
import { recuperaporCriterio } from './service/servicioLibros'
import { TarjetaLibro } from './components/Tarjeta'
import { Boton1 } from './components/Buttons'
import login from './assets/login.png'
import { DetallesLibro } from './pages/DetallesLibro'

//ponemos los siguientes imports para poder cambiar de pantalla
import { Routes, Route, useNavigate, useLocation } from 'react-router-dom';

export function App() {
  const [busqueda, setBusqueda] = useState('')

  const location = useLocation()
  //instanciamos navigate 
  const navigate = useNavigate()
  // 1. Nuevo estado para guardar el arreglo de libros
  const [libros, setLibros] = useState<any[]>([]);

  /*
  GENERAN CONDICION DE CARRERA, YA QUE AMBOS BUSCAN MODIFICAR LA VARIABLE DE ESTADO SETBUSQUEDA

  useEffect(() => {
    const miDato = location.state as { busqueda?: string } | null;
    const busquedaRecibida = miDato?.busqueda;

    if (!busquedaRecibida) { return; }

    setBusqueda(busquedaRecibida);

    const buscarLibros = async () => {
      const data = await recuperaporCriterio(busquedaRecibida);


      if (data) {
        setLibros(data);
      }
    }

    buscarLibros();
  }, [])

  useEffect(() => {
    // 2. Función asíncrona interna para poder usar el await
    const cargarLibros = async () => {
      const data = await recuperaDisponibles();
      if (data) {
        setLibros(data); // Guardamos los datos recibidos en el estado
      }
    };

    cargarLibros();
  }, [location.state]);*/

  useEffect(() => {
    // 1. Leemos si nos mandaron una búsqueda por el navigate
    const miDato = location.state as { busqueda?: string } | null;
    const busquedaRecibida = miDato?.busqueda;

    // 2. Creamos una función asíncrona interna para decidir qué buscar
    const obtenerDatos = async () => {
        if (busquedaRecibida) {
            // Si SÍ hay texto, actualizamos la barrita y buscamos filtrado
            setBusqueda(busquedaRecibida);
            const data = await recuperaporCriterio(busquedaRecibida);
            if (data) {
                setLibros(data);
            }
        } else {
            // Si NO hay texto (entró normal a la página), traemos todos
            const data = await recuperaDisponibles();
            if (data) {
                setLibros(data);
            }
        }
    };

    // 3. Ejecutamos la función
    obtenerDatos();

// 4. Agregamos location.state a las dependencias para que vuelva a 
// ejecutarse si el usuario hace otra búsqueda desde la barra superior.
}, [location.state]);

  return (
    <main>
      <Routes>

        {/* === PANTALLA PRINCIPAL === */}
        {/* Le decimos que dibuje TODO esto cuando la URL sea "/" */}
        <Route path="/" element={
          <>
            <div className="contenedor-prin">

              <img src={login} className="img-login" onClick={() => alert("login presionado")} />

              <Buscador
                textBusqueda={busqueda}
                textoEntrada={setBusqueda}
                Enter={async () => {
                  const data = await recuperaporCriterio(busqueda);
                  if (data) setLibros(data);
                }}
              />

              <Boton1
                nombreBoton="Buscador"
                onClick={async () => {
                  const data = await recuperaporCriterio(busqueda);
                  if (data) setLibros(data);
                }}
              />
            </div>

            <div className="grid-libros">
              {libros.map((libro) => (
                <TarjetaLibro
                  key={libro.id}
                  precio={libro.precio}
                  // Aquí navegas a los detalles del libro
                  onClick={() => navigate('/libros/' + libro.id)}
                  nombreLibro={libro.titulo}
                  imagen={libro.imaUrl}
                  autor={libro.autor}
                />
              ))}
            </div>
          </>
        } />

        {/* === PANTALLA DE DETALLES === */}
        {/* Cuando la URL cambie, React quitará lo de arriba y pondrá esto */}
        <Route path="/libros/:id" element={<DetallesLibro />} />

      </Routes>
    </main>
  );
}

export default App
