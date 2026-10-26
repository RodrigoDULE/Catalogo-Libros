import { useParams } from 'react-router-dom';
import '../App.css'
import { Buscador } from '../components/BarraBuscadora'
import { Boton1, } from '../components/Buttons'
import './DetallesLibro.css'
import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom'
import { TarjetaLibro } from '../components/Tarjeta'
import { AgregarLibFavorito } from '../service/SerrvicioFavorito'
import { librosPorAutor } from '../service/servicioLibros'
import { AgregarItemCarrito } from '../service/ServicioAgregarCarrito'
import { CantidadProducto } from '../components/BarraBuscadora'
//usamos el contexto que nos da AUTH0
import { useAuth0 } from '@auth0/auth0-react'
import { useDetallesLibro } from '../hooks/useLibro'
import {mappearLibrosDTO} from '../service/servicioLibros'
export function DetallesLibro() {
    //obtiene el id del libro directamente de la url
    const { id } = useParams<{ id: string }>();
    const navigate = useNavigate()
    const seleccionado = useDetallesLibro(id || "");

    const [busqueda, setBusqueda] = useState('');

    const [librosAutor, setLibrosAutor] = useState<any[]>([]);

    const [cantSeleccionado, setCantSeleccionado] = useState(1);



    useEffect(() => {
        if (!seleccionado) return;
        if (cantSeleccionado < 1) {
            alert("Lo sentimos, selecciona un valor mayor al seleccionado")
            setCantSeleccionado(1);
            return;
        }

        if (cantSeleccionado > seleccionado.disponibles) {
            alert("lo sentimos, selecciona un valor menor al seleccionado")
            setCantSeleccionado(seleccionado.disponibles);
        }

    }, [cantSeleccionado, seleccionado])

    //ve si hay usuario autenticado

    useEffect(() => {
        if (!seleccionado?.autor) return;

        async function encuentraRecomendados() {
            const respuesta = await mappearLibrosDTO.recuperaXAutor(seleccionado.autor);

            if (respuesta) {
                setLibrosAutor(respuesta);
            }
        }

        encuentraRecomendados();
    }, [seleccionado?.autor]);

    const { user, isAuthenticated } = useAuth0();

    const revisaAutenticacion = () => {
        if (!isAuthenticated) {
            alert("No puedes agregar libros a favoritos, por favor, registrate")
            return false;
        }

        return true;
    };


    //agregamos una ruta de configuracion al la ventana
    return (
        <div className="pagina-detalles">

            <div className="contenedor-barra-busqueda">
                <button className="marca-detalles" onClick={() => navigate('/')} type="button">
                    <span>Librería &amp; Co.</span>
                    <small>CATÁLOGO DE LIBROS</small>
                </button>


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
                        <p className="total-detalle">Precio por unidad</p>
                        <p className="precio-compra">${seleccionado.precio} MXN</p>
                        <Boton1
                            nombreBoton="Agregar a Favorito"
                            onClick={async () => {
                                // 1. Verificamos la autenticación
                                const estaAutenticado = revisaAutenticacion();

                                if (estaAutenticado) {
                                    // 2. Si está autenticado, llamamos a la función
                                    // Asegúrate de usar llaves {} si la función espera un objeto
                                    const response = AgregarLibFavorito({
                                        idLibroAgregar: seleccionado.idLibro, // Usa ':' en lugar de '='
                                        auth0ID: user?.sub || ""
                                    });

                                    if ((await response).data) {
                                        alert("Libro agregado correctamente")
                                    } else {
                                        alert("ERROR: El libro ya existe dentro de tus favoritos")

                                    }
                                    // Opcional: navigate('/ruta-de-exito') si quieres redirigir después de agregar
                                } else {
                                    // 3. Si NO está autenticado, no hace falta hacer nada aquí 
                                    // porque la función revisaAutenticacion ya lanzó el 'alert'
                                }
                            }}
                        />

                        <div className="control-cantidad">
                            <p className="etiqueta-cantidad">Cantidad</p>

                            <CantidadProducto
                                textBusqueda={cantSeleccionado}
                                textoEntrada={setCantSeleccionado}
                            />

                            <p className="stock-disponible">{seleccionado.disponibles} disponibles</p>
                        </div>


                        <Boton1
                            nombreBoton="Agregar al Carrito"
                            onClick={async () => {
                                // 1. Verificamos la autenticación
                                const estaAutenticado = revisaAutenticacion();

                                if (estaAutenticado) {
                                    // 2. Si está autenticado, llamamos a la función
                                    // Asegúrate de usar llaves {} si la función espera un objeto
                                    console.log("Enviando peticion al backend")
                                    const response = await AgregarItemCarrito({
                                        idUsuario: user?.sub || "",
                                        idLibro: seleccionado.idLibro,
                                        cantidadxUnidad: cantSeleccionado,
                                        precioXUnidad: seleccionado.precio
                                    });

                                    if (response) {
                                        alert("Libro agregado correctamente")
                                    } else {
                                        alert("ERROR: El libro ya existe dentro de tu carrito de compras")

                                    }
                                    // Opcional: navigate('/ruta-de-exito') si quieres redirigir después de agregar
                                } else {
                                    // 3. Si NO está autenticado, no hace falta hacer nada aquí 
                                    // porque la función revisaAutenticacion ya lanzó el 'alert'
                                }
                            }}
                        />
                    </div>
                </section>
            )}

            {seleccionado && (
                <>
                    <section className="seccion-sinopsis">
                        <h2>Sinopsis</h2>
                        <p>{seleccionado.sinopsis}</p>
                    </section>

                    <section className="mas-libros">
                        <span className="etiqueta-detalle">SIGUE EXPLORANDO</span>
                        <h2>Más libros de {seleccionado.autor}</h2>

                        <div className="grid-libros">

                            {librosAutor.map((libro) => (
                                <TarjetaLibro
                                    numeroDisponible={libro.disponibles}
                                    key={libro.id}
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
                    </section>
                </>
            )}
        </div >
    )
}