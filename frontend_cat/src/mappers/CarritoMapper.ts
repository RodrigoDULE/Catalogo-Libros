import type { CarritoItemDTO } from "../models/CarritoItemDto";

export const CarritoMapper = {
  mapItem(raw: any): CarritoItemDTO {
    return {
      id: raw.id ?? 0,
      idLibro: raw.idLibro ?? raw.libroInter?.id ?? 0,
      titulo: raw.titulo ?? raw.libroInter?.titulo ?? "Sin título",
      autor: raw.autor ?? raw.libroInter?.autor ?? "Sin autor",
      precioUnitario: Number(raw.precio ?? 0),
      imagen: raw.imaUrl ?? "https://pixabay.com/es/images/search/libro/",
      disponibles: raw.disponibles,
      cantidadSeleccionada: Number(raw.cantidadxUnidad ?? 0),
      subtotal: Number(raw.subtotal ?? 0)
    };
  },

  mapItems(rawList: any[]): CarritoItemDTO[] {
    return rawList.map(item => this.mapItem(item));
  }
};