import './Buttons.css'

interface ButtonProps {
  onClick: () => void;
}

export function Boton1({onClick}: ButtonProps){

    return(
        <div className="contendor-principal">
            <button className="button" onClick={onClick}>
                Seleccionar
            </button>
        </div>
    )
}