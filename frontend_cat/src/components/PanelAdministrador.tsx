import './PanelAdministrador.css'

interface administracion{
    totalLibros: number;
    clickBoton: () => void;
}

export function PanelAdministracion({totalLibros, clickBoton} : administracion){

    return(
        <div className="panel-principal">
            <p>Informacion</p>
            <div className="panel-informacion">
                <p>Libros totales registrados: {totalLibros}</p>
                <button onClick={clickBoton} className="boton-agregar-libro"> agregar Libro</button>
            </div>
        </div>
    )
    
}

