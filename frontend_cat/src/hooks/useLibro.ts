import { useEffect, useState } from "react";
import { agregarLibroAdministrador } from "../service/servicioLibros";
import { mappearLibrosDTO } from '../service/servicioLibros'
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
            const response = await mappearLibrosDTO.recuperaLibrosCriterioDTO(criterio, paginacion, 8)
            if (response) {
                setLibros(response || [])
            }
        }

        if (criterio === "") {
            recuperaPaginacion()
        } else {
            recuperaCriterio()
        }

    }, [paginacion, criterio])


    return libros;
}

export function useDetallesLibro(id: string) {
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

export async function addLibroAdmin(libro: LibroDTO, accessToken: string) {
    return agregarLibroAdministrador(libro, accessToken);
}

export function useRecomendado() {
    const [recomendados, setRecomendados] = useState<LibroDTO[]>([]);
   // const [libroActual, setLibroActual] = useState<LibroDTO>();
    const [indice, setIndice] = useState(0);
    useEffect(() => {

        async function cargarRecomendado() {
            const response = await mappearLibrosDTO.recuperarecomendacion();
            if (response) {
                setRecomendados(response ?? []);
            }
        }

        cargarRecomendado();
    }, []);

    useEffect(() => {
        if(recomendados.length < 2) return;
        
        // setInterval no bloquea el hilo esperando que termine su ejecucion, es asincrono y corre en segundo plano, cada que se cumple el tiempo, 
        //  motor de typescript mete la funcion dentro de una cola de tareas que se ejecuta cuando el hilo este libre  
        const tiempoTrans = window.setInterval(() => {
            setIndice(actual => (actual+1) % recomendados.length);
        }, 5000)    

        return () => window.clearInterval(tiempoTrans); 
    } ,[recomendados])

    return { recomendados, indice };

}