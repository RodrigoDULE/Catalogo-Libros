import { Buscador } from './BarraBuscadora'
import favoritos from '../assets/favoritos.png'
import loginimg from '../assets/login.png'
import carritoCompra from '../assets/carrito.png'
import hero from '../assets/logo.avif'
import { Boton1 } from '../components/Buttons'
import { useNavigate } from 'react-router-dom';
import { useIniciarSesion } from '../hooks/useUsuario'
import { useState } from 'react';
import './PanelIntegracionBusqueda.css'

export function ComponenteCompleto() {

    const navigate = useNavigate();
    const {  isAuthenticated, registrar, desvincular, user, error, token } = useIniciarSesion();
    const [busqueda, setBusqueda] = useState("");
   
   
   const mostrarToken = async () => {
    try {
      // 1. Ejecutas la función token() usando await para esperar el resultado
      const accessToken = await token();

      // 2. Muestras el texto real del token en el alert
      console.log("Access token: ", accessToken);
    } catch (error) {
      console.log("No se pudo obtener el token: ", error);
    }
  }

    //Creamos la logica de si esta autenticado o no
    const usuarioExistente = () => {
        if (isAuthenticated && user) {
            //Extraemos el arreglo de roles usando la misma URL exacta del namespace

            return (<>
                {/*<p>Bienvenido {user.email}</p>*/}
                { /*<h1>User Profile</h1>

        <pre>{JSON.stringify(user, null, 2)}</pre>*/}
                {/* Aquí muestras la foto de perfil */}
                <img
                    src={user?.picture || "https://via.placeholder.com/40"}
                    className="usuario_loggeado "
                    onClick={mostrarToken}
                />
                <div className="contenedor-botones">

                <button onClick={() => desvincular()}> Salir </button> 
                </div>
            </>);
        } else {
            return (
                <>
                    {error && <p>Error: {error.message}</p>}
                    <img src={loginimg} className="img-fav" onClick={() => registrar()} />
                </>);
        }
    }


    return (
        < div className="contenedor-barra" >
            {/*barra de busqueda */}

            <div className="logo">
                <img src={hero} className="img-fav" />
                <div className="titulo-bloque">
                    <span>Mujeres de Ficción</span>
                    <small>CATÁLOGO DE LIBROS</small>
                </div>
            </div>

            <div className="separacion">
                <Buscador
                    textBusqueda={busqueda}
                    textoEntrada={setBusqueda}
                    Enter={() => {
                        navigate('/', { state: { busqueda } })
                    }}
                />

                <Boton1
                    nombreBoton="Buscador"
                    onClick={() => navigate('/', { state: { busqueda } })}
                />
            </div>

            <div className="contenedor-botones">
                <button onClick={() => navigate('/')}>Catálogo</button>
                <button className="">Reseñas</button>
                <button className="">Actividades</button>
            </div>

            <div className="contenedor-img">

                <img src={favoritos} className="img-fav" onClick={() => {
                    if (isAuthenticated && user) {
                        navigate("/favoritos")
                    } else {
                        alert("Registrate para entrar en este apartado...")
                    }
                }} />

                <img src={carritoCompra} className="img-fav" onClick={() => {
                    if (isAuthenticated && user) {
                        navigate("/carritoCompra")
                    } else {
                        alert("Registrate para entrar en este apartado...")
                    }
                }} />

                {usuarioExistente()}
            </div>


        </div >
    )
}