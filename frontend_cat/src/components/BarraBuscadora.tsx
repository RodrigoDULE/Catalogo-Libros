import './BarraBuscadora.css'

interface BarraBuscadora {
    textBusqueda: string
    textoEntrada: (texto: string) => void
    Enter: () => void;
}

interface cantidadSeleccionado {
    textBusqueda: number
    textoEntrada: (texto: number) => void
}

export function Buscador({ Enter, textoEntrada, textBusqueda }: BarraBuscadora) {

    return (
        <input
            className="barra"
            type="text"
            placeholder="Buscar por título..."
            value={textBusqueda}
            onChange={(e) => textoEntrada(e.target.value)}
            onKeyDown={(e) => {
                if (e.key === 'Enter') {
                    Enter();
                }
            }}
        />
    )
}

export function CantidadProducto({textoEntrada, textBusqueda }: cantidadSeleccionado) {

    return (
        <input
            className="barraNumerica"
            type="number"
            placeholder="Selecciona una cantidad valida..."
            value={textBusqueda}
            onChange={(e) => textoEntrada(Number(e.target.value))}
            
        />
    )
}
