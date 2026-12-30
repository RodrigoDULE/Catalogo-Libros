import { useState } from 'react';
import { useAuth0 } from '@auth0/auth0-react';
import { type LibroDTO } from '../models/LibroDTO'
import { addLibroAdmin } from '../hooks/useLibro'
import guardarLibro from '../assets/guardarLibro.jpg'
import './AgregarLibro.css'
const libroInicial: LibroDTO = {
    idLibro: '',
    titulo: '',
    autor: '',
    precio: 0,
    imaUrl: '',
    sinopsis: '',
    disponibles: 0
};

export function AgregarLibro() {
    const [libroEnviar, setLibroEnviar] = useState<LibroDTO>(libroInicial);
    const { getAccessTokenSilently } = useAuth0();

    async function handle() {
        try {
            const accessToken = await getAccessTokenSilently();
            const agregado = await addLibroAdmin(libroEnviar, accessToken);
            if (agregado) {
                alert("Libro agregado correctamente");
            }
        } catch (error) {
            console.error("Error al agregar el libro:", error);
            alert("No se pudo agregar el libro");
        }
    }

    return (
        <div className="panel-contenedor">
            <div className="panel-campos">

                <p className="titulos">Nombre Libro</p>
                <input type="text"
                    className="campos-texto"
                    placeholder="Titulo Libro..."
                    value={libroEnviar?.titulo}
                    onChange={(evento) => setLibroEnviar({ ...libroEnviar, titulo: evento.target.value })}
                />

                <p className="titulos">Autor Libro</p>
                <input type="text"
                    className="campos-texto"
                    placeholder="Autor Libro..."
                    value={libroEnviar?.autor}
                    onChange={(evento) => setLibroEnviar({ ...libroEnviar, autor: evento.target.value })}
                />

                <p className="titulos">Sinopsis</p>
                <textarea typeof="text"
                    className="campos-texto"
                    placeholder="Sinopsis Libro..."
                    value={libroEnviar?.sinopsis}
                    onChange={(evento) => setLibroEnviar({ ...libroEnviar, sinopsis: evento.target.value })}
                />

                <p className="titulos">Imagen URL</p>
                <input type="file"
                    accept="image/*"
                    className="campos-texto"
                    placeholder="Imagen URL..."
                    value={libroEnviar?.imaUrl}
                    onChange={(evento) => setLibroEnviar({ ...libroEnviar, imaUrl: evento.target.value })}
                />

                <p className="titulos">Precio</p>
                <input type="number"
                    className="campos-texto"
                    placeholder="Precio..."
                    value={libroEnviar?.precio}
                    onChange={(evento) => setLibroEnviar({ ...libroEnviar, precio: Number(evento.target.value) })}
                />

                <p className="titulos">Disponibles</p>
                <input type="number"
                    className="campos-texto"
                    placeholder="Disponibles..."
                    value={libroEnviar?.disponibles}
                    onChange={(evento) => setLibroEnviar({ ...libroEnviar, disponibles: Number(evento.target.value) })}

                />
                <br></br>
                <button className="boton" onClick={() => {

                    void handle()
                }}> Guardar Libro</button>
            </div>

            <div className="panel_imagen">
                <img src={guardarLibro} />
            </div>
        </div>
    )
}