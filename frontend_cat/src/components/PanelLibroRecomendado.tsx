import './PanelLibroRecomendado.css'

interface LibroRecomendado {
    clickNotificacion: () => void;
    titulo: string;
    autor: string;
    stockDisponible: number;
    imagen: string;
    precio: number;
    sinopsis: string
}

export function RecomendacionLibro({ precio, imagen, clickNotificacion, titulo, autor, stockDisponible, sinopsis }: LibroRecomendado) {
    const redireccionYouTube = () => {
        window.open("https://www.youtube.com/watch?v=Oa_RSwwpPaA&list=RDqN4ooNx77u0&index=27", "_blank", "noopener,noreferrer");
    };
    const redireccionInstagram = () => {
        window.open("https://www.instagram.com/mujeresdeficcion/", "_blank", "noopener,noreferrer");
    };
    const redireccionFacebook = () => {
        window.open("https://www.facebook.com/profile.php?id=61583430425848", "_blank", "noopener,noreferrer");
    };

    const phone = "5215627577360"; // Ejemplo México: 52 + 1 + 10 dígitos (sin '+' ni espacios)
    const message = "Hola, me gustaría recibir más información.";

    const handleWhatsAppClick = () => {
        const url = `https://wa.me/${phone}?text=${encodeURIComponent(message)}`;
        window.open(url, "_blank", "noopener,noreferrer");
    };
    return (
        <section className="principal">
            <div className="contenedor-recomendado">
                <div className="contenedor-informacion">
                    <div className="contenedor-recodisp">
                        <div className="recomendado-dia">
                            <p>Recomendados del Dia</p>
                        </div>
                        <div className="unidades-disponibles">
                            <p>{stockDisponible} unidades</p>
                        </div>
                    </div>
                    <h1>{titulo}</h1>
                    <small>{autor}</small>
                    <p>{sinopsis}</p>
                    <div>
                        <button onClick={clickNotificacion}> Ver Detalles </button>
                        <button>Agregar Favoritos</button>
                    </div>
                </div>
                <div className="contenedor-imagen">
                    <img src={imagen} alt={`Portada de ${titulo}`} />
                    <div className="precio">
                        <p>Precio: ${precio} MXN</p>
                    </div>
                </div>
            </div>
            <div>
                <div className="contenedor-coleccion">
                    <span>Colección destacada</span>
                    <h2>Descubre nuevos títulos</h2>
                    <p>Historias elegidas para tu próxima lectura.</p>
                </div>
                <div className="contenedor-genero">
                    <p>Somos un Proyecto de Formación Feminista</p>
                    <div className="generos-lista" aria-label="Géneros destacados">
                        <span>Construimos espacios de lectura, diálogo y encuentro comunitario</span>
                    </div>

                    <div className="contenedor-redesSociales">
                        <a href="#" aria-label="WhatsApp" onClick={handleWhatsAppClick}>
                            <svg viewBox="0 0 24 24" fill="currentColor" aria-hidden="true"><path d="M12.04 2C6.58 2 2.13 6.45 2.13 11.91c0 1.75.46 3.45 1.32 4.95L2.05 22l5.25-1.38c1.45.79 3.08 1.21 4.74 1.21 5.46 0 9.91-4.45 9.91-9.91C21.95 6.45 17.5 2 12.04 2m5.81 14.08c-.24.68-1.41 1.3-1.95 1.38-.5.08-1.13.11-1.82-.11-.42-.13-.96-.31-1.65-.61-2.9-1.25-4.79-4.18-4.94-4.38-.15-.19-1.18-1.57-1.18-3s.75-2.12 1.01-2.41c.27-.29.58-.36.77-.36h.56c.18 0 .42-.07.66.5.24.58.82 2.01.89 2.16.07.15.12.32.02.51-.1.19-.15.32-.29.49-.15.17-.31.38-.44.51-.15.15-.3.31-.13.61.17.29.76 1.25 1.63 2.03 1.12.99 2.06 1.3 2.36 1.45.29.15.46.12.63-.07.17-.2.73-.85.92-1.14.2-.29.39-.24.66-.15.27.1 1.71.81 2 .95.29.15.49.22.56.34.07.12.07.7-.17 1.38Z"></path></svg>
                        </a>
                        <a href="#" aria-label="Facebook" onClick={redireccionFacebook}>
                            <svg viewBox="0 0 24 24" fill="currentColor" aria-hidden="true"><path d="M14 13.5h2.5l1-4H14v-2c0-1.03 0-2 2-2h1.5V2.14c-.326-.043-1.557-.14-2.857-.14C11.928 2 10 3.657 10 6.7v2.8H7v4h3V22h4v-8.5Z"></path></svg>
                        </a>
                        <a href="#" aria-label="Instagram" onClick={redireccionInstagram}>
                            <svg viewBox="0 0 24 24" fill="currentColor" aria-hidden="true"><path d="M7.8 2h8.4C19.4 2 22 4.6 22 7.8v8.4a5.8 5.8 0 0 1-5.8 5.8H7.8C4.6 22 2 19.4 2 16.2V7.8A5.8 5.8 0 0 1 7.8 2m-.2 2A3.6 3.6 0 0 0 4 7.6v8.8C4 18.39 5.61 20 7.6 20h8.8a3.6 3.6 0 0 0 3.6-3.6V7.6C20 5.61 18.39 4 16.4 4H7.6m9.65 1.5a1.25 1.25 0 0 1 1.25 1.25A1.25 1.25 0 0 1 17.25 8 1.25 1.25 0 0 1 16 6.75a1.25 1.25 0 0 1 1.25-1.25M12 7a5 5 0 0 1 5 5 5 5 0 0 1-5 5 5 5 0 0 1-5-5 5 5 0 0 1 5-5m0 2a3 3 0 0 0-3 3 3 3 0 0 0 3 3 3 3 0 0 0 3-3 3 3 0 0 0-3-3Z"></path></svg>
                        </a>
                        <a href="#" aria-label="YouTube" onClick={redireccionYouTube}>
                            <svg viewBox="0 0 24 24" fill="currentColor" aria-hidden="true"><path d="M21.58 7.19a2.75 2.75 0 0 0-1.94-1.94C17.93 4.8 12 4.8 12 4.8s-5.93 0-7.64.45A2.75 2.75 0 0 0 2.42 7.19 28.7 28.7 0 0 0 2 12a28.7 28.7 0 0 0 .42 4.81 2.75 2.75 0 0 0 1.94 1.94c1.71.45 7.64.45 7.64.45s5.93 0 7.64-.45a2.75 2.75 0 0 0 1.94-1.94A28.7 28.7 0 0 0 22 12a28.7 28.7 0 0 0-.42-4.81ZM10 15.1V8.9l5.4 3.1L10 15.1Z"></path></svg>
                        </a>
                    </div>

                </div>
            </div>

        </section>
    )

}