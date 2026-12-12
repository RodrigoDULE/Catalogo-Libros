import './PanelLibroRecomendado.css'

interface LibroRecomendado {
    clickNotificacion: () => void;
    titulo: string;
    autor: string;
    stockDisponible: number;
    imagen: string;
    precio: number;
}

export function RecomendacionLibro({precio, imagen, clickNotificacion, titulo, autor, stockDisponible }: LibroRecomendado) {

    return (
        <div className="principal">
            <p className="recomendacion">Libros Recomendados</p>
            <div className="contenedorElementos">
                <img src={imagen} className="imagen" alt="" aria-hidden="true" />
                <div className="panelTitulo">
                    <p>{titulo}</p>
                    <p>{autor} · {stockDisponible} disponibles</p>
                    <div className="contenedorPrecioExplorar">
                        <div className="panelPrecio">${precio} MXN</div>
                        <button type="button" className="panelExplorar" onClick={clickNotificacion}>
                            Explorar
                        </button>
                    </div>
                </div>
            </div>
        </div>
    )

}