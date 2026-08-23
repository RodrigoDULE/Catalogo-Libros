import axios from 'axios'

export function AgregarLibFavorito(LibroDTO: {
    idLibroAgregar:string
    emailCliente:string
}){
    const respuesta = axios.post("http://localHost:8080/agregarfavorito/libfav", LibroDTO)

    return respuesta;
}