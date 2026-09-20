import { useState } from 'react';
import { type LibroDTO } from '../models/LibroDTO'
import { addLibroAdmin } from '../hooks/useLibro'

const libroInicial: LibroDTO = {
    titulo: '',
    autor: '',
    precio: 0,
    imaUrl: '',
    sinopsis: '',
    disponibles: 0
};

export function AgregarLibro() {
    const [libroEnviar, setLibroEnviar] = useState<LibroDTO>(libroInicial);

    async function handle() {
        try {
            const agregado = await addLibroAdmin(libroEnviar);
            if (agregado) {
                alert("Libro agregado correctamente");
            }
        } catch (error) {
            console.error("Error al agregar el libro:", error);
            alert("No se pudo agregar el libro");
        }
    }

    return (
        <div>
            <p>Nombre Libro</p>
            <input type="text"
                placeholder="Titulo Libro..."
                value={libroEnviar?.titulo}
                onChange={(evento) => setLibroEnviar({ ...libroEnviar, titulo: evento.target.value })}
            />

            <p>Autor Libro</p>
            <input type="text"
                placeholder="Autor Libro..."
                value={libroEnviar?.autor}
                onChange={(evento) => setLibroEnviar({ ...libroEnviar, autor: evento.target.value })}
            />

            <p>Sinopsis</p>
            <textarea typeof="text"
                placeholder="Sinopsis Libro..."
                value={libroEnviar?.sinopsis}
                onChange={(evento) => setLibroEnviar({ ...libroEnviar, sinopsis: evento.target.value })}
            />

            <p>Imagen URL</p>
            <input type="text"
                placeholder="Imagen URL..."
                value={libroEnviar?.imaUrl}
                onChange={(evento) => setLibroEnviar({ ...libroEnviar, imaUrl: evento.target.value })}
            />

            <p>Precio</p>
            <input type="number"
                placeholder="Precio..."
                value={libroEnviar?.precio}
                onChange={(evento) => setLibroEnviar({ ...libroEnviar, precio: Number(evento.target.value) })}
            />

            <p>Disponibles</p>
            <input type="number"
                placeholder="Disponibles..."
                value={libroEnviar?.disponibles}
                onChange={(evento) => setLibroEnviar({ ...libroEnviar, disponibles: Number(evento.target.value) })}

            />

            <button onClick={() => {

                void handle()
            }}> Guardar Libro</button>
        </div>
    )
}