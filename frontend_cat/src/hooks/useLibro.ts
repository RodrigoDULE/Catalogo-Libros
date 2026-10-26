import { useEffect, useState } from "react";
import { agregarLibroAdministrador, recuperaDisponiblesPaginacion, recuperaporCriterio } from "../service/servicioLibros";
import { DetallesLibroBack, mappearLibrosDTO } from '../service/servicioLibros'
import { type LibroDTO } from '../models/LibroDTO'
export function useTodosLibros(paginacion: number, criterio: string) {
    const [libros, setLibros] = useState<LibroDTO[]>([]);


    useEffect(() => {
        async function recuperaPaginacion() {
                const response = await mappearLibrosDTO.recuperaLibrosDTO(paginacion, 8);

                if (response) {
                    setLibros(response)
                }
        }

        async function recuperaCriterio() {
            const response = await mappearLibrosDTO.recuperaLibrosCriterioDTO(criterio)
            if (response) {
                setLibros(response || [])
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

            const answer = await mappearLibrosDTO.recuperaDetallesLibroDTO(id);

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
