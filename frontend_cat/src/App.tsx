import './App2.css'
import { Buscador } from './components/BarraBuscadora'
import { useEffect, useState } from 'react';
import { TarjetaLibro } from './components/Tarjeta'
import { Boton1 } from './components/Buttons'
import loginimg from './assets/login.png'
import { DetallesLibro } from './pages/DetallesLibro'
import { useAuth0 } from "@auth0/auth0-react";
import { guardarenBD } from './service/ServicioCliente'
import favoritos from './assets/favoritos.png'
import carritoCompra from './assets/carrito.png'
import { Mostrarfavorito } from './pages/Favorito'
import { Paginacion } from './components/Paginacion'
import { CarritoCompra } from './pages/CarritoCompra'
//ponemos los siguientes imports para poder cambiar de pantalla
import { Routes, Route, useNavigate, useLocation } from 'react-router-dom';
import { useTodosLibros } from './hooks/useLibro';
import { useUsuario } from './hooks/useUsuario';
import { PanelAdministracion } from './components/PanelAdministrador'
import { AgregarLibro } from './pages/AgregarLibro'

export function App() {
  const [busqueda, setBusqueda] = useState('')

  const location = useLocation()
  //instanciamos navigate 
  const navigate = useNavigate()

  // 1. Nuevo estado para guardar el arreglo de libros
  const [criterio, setCriterio] = useState("");
  const [paginacion, setPaginacion] = useState(0);
  const libros = useTodosLibros(paginacion, criterio);

  useEffect(() => {
    // 1. Leemos si nos mandaron una búsqueda por el navigate
    const miDato = location.state as { busqueda?: string } | null;
    const busquedaRecibida = miDato?.busqueda;


    if (busquedaRecibida) {
      setCriterio(busquedaRecibida)
    }

  }, [location.state]);


  ///integracion de Auth0


  const {
    isLoading, // Loading state, the SDK needs to reach Auth0 on load
    isAuthenticated,
    error,
    loginWithRedirect: login, // Starts the login flow
    logout: auth0Logout, // Starts the logout flow
    user, // User profile
  } = useAuth0();

  useEffect(() => {
    if (isAuthenticated && user && user.sub && user.email && user.name) {
      // Aquí mandamos a llamar tu función importada, pasándole el objeto que armamos
      guardarenBD({
        auth0ID: user.sub,
        correoElectronico: user.email,
        nombreUsuario: user.name,
        rolUsuario: 'Cliente'
      }).catch(error => console.error("Error al guardar:", error));
    }
  }, [isAuthenticated, user]);

  const esAdmin = useUsuario(user?.sub || "");

  const signup = () =>
    login({ authorizationParams: { screen_hint: "signup" } });

  const logout = () =>
    auth0Logout({ logoutParams: { returnTo: window.location.origin } });

  if (isLoading) return "Loading...";


  //Creamos la logica de si esta autenticado o no
  const usuarioExistente = () => {

    if (isAuthenticated && user) {
      return (<>
        {/*<p>Bienvenido {user.email}</p>*/}
        { /*<h1>User Profile</h1>

        <pre>{JSON.stringify(user, null, 2)}</pre>*/}
        {/* Aquí muestras la foto de perfil */}
        <img
          src={user?.picture || "https://via.placeholder.com/40"}
          className="usuario_loggeado "
        />

        <Boton1 onClick={() => logout()} nombreBoton="Salir" />
      </>);
    } else {
      return (
        <>
          {error && <p>Error: {error.message}</p>}
          <img src={loginimg} className="img-login" onClick={() => signup()} />
        </>);
    }
  }


  function Identificador() {

    if (esAdmin) {
      return (
        <>
          <PanelAdministracion
            totalLibros={15}
            clickBoton={() => navigate("/agregarLibro")}
          />
        </>
      )
    }
  }

  return (
    <main style={{ backgroundColor: 'white' }}>
      <Routes>

        {/* === PANTALLA PRINCIPAL === */}
        {/* Le decimos que dibuje TODO esto cuando la URL sea "/" */}
        <Route path="/" element={
          <div className="raiz-imagen">


            {/*barra de busqueda */}
            <div className="contenedor-barra"> 

              <div className="acciones-cabecera">
                <div className="marca-libreria">
                  <span>Rodrigo Duque</span>
                  <small>CATÁLOGO DE LIBROS</small>
                </div>
                {usuarioExistente()}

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
              </div>

              <div>
                <Buscador
                  textBusqueda={busqueda}
                  textoEntrada={setBusqueda}
                  Enter={async () => {
                    setCriterio(busqueda)
                  }}
                />

                <Boton1
                  nombreBoton="Buscador"
                  onClick={async () => {
                    setCriterio(busqueda)
                  }}
                />
              </div>



            </div>

            <div className="contenedor-libro-panel-administrador">
              {Identificador()}
              <div className="contenedor-todoo">

                <header className="encabezado-coleccion">
                  <span className="etiqueta-coleccion">UN LUGAR PARA CADA HISTORIA</span>
                  <h1>Encuentra tu próxima lectura</h1>
                  <p>Explora nuestra colección y déjate llevar por una nueva historia.</p>
                </header>

                <div className="grid-libros">
                  {libros?.map((libro) => (
                    <TarjetaLibro
                      numeroDisponible={libro.disponibles}
                      key={libro.idLibro}
                      precio={libro.precio}
                      stockDisponible={libro.disponibles}
                      // Aquí navegas a los detalles del libro
                      onClick={() => navigate('/libros/' + libro.idLibro)}
                      nombreLibro={libro.titulo}
                      imagen={libro.imaUrl}
                      autor={libro.autor}
                    />
                  ))}
                </div>

                <Paginacion
                  numeroPagina={paginacion}

                  botonRetroceso={async () => {
                    const pagina = paginacion - 1;
                    setPaginacion(pagina)
                  }}

                  botonSiguiente={async () => {
                    const pagina = paginacion + 1;
                    setPaginacion(pagina)
                  }}
                />


              </div>

            </div>
          </div>

        } />

        {/* === PANTALLA DE DETALLES === */}
        {/* Cuando la URL cambie, React quitará lo de arriba y pondrá esto */}
        <Route path="/libros/:id" element={<DetallesLibro />} />
        <Route path="/carritoCompra" element={<CarritoCompra />} />
        <Route path="/favoritos" element={<Mostrarfavorito />} />
        <Route path="/agregarLibro" element={<AgregarLibro />} />

      </Routes>
    </main>
  );
}

export default App
