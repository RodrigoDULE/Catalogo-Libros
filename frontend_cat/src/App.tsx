import './App.css'
import { Buscador } from './components/BarraBuscadora'
import { useEffect, useState } from 'react';
import { recuperaDisponibles } from './service/servicioLibros'
import { recuperaporCriterio } from './service/servicioLibros'
import { TarjetaLibro } from './components/Tarjeta'

function App() {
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
      <Buscador
        textBusqueda={busqueda}
        textoEntrada={setBusqueda}
        Enter={() => recuperaporCriterio(busqueda)}
      />

      <div
        className="grid-libros">

        {libros.map((libro) => (
          <TarjetaLibro
            key={libro.id}
            onClick={() => alert('Libro seleccionado:' + libro.titulo)}
            precio={libro.precio}
            nombreLibro={libro.titulo}
            imagen={libro.imaUrl}
            autor={libro.autor}
          />
        ))}

      </div>
    </main>
  )
}

export default App
