import axios from 'axios'

import type { CarritoItemDTO } from '../models/CarritoItemDto'
import { CarritoMapper } from "../mappers/CarritoMapper";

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

// ...existing code...


export const carritoService = {
  async obtenerItems(auth0Id: string, pagina: number, size: number): Promise<CarritoItemDTO[]> {
    const response = await RecuperaLibrosCarrito({ 
      Auth0ID: auth0Id, 
      pagina, 
      size 
    });

    const rawItems = response?.content ?? [];
    return CarritoMapper.mapItems(rawItems);
  },

  calcularTotal(items: CarritoItemDTO[]): number {
    return items.reduce((total, item) => total + item.subtotal, 0);
  },

  calcularSubtotal(cantidad: number, precioUnitario: number): number {
    return cantidad * precioUnitario;
  },

  validarCantidad(cantidad: number): boolean {
    return cantidad > 0;
  }
};

export async function borraItemCarrito(carrito: {
  Auth0ID: string,
  idLibro: number
}){
  const response = await axios.delete("http://localhost:8080/api/carritoCompra/borraLibroCarrito", {params: carrito});
  
  return response.data;
}
