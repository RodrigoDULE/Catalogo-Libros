import { useEffect, useState } from 'react';
import { type LibroDTO } from '../models/LibroDTO'

export function AgregarLibro() {
    const [libroEnviar, setLibroEnviar] = useState<LibroDTO>();
    useEffect(() => {

    }, [libroEnviar])

    function handle(libroEnviar: LibroDTO) {
        setLibroEnviar(libroEnviar);
    }

    return (
        <div>
            <p>Nombre Libro</p>
            <input type="text"
                placeholder="Titulo Libro..."
                value={libroEnviar?.tituloLibro}
                onChange={(evento) => setLibroEnviar({...libroEnviar!, tituloLibro: evento.target.value})}
            />
            
            <p>Autor Libro</p>
            <input type="text"
                placeholder="Autor Libro..."
                value={libroEnviar?.autor}
            />
            
            <p>Sinopsis</p>
            <textarea typeof="text"
                placeholder="Sinopsis Libro..."
                value={libroEnviar?.sinopsis}
            />
            
            <p>Imagen URL</p>
            <input type="text"
                placeholder="Imagen URL..."
                value={libroEnviar?.imgrl}
            />
            
            <p>Precio</p>
            <input type="text"
                placeholder="Imagen URL..."
                value={libroEnviar?.precio}
            />

            <p>Disponibles</p>
            <input type="text"
                placeholder="Imagen URL..."
                value={libroEnviar?.disponibles}
            />

            <button onClick={() => {
                alert("Datos a enviar: "  + libroEnviar?.tituloLibro + ", " + libroEnviar?.autor);
            }}> Guardar Libro</button>
        </div>
    )
}