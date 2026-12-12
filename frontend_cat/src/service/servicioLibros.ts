import axios from 'axios'
import type { LibroDTO } from '../models/LibroDTO';
import {mapearLibro} from '../mappers/LibroMapper'

export async function recuperaDisponiblesPaginacion(pagina: {
    numeroPagina: number
    numeroLibros: number
}
) {
    try {
        const lisbrosRes = axios.get("http://localhost:8080/api/controladorLibros/api/publica/todos", {params: pagina});

        return (await lisbrosRes).data;
    } catch (error) {
        console.error("error en la peticion: ", error)
    }
}

export async function recuperaporCriterio(criterio: string) {
    try {
        const respuesta = await axios.get("http://localhost:8080/api/controladorLibros/api/publica/buscar", {
            params: {
                criterio: criterio,
            }

        });

        return respuesta.data;

    } catch (error) {
        console.error("Error en la peticion", error)
    }
}

export async function DetallesLibroBack(id: string){
    try {

        const detalleLibro = await axios.get("http://localhost:8080/api/controladorLibros/api/publica/seleccionado", {
            params: {
                idLibro: id
            }
        })

        return detalleLibro.data;
    } catch (error) {
        alert("Hubo un error en la recuperacion de detalles del Libro con ID: " + id +", "+ error)
    }
}

export async function librosPorAutor(Autor:{
    nombreAutor: string
    cantidadLibros: number;
}) {

    const res = await axios.get("http://localhost:8080/api/controladorLibros/api/publica/filtroxautor", {params: Autor})
    return res.data;
}


//necesitamos agregarle logica de administrador
export async function agregarLibroAdministrador(Libro: LibroDTO, accessToken: string) {
    const response = await axios.post(
        "http://localhost:8080/api/controladorLibros/agregarLibroAdmin",
        Libro,
        { headers: { Authorization: `Bearer ${accessToken}` } }
    );

    return response.data;
}

export async function recuperaLibrosRecomnedados(){
    const response = await axios.get("http://localhost:8080/api/controladorLibros/api/publica/recomendado");
    
    return response.data;
}

export const mappearLibrosDTO = {

    async recuperaLibrosDTO(numeroPagina: number, numeroLibros: number) {
        const response = await recuperaDisponiblesPaginacion({numeroPagina, numeroLibros});

        const elementos = response ?? [];
        return mapearLibro.mappearItems(elementos.content);
    },

    async recuperaLibrosCriterioDTO(criterio: string){
        const response = await recuperaporCriterio(criterio);

        const elementos = response ?? [];
        return mapearLibro.mappearItems(elementos);
    },

    async recuperaDetallesLibroDTO(id: string){
        if(id == null){
            alert("Lo sentimos, el id del libro seleccionado no es valido.")
            return;
        }
        const response = await DetallesLibroBack(id);

        const libroDatelle = response ?? [];
        return mapearLibro.LibroMapper(libroDatelle);
    },

    async recuperaXAutor(nombreAutor: string){
        if(nombreAutor == "" || nombreAutor == null){
            return;
        }

        const response = await librosPorAutor({ nombreAutor: nombreAutor, cantidadLibros: 3 });

        const elementos = response ?? [];
        return mapearLibro.mappearItems(elementos.content);

    },

    async recuperarecomendacion(){
        const response = await recuperaLibrosRecomnedados();

        const elementos = response ?? [];
        return mapearLibro.mappearItems(elementos);
    }
};