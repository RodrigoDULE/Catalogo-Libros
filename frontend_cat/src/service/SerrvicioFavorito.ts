 import axios from 'axios'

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