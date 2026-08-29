import axios from 'axios'

export async function AgregarItemCarrito(carrito: {
    idUsuario:string,
    idLibro: number,
    cantidadxUnidad: number,
    precioXUnidad: number
}){
    const response = await axios.post("http://localhost:8080/api/carritoCompra/agregaCarrito", carrito);

    return response.data
}

export async function RecuperaLibrosCarrito(carrito: {
    Auth0ID: string,
    pagina: number,
    size:number
}){
    const response =await axios.get("http://localhost:8080/api/carritoCompra/recuperaCarrito", {params: carrito})

    return response.data;
}