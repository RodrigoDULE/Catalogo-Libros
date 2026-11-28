import { useEffect, useState } from "react";
import { guardarenBD } from '../service/ServicioCliente'
import { useAuth0, User } from "@auth0/auth0-react"

export function useUsuario(usuarioActivo: User) {
    const [esAdministrador, setEsAdministrador] = useState(false);

    useEffect(() => {
        function esAdministrador() {
            if (!usuarioActivo) {
                //siempre que usuario desaparece o cambia se pone por default en false
                setEsAdministrador(false);
                return;
            }
            const userRoles = usuarioActivo['https://tu-proyecto.com/roles'] ?? [];
            const esAdmin = userRoles.includes('administrador');

            if (esAdmin) {
                setEsAdministrador(true);
            } else {
                setEsAdministrador(false);
            }
        }

        esAdministrador();
    }, [usuarioActivo])

    return esAdministrador;
}


export function useIniciarSesion() {

    const {
        isLoading, // Loading state, the SDK needs to reach Auth0 on load
        isAuthenticated,
        error,
        loginWithRedirect: login, // Starts the login flow
        logout: auth0Logout, // Starts the logout flow
        user, // User profile
        getAccessTokenSilently
    } = useAuth0();

    useEffect(() => {
        //aqui podemos cambiarlo despues si es que el usuario esta autenticado para que no se trate de registrar mas de una vez dentro de la bd
        if (isAuthenticated && user && user.sub && user.email && user.name) {
            // Aquí mandamos a llamar tu función importada, pasándole el objeto que armamos
            guardarUsuarioBD({
                auth0ID: user.sub,
                correoElectronico: user.email,
                nombreUsuario: user.name,
                rolUsuario: 'Cliente'
            }).catch(error => console.error("Error al guardar:", error));
        }
    }, [isAuthenticated, user]);


    const token = async () => {
        try {
            return await getAccessTokenSilently();
        } catch (error) {
            console.error(error);
            return ""; // Regresamos un string para que TypeScript sea feliz
        }
    }

    const registrar = () => login({ authorizationParams: { screen_hint: "registrar" } })
    const desvincular = () => auth0Logout({ logoutParams: { returnTo: window.location.origin } })

    return { isLoading, isAuthenticated, registrar, desvincular, user, error, token }
}

async function guardarUsuarioBD(usuario: {
    auth0ID: string,                  // En lugar de auth0Id
    correoElectronico: string, // En lugar de email
    nombreUsuario: string,      // En lugar de nombre
    rolUsuario: 'Cliente'
}) {
    const response = await guardarenBD(usuario);

    if (response.data) {
        console.log("Usuario asignado a la base de datos correctamente");
    }
}
