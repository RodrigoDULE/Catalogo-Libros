import axios from 'axios'
import type { LibroDTO } from '../models/LibroDTO';

export async function recuperaDisponiblesPaginacion(pagina: {
    numeroPagina: number
    numeroLibros: number
}
) {
    try {
        const lisbrosRes = axios.get("http://localhost:8080/api/controladorLibros", {params: pagina});

        return (await lisbrosRes).data;
    } catch (error) {
        console.error("error en la peticion: ", error)
    }
}

export async function recuperaporCriterio(criterio: string) {
    try {
        const respuesta = await axios.get("http://localhost:8080/api/controladorLibros/buscar", {
            params: {
                criterio: criterio
            }
        });

        return respuesta.data;

    } catch (error) {
        console.error("Error en la peticion", error)
    }
}

export async function DetallesLibroBack(id: string){
    try {
        const detalleLibro = await axios.get("http://localhost:8080/api/controladorLibros/seleccionado", {
            params: {
                idLibro: id
            }
        })

        return detalleLibro.data;
    } catch (error) {
        alert("ubo un error en la recuperacion de detalles del Libro con ID: " + id +", "+ error)
    }
}

export async function librosPorAutor(Autor:{
    nombreAutor: string
    cantidadLibros: number;
}) {
    
    const res = await axios.get("http://localhost:8080/api/controladorLibros/filtroxautor", {params: Autor})
    return res.data;
}

export async function agregarLibroAdministrador(Libro:LibroDTO) {
    const response = await axios.post("http://localhost:8080/api/controladorLibros/agregarLibroAdmin", Libro);

    return response.data;
}