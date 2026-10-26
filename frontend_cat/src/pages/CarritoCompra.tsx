import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth0 } from '@auth0/auth0-react';
import { Buscador } from '../components/BarraBuscadora'
import { Boton1 } from '../components/Buttons'
import { useCarrito } from '../hooks/useCarrito'
import { TarjetaCarrito } from '../components/Tarjeta'
import { borraItemCarrito } from '../service/ServicioAgregarCarrito'
import './CarritoCompra.css'
import '../App.css'


export function CarritoCompra() {
    const navigate = useNavigate()
    const { isAuthenticated, user } = useAuth0();
    const [busqueda, setBusqueda] = useState("")
    // const[paginacion, setPaginacion] = useState(0);
    if (!isAuthenticated) {
        navigate("/")
    }

    if (!isAuthenticated) {
        navigate("/")
    }

    const { items, total, loading, error, recargar } = useCarrito(user?.sub || "", 0, 10);
    const cantidadTotal = items.reduce((cantidad, item) => cantidad + item.cantidadSeleccionada, 0);
    const formatoMoneda = (valor: number) =>
        new Intl.NumberFormat('es-MX', { style: 'currency', currency: 'MXN' }).format(valor);

    //NOTA: usar {} y () son completamente diferentes, con las llaves estamos abriendo codigo, lo cual no retorna nada si no se codifica de forma explicaita
    //los parentesis hacen el retorno implicito, es decir le dice a JS evalua lo que hay deentro del parentesis y devuelvelo inmediatamente
    async function borra(idLibro: number) {

        console.log("el id del libro es: " + idLibro)
        const response = await borraItemCarrito({
            Auth0ID: user?.sub || "",
            idLibro: idLibro
        })

        if (response) {
            recargar()
            alert("Libro borrado correctamente de carrito")
        } else {
            alert("ERROR: No se pudo borrar el libro del carrito")
        }
    }

    return (
        <main className="contenedor-principal-carrito">

            <div className="cabecera-carrito">
                <button className="marca-carrito" onClick={() => navigate('/')} type="button">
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

            <div className="carrito-encabezado">
                <div>
                    <span className="carrito-etiqueta">TU SELECCIÓN PERSONAL</span>
                    <h1>Tu carrito</h1>
                    <p>Revisa tus libros antes de continuar con tu compra.</p>
                </div>
                <span className="carrito-contador">{cantidadTotal} {cantidadTotal === 1 ? 'artículo' : 'artículos'}</span>
            </div>

            <div className="contenedor-prodCarrito">
                <section className="lista-carrito" aria-label="Productos del carrito">
                    {loading && <p className="estado-carrito">Cargando tu carrito...</p>}
                    {error && <p className="estado-carrito estado-error">{error}</p>}
                    {!loading && !error && items.length === 0 && (
                        <div className="estado-carrito">
                            <h2>Tu carrito está vacío</h2>
                            <p>Explora el catálogo y encuentra tu próxima lectura.</p>
                            <Boton1
                                nombreBoton="Ver catálogo"
                                onClick={() => navigate('/')}
                            />
                        </div>
                    )}
                    {!loading && !error && items.map(lib => (
                        <TarjetaCarrito
                            key={lib.idLibro}
                            imagen={lib.imagen}
                            titulo={lib.titulo}
                            autor={lib.autor}
                            precio={lib.precioUnitario}
                            disponibles={lib.disponibles}
                            cantidadSeleccionada={lib.cantidadSeleccionada}
                            subtotal={lib.subtotal}
                            borra={() => borra(lib.idLibro)}
                        />
                    ))}
                </section>

                <aside className="contenedor-total" aria-label="Resumen del carrito">
                    <div className="resumen-cabecera">
                        <span className="resumen-kicker">Tu pedido</span>
                        <h2>Resumen</h2>
                    </div>
                    <div className="resumen-linea">
                        <span>Productos ({cantidadTotal})</span>
                        <strong>{formatoMoneda(total)}</strong>
                    </div>
                    <div className="resumen-linea">
                        <span>Envío</span>
                        <strong className="envio-gratis">Gratis</strong>
                    </div>
                    <div className="resumen-separador" />
                    <div className="resumen-total">
                        <span>Total</span>
                        <strong>{formatoMoneda(total)}</strong>
                    </div>
                    <p className="resumen-nota">El envío se confirmará al finalizar tu compra.</p>
                    <Boton1
                        nombreBoton="Continuar comprando"
                        onClick={() => navigate('/')}
                    />
                </aside>
            </div>
        </main>
    )
}