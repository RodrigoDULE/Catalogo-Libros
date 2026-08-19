import './Tarjeta.css'

interface tarjetaProps{
    onClick: () => void
    precio: number
    nombreLibro: string
    imagen: string
    autor?: string
}

export const TarjetaLibro = ({onClick, precio, nombreLibro, imagen, autor}: tarjetaProps)  => {

    /*const mesnaje = () =>{
        alert("Presionaste una tarjeta; " + nombreLibro)
    }*/

    return(
        <div className="contenedor-principal" onClick={onClick}> {/*podemos dar click sobre la tarjeta*/}
            <img src={imagen} className="imagen"/>
            <div className="info-libro">
                <h3 className="nombre-libro">{nombreLibro}</h3>
                <p className="autor"> {autor}</p>
                <p className="precio">${precio} MXN</p>
            </div>
        </div>
    )
}