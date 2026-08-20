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
import { Routes, Route, useNavigate } from 'react-router-dom';

export function App() {
  //instanciamos navigate 
  const navigate = useNavigate()

  const [busqueda, setBusqueda] = useState('')

  // 1. Nuevo estado para guardar el arreglo de libros
  const [libros, setLibros] = useState<any[]>([]);

  useEffect(() => {
    // 2. Función asíncrona interna para poder usar el await
    const cargarLibros = async () => {
      const data = await recuperaDisponibles();
      if (data) {
        setLibros(data); // Guardamos los datos recibidos en el estado
      }
    };

    cargarLibros();
  }, []);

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
