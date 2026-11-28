import { type LibroDTO } from '../models/LibroDTO'


export const mapearLibro = {

    LibroMapper(fila: any): LibroDTO {
        return {
            idLibro: fila.idLibro ?? fila.libroInter?.id ?? "0",
            titulo: fila.titulo ?? fila.libroInter?.titulo ?? "Sin título",
            autor: fila.autor ?? fila.libroInter?.autor ?? "Sin autor",
            precio: Number(fila.precio ?? 0),
            imaUrl: fila.imaUrl ?? "https://pixabay.com/es/images/search/libro/",
            disponibles: fila.disponibles,
            sinopsis: fila.sinopsis ?? "No existe ningana Sinopsis"
        };
    },

    mappearItems(filaLista: any[]): LibroDTO[] {
        return filaLista.map(item => this.LibroMapper(item));
    }
}