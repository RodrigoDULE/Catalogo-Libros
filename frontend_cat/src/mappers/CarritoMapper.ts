import type { CarritoItemDTO } from "../models/CarritoItemDto";

export const CarritoMapper = {
  mapItem(raw: any): CarritoItemDTO {
    return {
      id: raw.id ?? 0,
      idLibro: raw.idLibro ?? raw.libroInter?.id ?? 0,
      titulo: raw.titulo ?? raw.libroInter?.titulo ?? "Sin título",
      autor: raw.autor ?? raw.libroInter?.autor ?? "Sin autor",
      precioUnitario: Number(raw.precio ?? 0),
      imagen: raw.imaUrl ?? "https://media.istockphoto.com/id/1957612313/es/foto/adolescente-sentada-en-el-alf%C3%A9izar-de-la-ventana-y-leyendo-un-libro.jpg?s=2048x2048&w=is&k=20&c=p4U_GcrjLmqIGjvUUSGR3-KQf7L0HrODIWIFVhAJWbg=",
      disponibles: raw.disponibles,
      cantidadSeleccionada: Number(raw.cantidadxUnidad ?? 0),
      subtotal: Number(raw.subtotal ?? 0)
    };
  },

  mapItems(rawList: any[]): CarritoItemDTO[] {
    return rawList.map(item => this.mapItem(item));
  }
};