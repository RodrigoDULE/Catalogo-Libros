export type CarritoItemDTO = {
  id: number;
  idLibro: number;
  titulo: string;
  autor: string;
  precioUnitario: number;
  imagen: string;
  disponibles: number;
  cantidadSeleccionada: number;
  subtotal: number;
};