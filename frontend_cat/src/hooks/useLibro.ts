import { useEffect, useState } from "react";
import { agregarLibroAdministrador, recuperaDisponiblesPaginacion, recuperaporCriterio } from "../service/servicioLibros";
import { DetallesLibroBack } from '../service/servicioLibros'
import { type LibroDTO } from '../models/LibroDTO'
export function useTodosLibros(paginacion: number, criterio: string) {
    const [libros, setLibros] = useState<any[]>([]);


    useEffect(() => {
        async function recuperaPaginacion() {
                const response = await recuperaDisponiblesPaginacion(
                    {
                        numeroPagina: paginacion,
                        numeroLibros: 12
                    })

                if (response) {
                    setLibros(response.content)
                }
        }

        async function recuperaCriterio() {
            const response = await recuperaporCriterio(criterio)
            if (response) {
                setLibros(response ||[])
            }
        }

        if(criterio === ""){
            recuperaPaginacion()
        }else{
            recuperaCriterio()
        }

    }, [paginacion, criterio])


    return libros;
}

export function useDetallesLibro(id: string){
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


    return seleccionado;
}

export async function addLibroAdmin(libro: LibroDTO) {
    return agregarLibroAdministrador(libro);
}
