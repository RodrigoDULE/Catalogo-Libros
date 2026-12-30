import logan from '../assets/logo.avif'
import './PiePagina.css'

export function PieDePagina() {
    return (
        <footer className="footer-main">
            <div className="footer-content">
                <section className="footer-brand" aria-label="Información de la librería">
                    <div className="footer-brand-heading">
                        <img src={logan} alt="Rodrigo Duque" className="footer-logo" />
                        <div>
                            <p className="footer-brand-name">Mujeres de Ficción</p>
                            <small>CATÁLOGO DE LIBROS</small>
                        </div>
                    </div>
                    <p>Proyecto de formación feminista y librería independiente.</p>
                    <p>Acercamos lecturas críticas, círculos de diálogo y<br className="footer-desktop-break" /> cultura impresa.</p>
                    <div className="footer-socials" aria-label="Redes sociales">
                        <a href="#" aria-label="WhatsApp">W</a>
                        <a href="#" aria-label="Facebook">f</a>
                        <a href="#" aria-label="Instagram">◎</a>
                        <a href="#" aria-label="YouTube">▶</a>
                    </div>
                </section>

                <nav className="footer-column" aria-label="Explorar">
                    <h2>Explorar</h2>
                    <a href="#">Catálogo de libros</a>
                    <a href="#">Reseñas de lectoras</a>
                    <a href="#">Actividades presenciales</a>
                    <a href="#">Tus libros favoritos</a>
                </nav>

                <nav className="footer-column" aria-label="Librería y envíos">
                    <h2>Librería y envíos</h2>
                    <a href="#">Preguntas frecuentes</a>
                    <a href="#">Envíos a todo México</a>
                    <a href="#">Formas de pago</a>
                    <a href="#">Aviso de privacidad</a>
                </nav>

                <section className="footer-column footer-location">
                    <h2>Espacio presencial</h2>
                    <p><span aria-hidden="true">⌖</span> Calle Violeta 142, Col. Centro, CDMX</p>
                    <p><span aria-hidden="true">◷</span> Mar a Sáb · 10:00 a 19:00 hrs</p>
                    <p><span aria-hidden="true">✉</span> hola@rodrigoduquelibros.mx</p>
                </section>
            </div>

            <div className="footer-bottom">
                <p>© 2026 Rodrigo Duque · Todos los derechos reservados</p>
                <p>Precios en MXN · Proyecto de Formación Feminista</p>
            </div>
        </footer>
    )
}