import './Buttons.css'

interface ButtonProps {
    nombreBoton: string
    onClick: () => void;
}

export function Boton1({ onClick, nombreBoton }: ButtonProps) {

    return (
        <button className="button" onClick={onClick}>
            {nombreBoton}
        </button>
    )
}