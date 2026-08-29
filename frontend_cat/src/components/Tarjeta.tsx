import './Tarjeta.css'
import { Boton1 } from '../components/Buttons'

interface tarjetaProps {
    onClick: () => void
    precio: number
    nombreLibro: string
    imagen: string
    autor?: string
    numeroDisponible ?: number
}

export const TarjetaLibro = ({ onClick, precio, nombreLibro, imagen, autor, numeroDisponible }: tarjetaProps) => {

    function colorTerjeta(){
        if(numeroDisponible == undefined){
            return "contenedor-principal"
        }

        if(numeroDisponible < 1){
            return "contenedor-principal2"
        }

        return "contenedor-principal"
    }

    return (
        <div className={colorTerjeta()} onClick={onClick}> {/*podemos dar click sobre la tarjeta*/}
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