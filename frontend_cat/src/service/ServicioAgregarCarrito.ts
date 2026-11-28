import axios from 'axios'

import type { CarritoItemDTO } from '../models/CarritoItemDto'
import { CarritoMapper } from "../mappers/CarritoMapper";
import type { DatosItemCarrtio } from '../models/DatosItemCarrito';

export async function AgregarItemCarrito(itemAgregar: DatosItemCarrtio, accessToken: string) {

  //hay una gran diferencia entre poner comillas simples y comillas invertidas, las simples hacen que todo sea un texto, y las invertidas hacen inyecciones de variables como es en este caso
  const response = await axios.post("http://localhost:8080/api/carritoCompra/agregaCarrito", itemAgregar, { headers: { Authorization: `Bearer ${accessToken}` } });

  return response.data
}

export async function RecuperaLibrosCarrito(carrito: {
  Auth0ID: string,
  pagina: number,
  size: number
}, accessToken: string) {
  const response = await axios.get("http://localhost:8080/api/carritoCompra/recuperaLibros", { params: carrito, headers:{Authorization: `Bearer ${accessToken}`} })

  return response.data;
}

export const carritoService = {
  async obtenerItems(auth0Id: string, pagina: number, size: number, accessToken: string): Promise<CarritoItemDTO[]> {
    const response = await RecuperaLibrosCarrito({
      Auth0ID: auth0Id,
      pagina,
      size
    }, accessToken);

    const rawItems = response ?? [];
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
}, accessToken: string) {
  const response = await axios.delete("http://localhost:8080/api/carritoCompra/borraLibroCarrito", { params: carrito, headers:{Authorization: `Bearer ${accessToken}`} });

  return response.data;
}
