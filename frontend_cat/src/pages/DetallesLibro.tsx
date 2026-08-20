import { useParams } from 'react-router-dom';
import '../App.css'
import { Buscador } from '../components/BarraBuscadora'
import { Boton1 } from '../components/Buttons'
import login from '../assets/login.png'
import './DetallesLibro.css'
import { DetallesLibroBack } from '../service/servicioLibros'
import { useEffect, useState } from 'react';
import {useNavigate} from 'react-router-dom'

export function DetallesLibro() {
    //obtiene el id del libro directamente de la url
    const { id } = useParams<{ id: string }>();
    const navigate = useNavigate()

    const [seleccionado, setSeleccionado] = useState<any>(null);

    useEffect(() => {
        async function recuperaDetallesLibro() {
            if (!id) return;

            const answer = await DetallesLibroBack(id)

            if (answer) {
                setSeleccionado(answer)
            }
        }

        recuperaDetallesLibro()
    }, [id]);
    //agregamos una ruta de configuracion al la ventana
    return (
        <div>

            <div className="contenedor-prin">
                <p className="parrafo" onClick={() => navigate('/')}> Mi Sitio Web </p>

                <img src={login} className="img-login" onClick={() => navigate('/')} />

                <Buscador
                    textBusqueda={"busqueda"}
                    textoEntrada={() => alert("Hola mundo")}

                    Enter={() => alert("Has persionado algo dento de la barra de busqueda")}
                />

                <Boton1
                    nombreBoton="Buscador"
                    onClick={() => alert("Boton presionado")}
                />
            </div>


                {seleccionado && (
                        <div className="tarjeta-imagen">
                            <img src={seleccionado.imaUrl} className="tarjeta-imagen" />
                            <p>Nombre: {seleccionado.titulo}</p>
                            <p>Nombre: {seleccionado.autor}</p>
                            <p>Nombre: {seleccionado.precio}</p>
                        </div>
                )}

        </div>
    )
}