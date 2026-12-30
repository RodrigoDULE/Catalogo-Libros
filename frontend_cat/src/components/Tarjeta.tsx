import './Tarjeta.css'
import { Boton1 } from '../components/Buttons'

interface tarjetaProps {
    onClick: () => void
    precio: number
    nombreLibro: string
    imagen: string
    autor?: string
    stockDisponible: number
    numeroDisponible?: number
}

interface tarjetaCarrito {
    imagen: string
    titulo: string
    autor: string
    precio: number
    disponibles: number
    cantidadSeleccionada: number
    subtotal: number
    borra: () => void
}

export const TarjetaLibro = ({ onClick, precio, nombreLibro, imagen, autor, numeroDisponible, stockDisponible }: tarjetaProps) => {

    function colorTerjeta() {
        if (numeroDisponible == undefined) {
            return "contenedor-principal"
        }

        if (numeroDisponible < 1) {
            return "contenedor-principal2"
        }

        return "contenedor-principal"
    }

    return (
        <div className={colorTerjeta()} onClick={onClick} > {/*podemos dar click sobre la tarjeta*/}
            <div style={{ borderRadius: "3px", background: "#cbbefaa1", border: "1px solid #b0a0f892", width: "150px", alignContent: "center", height: "25px" }}>
                <p > Disponibles: {stockDisponible}</p>
            </div>
            <img src={imagen} className="imagen" />
            <div className="info-libro">
                <h3 className="nombre-libro">{nombreLibro}</h3>
                <p className="autor"> {autor}</p>
                <p className="precio">${precio} MXN</p>
            </div>
        </div>
    )
}

export function TarjetaLibroFavorito({ onClick, precio, nombreLibro, imagen, autor }: tarjetaProps) {

    return (

        <div className="contenedor-principal"> {/*podemos dar click sobre la tarjeta*/}
            <img src={imagen} className="imagen" />
            <div className="info-libro">
                <h3 className="nombre-libro">{nombreLibro}</h3>
                <p className="autor"> {autor}</p>
                <p className="precio">${precio} MXN</p>
            </div>

            <Boton1
                nombreBoton="Eliminar de Favoritos"
                onClick={() => onClick()}
            />
        </div>

    )
}

export function TarjetaCarrito({ borra, imagen, titulo, autor, precio, disponibles, cantidadSeleccionada, subtotal }: tarjetaCarrito) {

    return (
        <div className="contenedor-padre-carrito">

            <div className="contenedor-carrito">
                <img src={imagen} className="imagen-carrito" />
                <div className="contenedor-caracteristicas">
                    <p>{titulo}</p>
                    <p>{autor}</p>
                    <p>Piezas disponibles: {disponibles}</p>
                    <p>Piezas seleccionadas: {cantidadSeleccionada}</p>
                </div>

                <div className="contenedor-caracteristicas">
                    <p>Precio Unitario</p>
                    <p>{precio}</p>
                </div>

                <div className="contenedor-caracteristicas">
                    <p>Subtotal Calculado</p>
                    <p>{subtotal}</p>
                    <Boton1
                        nombreBoton="Borrar"
                        onClick={() => borra()}
                    />
                </div>
            </div>

        </div>
    )
}