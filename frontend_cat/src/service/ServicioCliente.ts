import axios from 'axios';

// Dentro de tu componente principal...


export function guardarenBD(usuario: {
    auth0ID:string,                  // En lugar de auth0Id
    correoElectronico:string, // En lugar de email
    nombreUsuario: string,      // En lugar de nombre
    rolUsuario: 'Cliente'
}){
    return axios.post('/usuario/registro', usuario);
}

export async function recuperarUsuario(usuario: {
    idUsuario: string
}){
    const response = await axios.get("/usuario/recuperaUsuario", {params: usuario});
    return response.data; 
}