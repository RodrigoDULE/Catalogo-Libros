import './App.css'
import { Buscador } from './components/BarraBuscadora'
import { useEffect, useState } from 'react';
import { recuperaDisponiblesPaginacion } from './service/servicioLibros'
import { recuperaporCriterio } from './service/servicioLibros'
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

export function App() {
  const [busqueda, setBusqueda] = useState('')

  const location = useLocation()
  //instanciamos navigate 
  const navigate = useNavigate()
  // 1. Nuevo estado para guardar el arreglo de libros
  
  const [paginacion, setPaginacion] = useState(0);
  const [libros, setLibros] = useState<any[]>([]);



  /*
  GENERAN CONDICION DE CARRERA, YA QUE AMBOS BUSCAN MODIFICAR LA VARIABLE DE ESTADO SETBUSQUEDA

  useEffect(() => {
    const miDato = location.state as { busqueda?: string } | null;
    const busquedaRecibida = miDato?.busqueda;

    if (!busquedaRecibida) { return; }

    setBusqueda(busquedaRecibida);

    const buscarLibros = async () => {
      const data = await recuperaporCriterio(busquedaRecibida);


      if (data) {
        setLibros(data);
      }
    }

    buscarLibros();
  }, [])

  useEffect(() => {
    // 2. Función asíncrona interna para poder usar el await
    const cargarLibros = async () => {
      const data = await recuperaDisponibles();
      if (data) {
        setLibros(data); // Guardamos los datos recibidos en el estado
      }
    };

    cargarLibros();
  }, [location.state]);*/

  useEffect(() => {
    // 1. Leemos si nos mandaron una búsqueda por el navigate
    const miDato = location.state as { busqueda?: string } | null;
    const busquedaRecibida = miDato?.busqueda;

    // 2. Creamos una función asíncrona interna para decidir qué buscar
    const obtenerDatos = async () => {
      if (busquedaRecibida) {
        // Si SÍ hay texto, actualizamos la barrita y buscamos filtrado
        setBusqueda(busquedaRecibida);
        const data = await recuperaporCriterio(busquedaRecibida);
        if (data) {
          setLibros(data);
        }
      } 
    };

    // 3. Ejecutamos la función
    obtenerDatos();

    // 4. Agregamos location.state a las dependencias para que vuelva a 
    // ejecutarse si el usuario hace otra búsqueda desde la barra superior.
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
        rolUsuario: 'Administrador'
      }).catch(error => console.error("Error al guardar:", error));
    }
  }, [isAuthenticated, user]);

  const signup = () =>
    login({ authorizationParams: { screen_hint: "signup" } });

  const logout = () =>
    auth0Logout({ logoutParams: { returnTo: window.location.origin } });

  if (isLoading) return "Loading...";


  //Creamos la logica de si esta autenticado o no
  const usuarioExistente = () => {

    if (isAuthenticated && user) {
      return (<>
        <p>Bienvenido {user.email}</p>
        { /*<h1>User Profile</h1>

        <pre>{JSON.stringify(user, null, 2)}</pre>*/}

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


  async function recuperaPaginacion(pagina: number){
    const response = await recuperaDisponiblesPaginacion(
      {
        numeroPagina: pagina,
        numeroLibros: 10
      })

      if(response){
        setLibros(response.content)
      }
  }

  return (
    <main style={{ backgroundColor: 'white' }}>
      <Routes>

        {/* === PANTALLA PRINCIPAL === */}
        {/* Le decimos que dibuje TODO esto cuando la URL sea "/" */}
        <Route path="/" element={
          <>

            <div className="contenedor-prin">

              <div style={{ marginRight: 'auto', color: 'black' }}>
                {usuarioExistente()}
              </div>

              <Buscador
                textBusqueda={busqueda}
                textoEntrada={setBusqueda}
                Enter={async () => {
                  const data = await recuperaporCriterio(busqueda);
                  if (data) setLibros(data);
                }}
              />

              <Boton1
                nombreBoton="Buscador"
                onClick={async () => {
                  const data = await recuperaporCriterio(busqueda);
                  if (data) setLibros(data);
                }}
              />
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

            <div className="grid-libros">
              {libros.map((libro) => (
                <TarjetaLibro
                  numeroDisponible={libro.disponibles}
                  key={libro.id}
                  precio={libro.precio}
                  // Aquí navegas a los detalles del libro
                  onClick={() => navigate('/libros/' + libro.id)}
                  nombreLibro={libro.titulo}
                  imagen={libro.imaUrl}
                  autor={libro.autor}
                />
              ))}
            </div>

            <Paginacion
              numeroPagina={paginacion}
              botonRetroceso={async () => {
                const pagina = paginacion-1;
                setPaginacion(pagina)
                recuperaPaginacion(paginacion)
              }}
              botonSiguiente={async () => {
                const pagina = paginacion+1;

                setPaginacion(pagina)
                recuperaPaginacion(paginacion)
              }}
            />

          </>

        } />

        {/* === PANTALLA DE DETALLES === */}
        {/* Cuando la URL cambie, React quitará lo de arriba y pondrá esto */}
        <Route path="/libros/:id" element={<DetallesLibro />} />
        <Route path="/carritoCompra" element={<CarritoCompra />} />
        <Route path="/favoritos" element={<Mostrarfavorito />} />

      </Routes>
    </main>
  );
}

export default App
