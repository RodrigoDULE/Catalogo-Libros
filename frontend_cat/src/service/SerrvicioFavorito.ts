 import axios from 'axios'
 import { mapearLibro } from '../mappers/LibroMapper'

export function AgregarLibFavorito(LibroDTO: {
    idLibroAgregar: string
    auth0ID: string
}) {
    const respuesta = axios.post("http://localHost:8080/agregarfavorito/libfav", LibroDTO)

    return respuesta;
}


export async function recuperaFavortios(ClienteDTO: {
    auth0ID: string
}) {
    const response = await axios.get("http://localhost:8080/agregarfavorito/recupera", 
        {params: ClienteDTO});

    return response.data;
}

export async function borraLibroFavorito(LibroDTO:{
    auth0ID: string
    idLibroAgregar: string
}) {
    const response = await axios.delete("http://localhost:8080/agregarfavorito/eliminarLibro",
         {params: LibroDTO})

    return response.data;
}

//implementacion de mapper en este servicio

export const mappearLibrosfavoritos = {
    async mapearLibro(auth0ID: string){
        console.log("Enviando peticion de recuperar libros al back")
        const response = await recuperaFavortios({auth0ID});

        response.map((ddsf: any) => {
            console.log("La respuesta del bakc es: " + ddsf);
        })

        const elementos = response ?? [];
        return mapearLibro.mappearItems(elementos);
    }
}