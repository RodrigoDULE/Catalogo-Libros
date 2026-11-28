import { useEffect, useState } from 'react';
import { mappearLibrosfavoritos, borraLibroFavorito, AgregarLibFavorito } from '../service/SerrvicioFavorito'
import type { LibroDTO } from '../models/LibroDTO';
import { useIniciarSesion } from '../hooks/useUsuario'


export function useFavorito(authoId: string, idLibro: string) {
    const [librosFavoritos, setSlibrosFavoritos] = useState<LibroDTO[]>([]);
    const usuario = useIniciarSesion();


    useEffect(() => {
        async function recuperaFavortios() {
            const accessToken = await usuario.token();

            if (authoId == null || authoId == "") {
                return;
            }


            const response = await mappearLibrosfavoritos.mapearLibro(authoId, accessToken);

            setSlibrosFavoritos(response);
        }

        async function LibroBorrado() {

            const accessToken = await usuario.token();
            if (authoId == null || authoId == "") {
                return;
            }
            const response = await borraLibroFavorito(
                {
                    auth0ID: authoId,
                    idLibroAgregar: idLibro
                },
                accessToken
            )

            if (response) {
                alert("Libro borrado de favoritos correctamente")
                recuperaFavortios();
            }
        }

        if (idLibro == "" || idLibro == null) {
            recuperaFavortios();
        } else {
            LibroBorrado()
        }


    }, [authoId, idLibro]);

    return librosFavoritos;
}

export function useAgregarFavorito() {

    //recuperamos la sesion del usuario activo
    const usuario = useIniciarSesion();

    const agregarItemFavorito = async (idLibroAgregar: any) => {
        if (!idLibroAgregar) {
            return false;
        }

        const token = await usuario.token();

        if (!token) {
            return false;
        }

        const response = await AgregarLibFavorito({ auth0ID: usuario.user?.sub || '', idLibroAgregar: idLibroAgregar  }, token)

        if (response) {
            return true;
        }

        return false;
    }

    return agregarItemFavorito;
}