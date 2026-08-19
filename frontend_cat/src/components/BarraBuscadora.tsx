import './BarraBuscadora.css'
import login from '../assets/login.png'

interface BarraBuscadora {
    textBusqueda: string
    textoEntrada: (texto: string) => void
    Enter : () => void;
}

export function Buscador({Enter, textoEntrada, textBusqueda }: BarraBuscadora) {


    const mensaje = () => {
        alert("Mensaje invocado: " + textBusqueda)

    }
    const mensaje2 = () => {
        alert("Has presionado el boton de acceder con usuario: ")

    }

    return (

        <div className="contenedor-prin">
            <img className="imgLogin" src={login} onClick={mensaje2} />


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
            <button
                onClick={mensaje}
                className='buttom'
            >Buscar</button>
        </div>
    )
}