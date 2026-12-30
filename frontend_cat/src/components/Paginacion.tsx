import './Paginacion.css'

interface paginacionProps{
    botonSiguiente: () => void
    botonRetroceso: () => void
    numeroPagina: number
}

export function Paginacion({botonRetroceso, botonSiguiente, numeroPagina}: paginacionProps){

    return(
        <div className="paginacion-contenedor">
            <button onClick={botonRetroceso}>  Anterior </button>
                <p>{numeroPagina}</p>
            <button onClick={botonSiguiente}> Siguiente </button>
        </div>

    )
}