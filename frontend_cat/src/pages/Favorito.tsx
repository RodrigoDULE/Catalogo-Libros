import { useEffect, useState } from 'react';
import { recuperaFavortios } from '../service/SerrvicioFavorito'
import { useNavigate } from 'react-router-dom';
import { useAuth0 } from '@auth0/auth0-react';
import { TarjetaLibroFavorito } from '../components/Tarjeta'
import '../App.css'
import { Boton1 } from '../components/Buttons'
import { Buscador } from '../components/BarraBuscadora'
import { borraLibroFavorito } from '../service/SerrvicioFavorito'

export function Mostrarfavorito() {

    const [librosFavorito, setLibrosfavoritos] = useState<any[]>([]);
    const { isAuthenticated, user } = useAuth0();
    const [busqueda, setBusqueda] = useState("");

    const navigate = useNavigate();

    if (!isAuthenticated) {
        navigate("/");
    }

    useEffect(() => {
        async function recuperaLibrosFavoritos() {

            const response = await recuperaFavortios({ auth0ID: user?.sub || "" })
            if (response) {
                setLibrosfavoritos(response);
            }
        }

        recuperaLibrosFavoritos()
    }, [])

    async function LibroBorrado(idUsuario: string, idLibro: string) {
        const response = await borraLibroFavorito(
            {
                auth0ID: idUsuario,
                idLibroAgregar: idLibro
            }
        )

        if (response) {
            alert("Libro borrado de favoritos correctamente")
            const librosActualizados = await recuperaFavortios(
                {
                    auth0ID: user?.sub || ""
                }
            )

            if (librosActualizados) {
                setLibrosfavoritos(librosActualizados)
            }
        }
    }

    return (
        <div>
            <div className="contenedor-barra-busqueda">
                <p className="parrafo" onClick={() => navigate('/')}> Mi Sitio Web </p>


                <Buscador
                    textBusqueda={busqueda}
                    textoEntrada={setBusqueda}

                    Enter={() => {
                        navigate('/', { state: { busqueda } }) /*Nos posisionamos en la vista principal de la pagina */

                    }}
                />

                <Boton1
                    nombreBoton="Buscador"
                    onClick={() => navigate('/', { state: { busqueda } })}
                />
            </div>

            <div className="grid-libros">
                {librosFavorito.map(lib => (
                    <>
                        <TarjetaLibroFavorito
                            numeroDisponible={lib.disponibles}
                            key={lib.id}
                            nombreLibro={lib.titulo}
                            precio={lib.precio}
                            imagen={lib.imaUrl}
                            autor={lib.autor}
                            onClick={() => LibroBorrado(user?.sub || "", lib.id)}
                        />

                    </>
                )
                )}

            </div>

        </div>
    )

}