import './BarraBuscadora.css'

interface BarraBuscadora {
    textBusqueda: string
    textoEntrada: (texto: string) => void
    Enter: () => void;
}

export function Buscador({ Enter, textoEntrada, textBusqueda }: BarraBuscadora) {

    return (
        <input
            className="barra"
            type="text"
            placeholder="Buscar por título o autor..."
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