import axios from 'axios';

// Dentro de tu componente principal...


export function guardarenBD(usuario: {
    auth0ID:string,                  // En lugar de auth0Id
    correoElectronico:string, // En lugar de email
    nombreUsuario: string,      // En lugar de nombre
    rolUsuario: 'Administrador'
}){
    return axios.post('http://localhost:8080/api/usuario/registro', usuario);
}