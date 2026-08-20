import axios from 'axios'

export async function recuperaDisponibles() {
    try {
        const lisbrosRes = axios.get("http://localhost:8080/api/controladorLibros");

        return (await lisbrosRes).data;
    } catch (error) {
        console.error("error en la peticion: ", error)
    }
}

export async function recuperaporCriterio(criterio: string) {
    try {
        const respuesta = await axios.get("http://localhost:8080/api/controladorLibros/buscar", {
            params: {
                criterio: criterio
            }
        });

        return respuesta.data;

    } catch (error) {
        console.error("Error en la peticion", error)
    }
}

export async function DetallesLibroBack(id: string){
    try {
        const detalleLibro = await axios.get("http://localhost:8080/api/controladorLibros/seleccionado", {
            params: {
                idLibro: id
            }
        })

        return detalleLibro.data;
    } catch (error) {
        alert("ubo un error en la recuperacion de detalles del Libro con ID: " + id +", "+ error)
    }
}