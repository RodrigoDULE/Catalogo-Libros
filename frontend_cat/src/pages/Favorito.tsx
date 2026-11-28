import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth0 } from '@auth0/auth0-react';
import { TarjetaLibroFavorito } from '../components/Tarjeta'
import '../App.css'
import { Boton1 } from '../components/Buttons'
import { Buscador } from '../components/BarraBuscadora'
import { useFavorito } from '../hooks/useFavorito';
import './Favorito.css'

export function Mostrarfavorito() {

    //const [librosFavorito, setLibrosfavoritos] = useState<any[]>([]);
    const { isAuthenticated, user } = useAuth0();
    const [busqueda, setBusqueda] = useState("");
    const [idBorra, setIdBorra] = useState("");
    const librosFavorito = useFavorito(user?.sub ?? "",  idBorra);

    const navigate = useNavigate();

    if (!isAuthenticated) {
        navigate("/");
    }

    return (
        <main className="pagina-favoritos">
            <div className="cabecera-favoritos">
                <button className="marca-favoritos" onClick={() => navigate('/')} type="button">
                    <span>Librería &amp; Co.</span>
                    <small>CATÁLOGO DE LIBROS</small>
                </button>

                <Buscador
                    textBusqueda={busqueda}
                    textoEntrada={setBusqueda}
                    Enter={() => {
                        navigate('/', { state: { busqueda } })
                    }}
                />

                <Boton1
                    nombreBoton="Buscador"
                    onClick={() => navigate('/', { state: { busqueda } })}
                />
            </div>

            <header className="encabezado-favoritos">
                <span className="etiqueta-favoritos">TU SELECCIÓN PERSONAL</span>
                <h1>Tus libros favoritos</h1>
                <p>Las historias que guardaste para volver a disfrutar.</p>
            </header>

            <section className="coleccion-favoritos" aria-label="Libros favoritos">
                <div className="grid-libros">
                    {librosFavorito.map(lib => (
                        <TarjetaLibroFavorito
                            numeroDisponible={lib.disponibles}
                            key={lib.idLibro}
                            nombreLibro={lib.titulo}
                            precio={lib.precio}
                            imagen={lib.imaUrl}
                            autor={lib.autor}
                            stockDisponible={lib.disponibles}
                            onClick={() => setIdBorra(lib.idLibro)}
                        />
                    ))}
                </div>
            </section>
        </main>
    )

}