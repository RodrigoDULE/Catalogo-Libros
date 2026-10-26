import { useEffect, useState } from 'react';
import { mappearLibrosfavoritos, borraLibroFavorito } from '../service/SerrvicioFavorito'
import type { LibroDTO } from '../models/LibroDTO';

export function useFavorito(authoId: string, idLibro: string) {
    const [librosFavoritos, setSlibrosFavoritos] = useState<LibroDTO[]>([]);
    useEffect(() => {
        async function recuperaFavortios() {

            if (authoId == null || authoId == "") {
                return;
            }

            
            const response = await mappearLibrosfavoritos.mapearLibro(authoId);

            setSlibrosFavoritos(response);
        }

        async function LibroBorrado() {
            if (authoId == null || authoId == "") {
                return;
            }
            const response = await borraLibroFavorito(
                {
                    auth0ID: authoId,
                    idLibroAgregar: idLibro
                }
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