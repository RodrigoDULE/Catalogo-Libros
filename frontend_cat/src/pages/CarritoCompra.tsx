import { useEffect, useState } from 'react';
import { RecuperaLibrosCarrito } from '../service/ServicioAgregarCarrito'
import { useNavigate } from 'react-router-dom';
import { useAuth0 } from '@auth0/auth0-react';
import { Buscador } from '../components/BarraBuscadora'
import { Boton1 } from '../components/Buttons'
import './CarritoCompra.css'
import '../App.css'


export function CarritoCompra() {
    const navigate = useNavigate()
    const [librosCarrito, setLibrosCarrito] = useState<any[]>([]);
    const { isAuthenticated, user } = useAuth0();
    const [busqueda, setBusqueda] = useState("")
    // const[paginacion, setPaginacion] = useState(0);
    if (!isAuthenticated) {
        navigate("/")
    }

    useEffect(() => {
        async function recuperaLibros() {
            const response = await RecuperaLibrosCarrito({ Auth0ID: user?.sub || "", pagina: 0, size: 10 })
            if (response) {
                setLibrosCarrito(response.content)
            }
        }

        recuperaLibros();
    }, []);


    return (
        <div className="contenedor-principal-carrito">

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

            <div className="tarjeta-productos">

                <div className="lista-productos">
                    <div className="cabecera-lista">
                        <h1>Productos seleccionados</h1>
                        <span>{librosCarrito.length} artículos</span>
                    </div>

                    {librosCarrito.length > 0 ? librosCarrito.map((libro) => (
                        <article className="producto-carrito" key={libro.id}>
                            <button
                                className="producto-enlace"
                                onClick={() => navigate('/libros/' + libro.id)}
                                aria-label={`Ver detalles de ${libro.titulo}`}
                            >
                                <img src={libro.imaUrl} className="imagen-producto" alt={libro.titulo} />
                                <span className="datos-producto">
                                    <strong>{libro.titulo}</strong>
                                    <small>{libro.autor || 'Autor no disponible'}</small>
                                    <small className="disponibilidad">
                                        {libro.disponibles > 0 ? 'Disponible' : 'Agotado'}
                                    </small>
                                </span>
                            </button>
                            <span className="cantidad-producto">1 unidad</span>
                            <strong className="precio-producto">${Number(libro.precio || 0).toFixed(2)} MXN</strong>
                        </article>
                    )) : (
                        <div className="carrito-vacio">
                            <h2>Tu carrito está vacío</h2>
                            <p>Busca un libro en el catálogo para comenzar tu compra.</p>
                            <Boton1 nombreBoton="Ver catálogo" onClick={() => navigate('/')} />
                        </div>
                    )}
                </div>

                <div className="caja-total">
                    <h2>Resumen de compra</h2>
                    <div className="linea-total">
                        <span>Productos</span>
                        <strong>${librosCarrito.reduce((total, libro) => total + (Number(libro.precio) || 0), 0).toFixed(2)} MXN</strong>
                    </div>
                    <div className="linea-total envio-total">
                        <span>Envío</span>
                        <strong>Por calcular</strong>
                    </div>
                    <div className="total-final">
                        <span>Total estimado</span>
                        <strong>${librosCarrito.reduce((total, libro) => total + (Number(libro.precio) || 0), 0).toFixed(2)} MXN</strong>
                    </div>
                    <button className="boton-pago" disabled={librosCarrito.length === 0}>
                        Continuar compra
                    </button>
                </div>
            </div>
        </div>
    )
}