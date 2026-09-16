//import { type LibroDTO } from '../models/LibroDTO'

/*
export const mapearLibro = () => {

    function LibroMapper(fila: any): LibroDTO {
        return {
            idLibro: fila.idLibro ?? fila.libroInter?.id ?? 0,
            tituloLibro: fila.titulo ?? fila.libroInter?.titulo ?? "Sin título",
            autor: fila.autor ?? fila.libroInter?.autor ?? "Sin autor",
            precio: Number(fila.precio ?? 0),
            imgrl: fila.imaUrl ?? "https://pixabay.com/es/images/search/libro/",
            disponibles: fila.disponibles
        }
    }

    function mappearItems(filaLista: any[]): LibroDTO[] {
        return filaLista.map(item -> this.LibroMapper(item));
    }
}*/