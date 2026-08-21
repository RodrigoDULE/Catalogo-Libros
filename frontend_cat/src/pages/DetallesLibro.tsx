import { useParams } from 'react-router-dom';
import '../App.css'
import { Buscador } from '../components/BarraBuscadora'
import { Boton1 } from '../components/Buttons'
import login from '../assets/login.png'
import './DetallesLibro.css'
import { DetallesLibroBack } from '../service/servicioLibros'
import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom'

export function DetallesLibro() {
    //obtiene el id del libro directamente de la url
    const { id } = useParams<{ id: string }>();
    const navigate = useNavigate()

    const [seleccionado, setSeleccionado] = useState<any>(null);

    useEffect(() => {
        async function recuperaDetallesLibro() {
            if (!id) return;

            const answer = await DetallesLibroBack(id)

            if (answer) {
                setSeleccionado(answer)
            }
        }

        recuperaDetallesLibro()
    }, [id]);


    const [busqueda, setBusqueda] = useState('');


    //agregamos una ruta de configuracion al la ventana
    return (
        <div className="pagina-detalles">

            <div className="contenedor-barra-busqueda">
                <p className="parrafo" onClick={() => navigate('/')}> Mi Sitio Web </p>

                <img src={login} className="img-login" onClick={() => navigate('/')} />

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

            {seleccionado && (
                <section className="contenedor-tarjetas">
                    <div className="contenedor-portada">
                        <img
                            src={seleccionado.imaUrl}
                            alt={`Portada de ${seleccionado.titulo}`}
                            className="imagen-descripcion"
                        />
                    </div>

                    <div className="tarjeta-descripcion">
                        <span className="etiqueta-detalle">Detalle del libro</span>
                        <h1>{seleccionado.titulo}</h1>
                        <p className="autor-detalle">Por {seleccionado.autor}</p>
                        <p className="precio-detalle">${seleccionado.precio} MXN</p>
                    </div>

                    <div className="tarjeta-botones">
                        <p className="texto-compra">Disponible para compra</p>
                        <p className="total-detalle">Total: ${seleccionado.precio} MXN</p>
                        <Boton1
                            nombreBoton="Pagar"
                            onClick={() => alert("Cliente presiono el boton de pagar")}
                        />
                    </div>
                </section>
            )}

            <section className="seccion-sinopsis">
                <h2>Sinopsis</h2>
                <p>Conoce más sobre este título y descubre por qué puede ser tu próxima lectura.</p>
            </section>

            <section className="mas-libros">
                <h2>Conoce mas de nuetros libros</h2>
            </section>
        </div>
    )
}